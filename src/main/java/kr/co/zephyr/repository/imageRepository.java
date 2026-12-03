package kr.co.zephyr.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kr.co.zephyr.entity.ImageEntity;

@Repository
public interface imageRepository extends JpaRepository<ImageEntity,Integer> {

}
