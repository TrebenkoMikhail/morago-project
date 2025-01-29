package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.dtos.PageDto;
import com.habsida.moragoproject.models.entities.Theme;
import com.habsida.moragoproject.service.ThemeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/themes")
public class ThemeController {

    private final ThemeService themeService;

    @PostMapping(name = "/new")
    public Theme createTheme(@RequestBody Theme theme) {
        return themeService.createTheme(theme);
    }

    @GetMapping("/{id}")
    public Theme getThemeById(@PathVariable Long id) {
        return themeService.getThemeById(id);
    }

    @GetMapping
    public PageDto<Theme> getAllThemes(@RequestParam(defaultValue = "0") int page,
                                       @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return themeService.getAllThemes(pageable);
    }

    @PutMapping("/{id}")
    public Theme updateTheme(@PathVariable Long id, @RequestBody Theme themeDetails) {
        return themeService.updateTheme(id, themeDetails);
    }
    @DeleteMapping("/{id}")
    public void deleteTheme(@PathVariable Long id) {
        themeService.deleteTheme(id);
    }

}
