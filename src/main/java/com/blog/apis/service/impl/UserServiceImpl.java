package com.blog.apis.service.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.blog.apis.dto.ImageDto;
import com.blog.apis.dto.PasswordUpdateRequest;
import com.blog.apis.dto.RoleDto;
import com.blog.apis.dto.UpdateUserRequest;
import com.blog.apis.dto.UserDto;
import com.blog.apis.dto.UserRequest;
import com.blog.apis.entity.Role;
import com.blog.apis.entity.User;
import com.blog.apis.exception.BadApiRequestException;
import com.blog.apis.exception.ResourceNotFoundException;
import com.blog.apis.payload.PageResponse;
import com.blog.apis.repository.RoleRepository;
import com.blog.apis.repository.UserRepository;
import com.blog.apis.service.FileService;
import com.blog.apis.service.UserService;
import com.blog.apis.utils.CurrentUserUtils;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final ModelMapper modelMapper;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final CurrentUserUtils currentUserUtils;
    private final FileService fileService;
    private final RoleRepository roleRepository;

    @Value("${project.image}")
    private String imagePath;

    @Override
    public PageResponse<UserDto> getAll(int page,int size,String sort,String order,String search) {
       Sort sortBy = order.equalsIgnoreCase("desc")?Sort.by(sort).descending():Sort.by(sort).ascending();
       Pageable pageable = PageRequest.of(page,size,sortBy); 
       Page<User> users = search==null || search.trim().isEmpty()?userRepository.findAll(pageable):userRepository.findByNameContainingIgnoreCase(search,pageable);
       List<UserDto> usersDto = users.getContent().stream().map(user->modelMapper.map(user,UserDto.class)).toList();

       return new PageResponse<>(usersDto,users.getNumber()+1,users.getSize(),
       users.getTotalElements(),users.getTotalPages(),users.isLast(),users.isFirst());

    }

    @Override
    public UserDto saveUser(UserRequest userDto) {
        User user = modelMapper.map(userDto,User.class);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User user1 = userRepository.save(user);
        return modelMapper.map(user1,UserDto.class);
    }

    @Override
    public UserDto updateUser(UpdateUserRequest user,Long id) {
        User existingUser = userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User","id", id.toString()));
        existingUser.setName(user.getName());
        existingUser.setAbout(user.getAbout());
        User updatedUser = userRepository.save(existingUser);
        return modelMapper.map(updatedUser,UserDto.class);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public UserDto getUserById(Long id) {
       User user = userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("User", "id",id.toString()));
       return modelMapper.map(user,UserDto.class);
    }

    @Override
    public Optional<UserDto> getUserByEmail(String email) {
      User user = userRepository.findByEmail(email).orElseThrow(()->new ResourceNotFoundException("User"," email ",email));
      UserDto userDto = modelMapper.map(user,UserDto.class);
      return Optional.of(userDto);
    }

    @Override
    public UserDto getCurrentUser() {
        User user = currentUserUtils.getCurrentUser();
        UserDto userDto = modelMapper.map(user,UserDto.class);
        return userDto;
    }

    @Override
    public UserDto updateCurrentUserProfile(UpdateUserRequest userRequest) {
        User user = currentUserUtils.getCurrentUser();
        user.setAbout(userRequest.getAbout());
        user.setName(userRequest.getName());

        User updateUser = userRepository.save(user);
        return modelMapper.map(updateUser,UserDto.class);
    }

    @Override
    public void updatePassword(PasswordUpdateRequest request) {
        User user = currentUserUtils.getCurrentUser();

        if(!passwordEncoder.matches(request.getOldPassword(),user.getPassword())){
            throw new BadApiRequestException("Old password is incorrect");
        }

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }

    @Override
    public ImageDto uploadUserProfileImage(MultipartFile file) {
       try {
           User user = currentUserUtils.getCurrentUser();
           String oldImage = user.getImage();
    
           String newImage = fileService.uploadImage(imagePath, file);
           user.setImage(newImage);
           userRepository.save(user);

           if(oldImage!=null && !oldImage.isEmpty() ){
            Path oldImagePath = Paths.get(imagePath,oldImage);
            Files.deleteIfExists(oldImagePath);
           }

           ImageDto imageDto = new ImageDto();
           imageDto.setImage(newImage);

           return imageDto;
        
       }catch(IOException e){
        throw new RuntimeException("Failed to upload user profile image");
       }
        catch (Exception e) {
            throw new RuntimeException("Failed to upload user profile image");
       }
    }

    @Override
    public void deleteCurrentUserProfile() {
       User user = currentUserUtils.getCurrentUser();
       userRepository.delete(user);
    }

    @Override
    public UserDto updateRole(Long userId, RoleDto roleDto) {
        User user = userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("User","Id",userId.toString()));
        
        Set<Role> roles = roleDto.getRoles().stream().map(
            name -> roleRepository.findByName(name)
            .orElseThrow(()->new ResourceNotFoundException("Role", "Name", name))
            )
            .collect(Collectors.toSet());
    

        user.setRoles(roles);
        User savedUser  = userRepository.save(user);
        return modelMapper.map(savedUser,UserDto.class);
    }
}
