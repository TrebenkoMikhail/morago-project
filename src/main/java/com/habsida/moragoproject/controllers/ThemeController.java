package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.models.Theme;
import com.habsida.moragoproject.service.ThemeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/themes")
public class ThemeController {

    @Autowired
    private ThemeService themeService;

    public ThemeController(ThemeService themeService) {
        this.themeService = themeService;
    }

    @PostMapping
    public Theme createTheme(@RequestBody Theme theme) {
        return themeService.createTheme(theme);
    }

    @GetMapping("/{id}")
    public Theme getThemeById(@PathVariable Long id) {
        return themeService.getThemeById(id);
    }

    @GetMapping
    public List<Theme> getAllThemes() {
        return themeService.getAllThemes();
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
