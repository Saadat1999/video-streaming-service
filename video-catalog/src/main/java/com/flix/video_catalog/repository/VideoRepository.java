package com.flix.video_catalog.repository;

import com.flix.video_catalog.entity.Video;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

@Repository
public interface VideoRepository extends JpaRepository<Video, Long>{

    Optional<Video> findByName(String name);
}
