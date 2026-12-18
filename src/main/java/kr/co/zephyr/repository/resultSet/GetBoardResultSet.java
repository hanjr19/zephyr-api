package kr.co.zephyr.repository.resultSet;

import java.time.LocalDateTime;

public interface GetBoardResultSet {
	Integer getBoardNumber();
	String getTitle();
	String getContent();
	String getWriteDatetime();
	String getWriterEmail();
	String getWriterNickname();
	String getWriterProfileImage();
}
