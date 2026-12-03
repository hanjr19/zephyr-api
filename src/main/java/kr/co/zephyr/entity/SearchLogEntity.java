package kr.co.zephyr.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Entity(name="search_log")
@Table(name="search_log")
public class SearchLogEntity {
	
	@Id @GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sequence;
	private String searchWord;
	private String relationWord;
	private boolean relation;
}
