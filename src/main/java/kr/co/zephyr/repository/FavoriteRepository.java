package kr.co.zephyr.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import jakarta.persistence.IdClass;
import kr.co.zephyr.entity.FavoriteEntity;
import kr.co.zephyr.entity.primaryKey.FavoritePK;

@Repository
@IdClass(FavoritePK.class)
/* ★Entity는 DB와 직접적으로 1:1 매핑됨 넣거나 가져올때씀 
 * 여기Repository는 예전 DAO역할을 함 그래서 Entity를 extends함 엔티티 , 뒤에있는것은 PK를 의미
 * 아래의 FavoritePK는 원래 한개씩 들어오거나 FavoritePK처럼 다중일경우 객체로 넣어줌
 * */ 
public interface FavoriteRepository extends JpaRepository<FavoriteEntity,FavoritePK> {
	
}
