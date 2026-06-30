package com.flix.video_catalog.service;

import com.flix.video_catalog.entity.Video;
import com.flix.video_catalog.repository.VideoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VideoService {

    @Autowired
    private VideoRepository videoRepository;

    public void saveAll(List<Video> videos) {
        videoRepository.saveAll(videos);
    }

    public String getVideo(String name) {
        var video = videoRepository.findByName(name)
                .orElseThrow(() -> new RuntimeException("No video found"));

        return video.getPath();
    }

    public List<Video> getVideos() {
        return videoRepository.findAll();
    }
}
