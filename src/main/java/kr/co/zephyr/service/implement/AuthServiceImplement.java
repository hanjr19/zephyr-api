package kr.co.zephyr.service.implement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import kr.co.zephyr.dto.request.auth.SignInRequestDto;
import kr.co.zephyr.dto.request.auth.SignUpRequestDto;
import kr.co.zephyr.dto.response.ResponseDto;
import kr.co.zephyr.dto.response.auth.SignUpResponseDto;
import kr.co.zephyr.dto.response.auth.SignInResponseDto;
import kr.co.zephyr.entity.UserEntity;
import kr.co.zephyr.provider.JwtProvider;
import kr.co.zephyr.repository.UserRepository;
import kr.co.zephyr.service.AuthService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImplement implements AuthService {

	//생성자를 통한 의존성주입 ?? 원래는 아래와 같이 사용
	/*
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	public AuthServiceImplement(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	@Autowired
	public void setUserRepository(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	*/
	
	//lombok의 기능
	private final UserRepository userRepository;
	
	private PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
	
	private final JwtProvider jwtProvider;
	
	@Override
	public ResponseEntity<? super SignUpResponseDto> signUp(SignUpRequestDto dto) {
		
		
		
		try {
			//세가지 중복체크하는 로직
			String email = dto.getEmail();
			boolean existedEmail = userRepository.existsByEmail(email);
			if ( existedEmail ) return SignUpResponseDto.duplicateEmail();
			
			String nickname = dto.getNickName();
			boolean existedNickName = userRepository.existsByNickname(nickname);
			if ( existedNickName ) return SignUpResponseDto.duplicateNickName();
			
			String telNumber = dto.getTelNumber();
			boolean existedTelNumber = userRepository.existsByTelNumber(telNumber);
			if ( existedTelNumber ) return SignUpResponseDto.duplicateTelNumber();
			
			//패스워드 인토딩해 다시 주입
			String password = dto.getPassword();
			String encodedPassword = passwordEncoder.encode(password);
			dto.setPassword(encodedPassword);
			
			UserEntity userEntity = new UserEntity(dto);
			
			userRepository.save(userEntity);
			
		}catch (Exception e) {
			e.printStackTrace();
			return ResponseDto.databaseError();
		}
		return  SignUpResponseDto.success();
	}
	
	
	@Override
	public ResponseEntity<? super SignInResponseDto> signIn(SignInRequestDto dto) {
		
		String token = null;
		
		try {
			
			String email = dto.getEmail();
			UserEntity userEntity = userRepository.findByEmail(email);
			if ( userEntity == null ) return SignInResponseDto.signInFailed();
			
			String password = dto.getPassword();
			String encodedPassword = userEntity.getPassword();
			
			boolean isMatched = passwordEncoder.matches(password, encodedPassword);
			
			if (!isMatched) return SignInResponseDto.signInFailed();
			
			token = jwtProvider.create(email);
			
		}catch(Exception e){
			e.printStackTrace();
			return ResponseDto.databaseError();
		}
		return SignInResponseDto.success(token);
	}
}
