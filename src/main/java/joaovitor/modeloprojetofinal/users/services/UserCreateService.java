package joaovitor.modeloprojetofinal.users.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import joaovitor.modeloprojetofinal.users.dto.UserCreateDTO;
import joaovitor.modeloprojetofinal.users.dto.UserResponseDTO;
import joaovitor.modeloprojetofinal.users.entities.User;
import joaovitor.modeloprojetofinal.users.repositories.UserRepository;
import joaovitor.modeloprojetofinal.users.services.UserMapper.UserMapper;

@Service
@RequiredArgsConstructor
public class UserCreateService {

    private final UserRepository userRepository;

    public UserResponseDTO createUser(UserCreateDTO dto) {
        User user = UserMapper.toEntity(dto);
        return UserMapper.toResponseDTO(userRepository.save(user));
    }
}
