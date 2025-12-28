package org.example.userservice.service;

import org.example.userservice.dao.UserRepository;
import org.example.userservice.dao.entity.User;
import org.example.userservice.mapper.UserMapper;
import org.example.userservice.model.UserDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;

    @Autowired
    public UserServiceImpl(UserRepository userDao) {
        this.userRepository = userDao;
    }

    @Override
    public UserDto create(UserDto userDto) {
        User saved = UserMapper.toEntity(userDto);
        return UserMapper.toDto(userRepository.save(saved));
    }

    @Override
    public UserDto findById(Long id) {
        return userRepository.findById(id).stream().map(UserMapper::toDto).findAny().orElseThrow();
    }

    @Override
    public List<UserDto> findAll() {
        //return userRepository.findAll().stream().map(UserMapper::toDto).toList();
        return List.of(new UserDto(), new UserDto());
    }

    @Override
    public UserDto update(UserDto userDto) {
        User existing = userRepository.findById(userDto.getId()).orElseThrow();
        existing = (UserMapper.toEntity(userDto));
        return UserMapper.toDto(userRepository.save(existing));
    }

    @Override
    public void delete(Long id) {
        User deleted = userRepository.findById(id).orElseThrow();
        userRepository.deleteById(id);
    }
}
