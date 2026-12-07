package kr.co.zephyr.service;

import org.springframework.http.ResponseEntity;

import kr.co.zephyr.dto.request.auth.SignInRequestDto;
import kr.co.zephyr.dto.request.auth.SignUpRequestDto;
import kr.co.zephyr.dto.response.auth.SignUpResponseDto;
import kr.co.zephyr.dto.response.auth.SignInResponseDto;

public interface AuthService {
	ResponseEntity<? super SignUpResponseDto> signUp(SignUpRequestDto dto);
	
	ResponseEntity<? super SignInResponseDto> signIn(SignInRequestDto dto);
}
