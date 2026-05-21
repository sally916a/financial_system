package com.example.financial_system_backend.controller;

import com.example.financial_system_backend.dto.LikeListResponse;
import com.example.financial_system_backend.service.LikeListService;
import org.springframework.web.bind.annotation.*;
import com.example.financial_system_backend.dto.LikeListCreateRequest;
import java.util.List;

@RestController
@RequestMapping("/api/likes")
@CrossOrigin(origins = "http://localhost:5173")
public class LikeListController {

    private final LikeListService likeListService;

    public LikeListController(LikeListService likeListService) {
        this.likeListService = likeListService;
    }

    @GetMapping
    public List<LikeListResponse> getLikeList() {
        return likeListService.getLikeList();
    }

    @PostMapping
    public void createLikeList(@RequestBody LikeListCreateRequest request) {
        likeListService.createLikeList(request);
    }

    @PutMapping("/{sn}")
    public void updateLikeList(
            @PathVariable Long sn,
            @RequestBody LikeListCreateRequest request
    ) {
        likeListService.updateLikeList(sn, request);
    }

    @DeleteMapping("/{sn}")
    public void deleteLikeList(@PathVariable Long sn) {
        likeListService.deleteLikeList(sn);
    }
}

