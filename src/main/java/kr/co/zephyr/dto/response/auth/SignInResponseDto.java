package kr.co.zephyr.dto.response.auth;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import kr.co.zephyr.common.ResponseCode;
import kr.co.zephyr.common.ResponseMessage;
import kr.co.zephyr.dto.response.ResponseDto;
import lombok.Getter;

@Getter
public class SignInResponseDto extends ResponseDto{
	
	private String token;
	private int expirationTime;
	
	/* ★★★ 부모인 ResponseDto는 code,message 두가지로만 이루어져있음 실패같은경우는 코드와 메세지만 출력하면되기때문
	그런데 SignIn이 성공을하면 코드&메세지에 더해 토큰과 exprationTime 두가지를 더넘겨야하기떄문에 이파일을 extends 해서 리턴함 
	*/
	private SignInResponseDto(String token) {
		super(ResponseCode.SUCCESS,ResponseMessage.SUCCESS); //부모 생성자
		this.token = token;
		this.expirationTime = 3600; //토큰유효시간
	}
	
	public static ResponseEntity<SignInResponseDto> success(String token){
		SignInResponseDto result = new SignInResponseDto(token);
		return ResponseEntity.status(HttpStatus.OK).body(result);
	}
	
	public static ResponseEntity<ResponseDto> signInFailed(){
		ResponseDto result = new ResponseDto(ResponseCode.SIGN_IN_FAIL,ResponseMessage.SIGN_IN_FAIL);
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(result);
	}
}
