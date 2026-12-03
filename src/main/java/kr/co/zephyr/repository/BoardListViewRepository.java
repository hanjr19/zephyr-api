package kr.co.zephyr.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import kr.co.zephyr.entity.BoardListViewEntity;

public interface BoardListViewRepository extends JpaRepository<BoardListViewEntity, Integer> {

}
