package kr.co.zephyr.service.implement;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import kr.co.zephyr.dto.request.board.PostBoardRequestDto;
import kr.co.zephyr.dto.response.ResponseDto;
import kr.co.zephyr.dto.response.board.GetBoardResponseDto;
import kr.co.zephyr.dto.response.board.PostBoardResponseDto;
import kr.co.zephyr.entity.BoardEntity;
import kr.co.zephyr.entity.ImageEntity;
import kr.co.zephyr.repository.BoardRepository;
import kr.co.zephyr.repository.ImageRepository;
import kr.co.zephyr.repository.UserRepository;
import kr.co.zephyr.repository.resultSet.GetBoardResultSet;
import kr.co.zephyr.service.BoardService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BoardServiceImplement implements BoardService{
	
	private final BoardRepository boardRepository;
	private final UserRepository userRepository;
	
	private final ImageRepository imageRepository;
	
	@Override
	public ResponseEntity<? super GetBoardResponseDto> getBoard(Integer boardNumber) {
		
		GetBoardResultSet resultSet = null;
		List<ImageEntity> imageEntities = new ArrayList<>();
		
		try {
			
			resultSet = boardRepository.getBoard(boardNumber);
			
			if ( resultSet == null ) return GetBoardResponseDto.noExistBoard();
			
			imageEntities = imageRepository.findByBoardNumber(boardNumber);
			
			BoardEntity boardEntity = boardRepository.findByBoardNumber(boardNumber);
			boardEntity.increaseViewCount();
			
			boardRepository.save(boardEntity);
			
		}catch(Exception e) {
			e.printStackTrace();
			return ResponseDto.databaseError();
		}
		return GetBoardResponseDto.success(resultSet,imageEntities);
	}
	
	@Override
	public ResponseEntity<? super PostBoardResponseDto> postBoard(PostBoardRequestDto dto, String email) {
		
		try {
			
			boolean existedEmail = userRepository.existsByEmail(email);
			
			if ( !existedEmail ) return PostBoardResponseDto.notExistUser();
			
			BoardEntity boardEntity = new BoardEntity(dto,email);
			boardRepository.save(boardEntity);
			
			int boardNumber = boardEntity.getBoardNumber();
			
			List<String> boardImageList = dto.getBoardImageList();
			List<ImageEntity> imageEntities = new ArrayList<>();
			
			for( String image : boardImageList) {
				ImageEntity imageEntity = new ImageEntity(boardNumber,image);
				imageEntities.add(imageEntity);
			}
			
			//for에서 하지 않고 한번에 저장
			imageRepository.saveAll(imageEntities);
			
		}catch (Exception e) {
			e.printStackTrace();
			return ResponseDto.databaseError();
			
		}
		return PostBoardResponseDto.success();
	}

}
