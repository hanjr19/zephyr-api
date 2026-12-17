package kr.co.zephyr.service;

import org.springframework.http.ResponseEntity;

import kr.co.zephyr.dto.request.board.PostBoardRequestDto;
import kr.co.zephyr.dto.response.board.PostBoardResponseDto;

public interface BoardService {
	ResponseEntity<? super PostBoardResponseDto> postBoard(PostBoardRequestDto dto,String email);
}
