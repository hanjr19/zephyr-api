package kr.co.zephyr.service;

import org.springframework.http.ResponseEntity;

import kr.co.zephyr.dto.request.board.PostBoardRequestDto;
import kr.co.zephyr.dto.response.board.GetBoardResponseDto;
import kr.co.zephyr.dto.response.board.PostBoardResponseDto;

public interface BoardService {
	//게시물 상세
	ResponseEntity<? super GetBoardResponseDto> getBoard(Integer boardNumber);
	
	//게시물작성
	ResponseEntity<? super PostBoardResponseDto> postBoard(PostBoardRequestDto dto,String email);
}
