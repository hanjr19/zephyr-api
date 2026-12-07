package kr.co.zephyr.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kr.co.zephyr.entity.UserEntity;

@Repository
public interface UserRepository extends JpaRepository<UserEntity,String >{

	//existBy뒤는 where Email 을 의미함
	boolean existsByEmail(String email);
	boolean existsByNickname(String nickname);
	boolean existsByTelNumber(String telNumber);
	
	UserEntity findByEmail(String email);
}
