package com.habsida.moragoproject.controllers;
import com.habsida.moragoproject.dtos.LanguageDto;
import com.habsida.moragoproject.dtos.PageDto;
import com.habsida.moragoproject.models.entities.Language;
import com.habsida.moragoproject.service.LanguageService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/languages")
public class LanguageController {

    private final LanguageService languageService;

    @GetMapping
    public PageDto<Language> getAllLanguages(@RequestParam(defaultValue = "0") int page,
                                             @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return languageService.getAllLanguages(pageable);
    }

    @GetMapping("/{id}")
    public Language getLanguageById(@PathVariable Long id) {
        return languageService.getLanguageById(id);
    }

    @PostMapping("/new")
    public Language addLanguage(@RequestBody Language language) {
        return languageService.createLanguage(language);
    }

    @PutMapping("/{id}")
    public Language updateLanguage(@PathVariable Long id, @RequestBody LanguageDto languageDto) {
        return languageService.updateLanguage(id, languageDto);
    }

    @DeleteMapping("/{id}")
    public void deleteLanguage(@PathVariable Long id) {
        languageService.deleteLanguage(id);
    }
}
