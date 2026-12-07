package kr.co.zephyr.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import kr.co.zephyr.entity.primaryKey.FavoritePK;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity(name="favorite")
@Table(name="favorite")
@IdClass(FavoritePK.class) // 실제 PK 클래스명으로 변경
public class FavoriteEntity {
	
	@Id 
	private String userEmail;
	@Id
	private int boardNumber;
}
