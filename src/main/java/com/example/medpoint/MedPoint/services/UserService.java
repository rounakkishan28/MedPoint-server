package com.example.medpoint.MedPoint.services;

import com.cloudinary.Cloudinary;
import com.example.medpoint.MedPoint.dtos.auth.*;
import com.example.medpoint.MedPoint.dtos.user.*;
import com.example.medpoint.MedPoint.entities.User;
import com.example.medpoint.MedPoint.exceptions.ResourceAlreadyExistsException;
import com.example.medpoint.MedPoint.exceptions.ResourceNotFoundException;
import com.example.medpoint.MedPoint.repositories.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class UserService {

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private final UserRepository userRepository;
    private final NotificationService notificationService;
    private final Cloudinary cloudinary;

    public UserResponseDto registerUser(UserRegistrationDto userRegistrationDto) {
        if (userRepository.existsByEmail(userRegistrationDto.getEmail())) {
            throw new ResourceAlreadyExistsException("User with email already exists");
        }
        User user = modelMapper.map(userRegistrationDto, User.class);
        user.setPassword(passwordEncoder.encode(userRegistrationDto.getPassword()));
        userRepository.save(user);
        notificationService.sendWelcomeNotification(user.getEmail(), user.getFullName());
        return modelMapper.map(user, UserResponseDto.class);
    }

    public UserResponseDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + id + " not found"));
        return modelMapper.map(user, UserResponseDto.class);
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public User save(User user) {
        return userRepository.save(user);
    }

    public UserResponseDto updateUser(Long id, UserUpdateDto userUpdateDto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + id + " not found"));
        if (userUpdateDto.getFullName() != null) user.setFullName(userUpdateDto.getFullName());
        if (userUpdateDto.getPhoneNumber() != null) user.setPhoneNumber(userUpdateDto.getPhoneNumber());
        if (userUpdateDto.getDateOfBirth() != null) user.setDateOfBirth(userUpdateDto.getDateOfBirth());
        if (userUpdateDto.getAllergies() != null) user.setAllergies(userUpdateDto.getAllergies());
        if (userUpdateDto.getEmergencyContactName() != null) user.setEmergencyContactName(userUpdateDto.getEmergencyContactName());
        if (userUpdateDto.getEmergencyContactPhone() != null) user.setEmergencyContactPhone(userUpdateDto.getEmergencyContactPhone());
        if (userUpdateDto.getStreet() != null) user.setStreet(userUpdateDto.getStreet());
        if (userUpdateDto.getCity() != null) user.setCity(userUpdateDto.getCity());
        if (userUpdateDto.getState() != null) user.setState(userUpdateDto.getState());
        if (userUpdateDto.getZip() != null) user.setZip(userUpdateDto.getZip());
        if (userUpdateDto.getCountry() != null) user.setCountry(userUpdateDto.getCountry());
        return modelMapper.map(userRepository.save(user), UserResponseDto.class);
    }

    public UserResponseDto updateAvatar(Long id, MultipartFile avatar) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + id + " not found"));
        String avatarUrl = uploadToCloudinary(avatar);
        user.setAvatarUrl(avatarUrl);
        return modelMapper.map(userRepository.save(user), UserResponseDto.class);
    }

    private String uploadToCloudinary(MultipartFile file) {
        try {
            Map<?, ?> uploadResult = cloudinary.uploader().upload(
                    file.getBytes(),
                    Map.of(
                            "folder", "medpoint/avatars",
                            "resource_type", "image"
                    )
            );
            return uploadResult.get("secure_url").toString();
        } catch (Exception e) {
            throw new RuntimeException("Failed to upload image to Cloudinary");
        }
    }
}
