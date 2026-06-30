package com.flix.video_catalog.controller;

import com.flix.video_catalog.entity.Video;
import com.flix.video_catalog.service.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/videos")
public class VideoController {

    @Autowired
    private VideoService videoService;

    @PostMapping("/video/save")
    public ResponseEntity<String> saveVideos(@RequestBody List<Video> videos) {
        videoService.saveAll(videos);
        return ResponseEntity.status(HttpStatus.CREATED).body("Videos saved successfully!");
    }

    @GetMapping("/video/{name}")
    public String getVideoPath(@PathVariable String name) {
        return videoService.getVideo(name);
    }

    @GetMapping("/video/all")
    public List<Video> getVideos() {
        return videoService.getVideos();
    }
}
