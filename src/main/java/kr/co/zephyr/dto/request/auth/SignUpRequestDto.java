package kr.co.zephyr.dto.request.auth;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
/* 
 * 화면에서 입력된 값들을 받아오기위해 Dto를 사용 이걸 Entity에 담아 DB에 넣고뺌
 * */
public class SignUpRequestDto {
	
	@NotBlank @Email
	private String email;
	
	@NotBlank @Size(min=8, max=20)
	private String password;
	
	@NotBlank
	private String nickName;
	
	@NotBlank @Pattern(regexp="^[0-9]{11,13}$")
	private String telNumber;
	
	@NotBlank
	private String address;
	private String addressDetail;
	
	@NotNull @AssertTrue
	private Boolean agreedPersonal;
}
