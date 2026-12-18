package kr.co.zephyr.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import kr.co.zephyr.entity.BoardEntity;
import kr.co.zephyr.repository.resultSet.GetBoardResultSet;

@Repository
public interface BoardRepository extends JpaRepository<BoardEntity,Integer>{
	
	BoardEntity findByBoardNumber(Integer boardNumber);
	
	@Query(
		value = 
			"select " + 
				"b.board_number as boardNumber, " +
			    "b.title as title, " +
			    "b.content as content, " +
			    "DATE_FORMAT(b.write_datetime, '%Y-%m-%d %H:%i:%s') as writeDatetime, " +
			    "b.writer_email as writerEmail, " +
			    "u.nickname as WriterNickname, " +
			    "u.profile_image as writerProfileImage " +
			"from board as b " +
			"inner join user as u " +
			"ON b.writer_email = u.email " +
			"where board_number = ?1 ",
			nativeQuery=true
	)
	GetBoardResultSet getBoard(Integer boardNumber);
}
