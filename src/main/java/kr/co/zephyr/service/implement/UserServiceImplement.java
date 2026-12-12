package kr.co.zephyr.service.implement;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import kr.co.zephyr.dto.response.ResponseDto;
import kr.co.zephyr.dto.response.user.GetSignInUserResponseDto;
import kr.co.zephyr.entity.UserEntity;
import kr.co.zephyr.repository.UserRepository;
import kr.co.zephyr.service.UserService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImplement implements UserService{
	
	private final UserRepository userRepository;
	
	@Override
	public ResponseEntity<? super GetSignInUserResponseDto> getSignInUser(String email) {
		
		UserEntity userEntity = null;
		
		try {
			
			userEntity = userRepository.findByEmail(email);
			if (userEntity == null) return GetSignInUserResponseDto.notExistUser();
			
		} catch ( Exception e ) {
			e.printStackTrace();
			return ResponseDto.databaseError();
		}
		return GetSignInUserResponseDto.success(userEntity);
	}
	
}
