package kr.co.zephyr.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import kr.co.zephyr.dto.request.auth.SignInRequestDto;
import kr.co.zephyr.dto.request.auth.SignUpRequestDto;
import kr.co.zephyr.service.AuthService;
import lombok.RequiredArgsConstructor;
import kr.co.zephyr.dto.response.auth.SignUpResponseDto;
import kr.co.zephyr.dto.response.auth.SignInResponseDto;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
	
	private final AuthService authService;
	
	@PostMapping("/sign-up")
	public ResponseEntity<? super SignUpResponseDto> signUp(@RequestBody @Valid SignUpRequestDto requestBody){
		ResponseEntity<? super SignUpResponseDto> response = authService.signUp(requestBody);
		return response;
	}
	
	@PostMapping("/sign-in")
	public ResponseEntity<? super SignInResponseDto> signIn(@RequestBody @Valid SignInRequestDto requestBody){
		ResponseEntity<? super SignInResponseDto> response = authService.signIn(requestBody);
		return response;
	}
}
