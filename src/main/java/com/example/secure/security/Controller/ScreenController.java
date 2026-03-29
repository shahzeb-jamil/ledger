package com.example.secure.security.Controller;

import com.example.secure.security.Entitites.Screen;
import com.example.secure.security.Service.ScreenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/screens")
@RequiredArgsConstructor
public class ScreenController {
    private final ScreenService screenService;

    @PostMapping("/set")
    public ResponseEntity<Screen> setScreenAccessForUser(@RequestBody Screen screen) {
        Screen savedScreen = screenService.setScreenAccess(screen);
        return ResponseEntity.ok(savedScreen);
    }
}
