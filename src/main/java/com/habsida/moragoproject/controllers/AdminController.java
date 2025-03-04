package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.models.dtos.*;
import com.habsida.moragoproject.models.entities.*;
import com.habsida.moragoproject.models.enums.ENotificationStatus;
import com.habsida.moragoproject.repository.CallRepository;
import com.habsida.moragoproject.service.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin")
public class AdminController {
    private final UserService userService;
    private final UserDetailsServiceImpl userDetailsService;
    private final TranslatorProfileService translatorProfileService;
    private final DepositService depositService;
    private final CoinService coinService;
    private final CallService callService;
    private final CallRepository callRepository;
    private final DebtorService debtorService;
    private final FileService fileService;
    private final LanguageService languageService;
    private final NotificationService notificationService;
    private final RatingService ratingService;
    private final ThemeService themeService;
    private final UserProfileService userProfileService;
    private final WithdrawalService withdrawalService;
    private final AdminService adminService;

    @PostMapping("/createUser")
    public ResponseEntity<User> createUser(@RequestBody UserDto userDto) {
        return ResponseEntity.ok(userService.createUser(userDto));
    }

    @PostMapping("/updateUserById/{id}")
    public ResponseEntity<User> updateUserById(@PathVariable Long id, @RequestBody User user) {
        User updatedUser = userService.updateUser(id, user);
        return ResponseEntity.ok(updatedUser);
    }

    @DeleteMapping("/deleteUserById/{id}")
    public ResponseEntity<?> deleteUserById(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(Collections.singletonMap("message", "User deleted successfully"));
    }


    @GetMapping("/allUsers")
    public ResponseEntity<PageResponseDto<User>> getAllUsers(@RequestBody PageRequestDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize());
        return ResponseEntity.ok(userService.getAllUsers(pageable));
    }

    @GetMapping("/getUserById/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/getUserByPhone/{phone}")
    public ResponseEntity<Optional<User>> getUserByPhone(@PathVariable String phone) {
        Optional<User> user = userService.getUserByPhone(phone);
        return ResponseEntity.ok(user);
    }

    @PostMapping("/createUserProfile")
    public ResponseEntity<UserProfile> createUserProfile(@RequestBody UserProfileDto userProfileDto) {
        return ResponseEntity.ok(userProfileService.save(userProfileDto));
    }

    @PostMapping("/updateUserProfileById/{id}")
    public ResponseEntity<UserProfile> updateUserProfileById(@PathVariable Long id, @RequestBody UserProfileDto userProfileDto) {
        UserProfile userProfile = userProfileService.update(id, userProfileDto);
        return ResponseEntity.ok(userProfile);
    }

    @DeleteMapping("/deleteUserProfileById/{id}")
    public ResponseEntity<?> deleteUserProfileById(@PathVariable Long id) {
        userProfileService.deleteUser(id);
        return ResponseEntity.ok(Collections.singletonMap("message", "UserProfile deleted successfully"));
    }

    @GetMapping("/getAllUserProfiles")
    public ResponseEntity<PageResponseDto<UserProfile>> getAllUserProFiles(@RequestBody PageRequestDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize());
        return ResponseEntity.ok(userProfileService.getAllUserProfiles(pageable));
    }

    @GetMapping("/getUserProfileById/{id}")
    public ResponseEntity<UserProfile> getUserProfileById(@PathVariable Long id) {
        UserProfile userProfile = userProfileService.getUserById(id);
        return ResponseEntity.ok(userProfile);
    }

    @PostMapping("/createTranslator")
    public ResponseEntity<TranslatorProfile> createTranslator(@RequestBody TranslatorProfileDto translatorProfileDto) {
        TranslatorProfile translatorProfile = translatorProfileService.save(translatorProfileDto);
        return ResponseEntity.ok(translatorProfile);
    }

    @DeleteMapping("/deleteTranslator/{id}")
    public ResponseEntity<?> deleteTranslator(@PathVariable Long id) {
        translatorProfileService.deleteById(id);
        return ResponseEntity.ok(Collections.singletonMap("message", "Translator deleted successfully"));
    }

    @GetMapping("/getAllTranslators")
    public ResponseEntity<PageResponseDto<TranslatorProfile>> getAllTranslators(@RequestBody PageRequestDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize());
        return ResponseEntity.ok(translatorProfileService.findAll(pageable));
    }

    @GetMapping("/getTranslatorById/{id}")
    public ResponseEntity<Optional<TranslatorProfile>> getTranslatorById(@PathVariable Long id) {
        Optional<TranslatorProfile> translatorProfile = translatorProfileService.getTranslatorById(id);
        return ResponseEntity.ok(translatorProfile);
    }

    @PostMapping("/createCall")
    public ResponseEntity<Long> createCall(@RequestBody CallDto callDto) {
        return ResponseEntity.ok(callService.createCall(callDto.getTranslatorPhone(), callDto.getThemeName()));
    }

    @DeleteMapping("/deleteCallById/{id}")
    public ResponseEntity<?> deleteCallById(@PathVariable Long id) {
        callService.deleteCall(id);
        return ResponseEntity.ok(Collections.singletonMap("message", "Call deleted successfully"));
    }

    @GetMapping("/getCallById/{id}")
    public ResponseEntity<Call> getCallById(@PathVariable Long id) {
        Call call = callRepository.findById(id).orElseThrow(() -> new RuntimeException("Call not found"));
        return ResponseEntity.ok(call);
    }

    @GetMapping("/getAllCalls")
    public ResponseEntity<PageResponseDto<Call>> getAllCalls(@RequestBody PageRequestDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize());
        return ResponseEntity.ok(callService.getAllCall(pageable));
    }

    @PostMapping("/createDebtor")
    public ResponseEntity<?> createDebtor(@RequestBody DepositDto depositDto) {
        try {
            Debtor newDebtor = debtorService.createDebtor(depositDto);
            return ResponseEntity.ok(newDebtor);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error creating debtor.");
        }
    }

    @GetMapping("/getAllDebtors")
    public ResponseEntity<PageResponseDto<Debtor>> getAllDebtors(@RequestBody PageRequestDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize());
        return ResponseEntity.ok(debtorService.getAllDebtor(pageable));
    }

    @GetMapping("/getDebtorById/{id}")
    public ResponseEntity<Debtor> getDebtorById(@PathVariable Long id) {
        Debtor debtor = debtorService.getById(id);
        return ResponseEntity.ok(debtor);
    }

    @DeleteMapping("/deleteDebtorById/{id}")
    public ResponseEntity<?> deleteDebtorById(@PathVariable Long id) {
        debtorService.deleteDebtor(id);
        return ResponseEntity.ok(Collections.singletonMap("message", "Debtor deleted successfully"));
    }

    @PostMapping("/createDeposit")
    public ResponseEntity<?> createDeposit(@RequestBody DepositDto depositDto, User user) {
        Deposit deposit = depositService.saveDeposit(depositDto, user);
        return ResponseEntity.ok(deposit);
    }

    @DeleteMapping("/deleteDeposit/{id}")
    public ResponseEntity<?> deleteDeposit(@PathVariable Long id) {
        depositService.deleteById(id);
        return ResponseEntity.ok(Collections.singletonMap("message", "Deposit deleted successfully"));
    }

    @GetMapping("/getDepositByUser/{user}")
    public ResponseEntity<PageResponseDto<Deposit>> getDepositByUser(@PathVariable User user, @RequestBody PageRequestDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize());
        PageResponseDto<Deposit> deposit = depositService.findByUser(user, pageable);
        return ResponseEntity.ok(deposit);
    }

    @GetMapping("/getDepositById/{id}")
    public ResponseEntity<Deposit> getDepositById(@PathVariable Long id) {
        Deposit deposit = depositService.getById(id);
        return ResponseEntity.ok(deposit);
    }

    @GetMapping("/getAllDeposits")
    public ResponseEntity<PageResponseDto<Deposit>> getAllDeposits(@RequestBody PageRequestDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize());
        return ResponseEntity.ok(depositService.findAll(pageable));
    }

    @DeleteMapping("/deleteFileById/{id}")
    public ResponseEntity<?> deleteFileById(@PathVariable Long id, boolean useS3) {
        fileService.delete(id, useS3);
        return ResponseEntity.ok(Collections.singletonMap("message", "File deleted successfully"));
    }

    @GetMapping("/getAllFiles")
    public ResponseEntity<PageResponseDto<File>> getAllFiles(@RequestBody PageRequestDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize());
        return ResponseEntity.ok(fileService.findAll(pageable));
    }

    @GetMapping("/getFileById/{id}")
    public ResponseEntity<File> getFileById(@PathVariable Long id) {
        File file = fileService.findById(id);
        return ResponseEntity.ok(file);
    }

    @PostMapping("/createLanguage")
    public ResponseEntity<Language> createLanguage(@RequestBody Language language) {
        Language newLanguage = languageService.createLanguage(language);
        return ResponseEntity.ok(newLanguage);
    }

    @PostMapping("/updateLanguageById/{id}")
    public ResponseEntity<Language> updateLanguageById(@PathVariable Long id, @RequestBody LanguageDto languageDto) {
        Language language = languageService.updateLanguage(id, languageDto);
        return ResponseEntity.ok(language);
    }

    @DeleteMapping("/deleteLanguageById/{id}")
    public ResponseEntity<?> deleteLanguageById(@PathVariable Long id) {
        languageService.deleteLanguage(id);
        return ResponseEntity.ok(Collections.singletonMap("message", "Language deleted successfully"));
    }

    @GetMapping("/getAllLanguages")
    public ResponseEntity<PageResponseDto<Language>> getAllLanguages(@RequestBody PageRequestDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize());
        return ResponseEntity.ok(languageService.getAllLanguages(pageable));
    }

    @GetMapping("/getLanguageById/{id}")
    public ResponseEntity<Language> getLanguageById(@PathVariable Long id) {
        Language language = languageService.getLanguageById(id);
        return ResponseEntity.ok(language);
    }

    @PostMapping("/createNotification")
    public ResponseEntity<Notification> createNotification(@RequestBody ENotificationStatus notification, String text) {
        return ResponseEntity.ok(notificationService.createNotification(notification, text));
    }

    @PostMapping("/approveNotificationById/{id}")
    public ResponseEntity<Notification> approveNotificationById(@PathVariable Long id) {
        Notification notification = notificationService.approveNotification(id);
        return ResponseEntity.ok(notification);
    }

    @PostMapping("/rejectNotificationById/{id}")
    public ResponseEntity<Notification> rejectNotification(@PathVariable Long id, @RequestParam String text) {
        Notification rejectedNotification = notificationService.rejectNotification(id, text);
        return ResponseEntity.ok(rejectedNotification);
    }

    @DeleteMapping("/deleteNotificationById/{id}")
    public ResponseEntity<?> deleteNotificationById(@PathVariable Long id) {
        notificationService.deleteNotification(id);
        return ResponseEntity.ok(Collections.singletonMap("message", "Notification deleted successfully"));
    }

    @GetMapping("/getAllNotifications")
    public ResponseEntity<PageResponseDto<Notification>> getAllNotifications() {
        PageResponseDto<Notification> allNotifications = (PageResponseDto<Notification>) notificationService.getNotifications();
        return ResponseEntity.ok(allNotifications);
    }

    @GetMapping("/getPendingNotifications")
    public ResponseEntity<PageResponseDto<Notification>> getPendingNotifications() {
        PageResponseDto<Notification> notifications = (PageResponseDto<Notification>) notificationService.getPendingNotifications();
        return ResponseEntity.ok(notifications);
    }

    @GetMapping("/getNotificationById/{id}")
    public ResponseEntity<Optional<Notification>> getNotificationById(@PathVariable Long id) {
        Optional<Notification> notification = notificationService.getNotificationById(id);
        return ResponseEntity.ok(notification);
    }

    @PostMapping("/setCoinCourse")
    public ResponseEntity<?> setCourse(@RequestBody CoinDto coinDto) {
        try {
            if (coinDto.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("DTO is empty or information not full");
            }
            coinService.createCoin(coinDto);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ResponseEntity.ok("Course set");
    }

    @PostMapping("/updateCoinById/{id}")
    public ResponseEntity<Coin> updateCoinById(@PathVariable Long id, @RequestBody CoinDto coinDto) {
        Coin coin = coinService.updateCoinById(id, coinDto);
        return ResponseEntity.ok(coin);
    }

    @DeleteMapping("/deleteCoinById/{id}")
    public ResponseEntity<?> deleteCoinById(@PathVariable Long id) {
        coinService.deleteCoin(id);
        return ResponseEntity.ok(Collections.singletonMap("message", "Coin deleted successfully"));
    }


    @GetMapping("/getCoinLastCourse")
    public ResponseEntity<?> getLastCourse() {
        return ResponseEntity.ok(coinService.getLastCourse());
    }

    @GetMapping("/getAllCoins")
    public ResponseEntity<PageResponseDto<Coin>> getAllCoins(@RequestBody PageRequestDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize());
        return ResponseEntity.ok(coinService.getAllCoins(pageable));
    }

    @GetMapping("/getCoinById/{id}")
    public ResponseEntity<Optional<Coin>> getCoinById(@PathVariable Long id) {
        Optional<Coin> coin = coinService.getCoinById(id);
        return ResponseEntity.ok(coin);
    }

    @PostMapping("/createRating")
    public ResponseEntity<?> createRating(@RequestBody @Valid RatingDto dto) {
        try {
            if (dto.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("DTO is empty or information not full");
            }
            ratingService.createRating(dto.getGrade(), dto.getRecipientPhone());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ResponseEntity.ok("Rating successfully created");
    }

    @DeleteMapping("/deleteRatingById/{id}")
    public ResponseEntity<?> deleteRatingById(@PathVariable Long id) {
        ratingService.deleteRating(id);
        return ResponseEntity.ok(Collections.singletonMap("message", "Rating deleted successfully"));
    }


    @GetMapping("/getRatingById/{id}")
    public ResponseEntity<Optional<Rating>> getRatingById(@PathVariable Long id) {
        Optional<Rating> rating = ratingService.getRatingById(id);
        return ResponseEntity.ok(rating);
    }

    @GetMapping("/getRatingByUser/{user}")
    public ResponseEntity<Optional<Rating>> getRatingByUser(@PathVariable User user) {
        Optional<Rating> rating = ratingService.getRatingByUser(user);
        return ResponseEntity.ok(rating);
    }

    @GetMapping("/getAllRating")
    public ResponseEntity<PageResponseDto<Rating>> getAllRating(@RequestBody PageRequestDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize());
        return ResponseEntity.ok(ratingService.getAllRating(pageable));
    }

    @PostMapping("/createTheme")
    public ResponseEntity<Theme> createTheme(@RequestBody Theme theme) {
        return ResponseEntity.ok(themeService.createTheme(theme));
    }

    @PostMapping("/updateThemeById/{id}")
    public ResponseEntity<Theme> updateThemeById(@PathVariable Long id, @RequestBody Theme updatedThemeDetails) {
        Theme updatedTheme = themeService.updateTheme(id, updatedThemeDetails);
        return ResponseEntity.ok(updatedTheme);
    }

    @DeleteMapping("/deleteThemeById/{id}")
    public ResponseEntity<?> deleteThemeById(@PathVariable Long id) {
        themeService.deleteTheme(id);
        return ResponseEntity.ok(Collections.singletonMap("message", "Theme deleted successfully"));
    }


    @GetMapping("/getAllThemes")
    public ResponseEntity<PageResponseDto<Theme>> getAllThemes(@RequestBody PageRequestDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize());
        return ResponseEntity.ok(themeService.getAllThemes(pageable));
    }

    @GetMapping("/getThemeById/{id}")
    public ResponseEntity<Theme> getThemeById(@PathVariable Long id) {
        Theme theme = themeService.getThemeById(id);
        return ResponseEntity.ok(theme);
    }

    @GetMapping("/getThemeByName/{name}")
    public ResponseEntity<Theme> getThemeByName(@PathVariable String name) {
        Theme theme = themeService.getThemeByName(name);
        return ResponseEntity.ok(theme);
    }

    @PostMapping("/createWithdrawal")
    public ResponseEntity<Withdrawal> createWithdrawal(@RequestBody @Valid WithdrawalDto dto) {
        Withdrawal withdrawal = withdrawalService.createWithdrawal(dto);
        return ResponseEntity.ok(withdrawal);
    }

    @PostMapping("/updateWithdrawalById/{id}")
    public ResponseEntity<?> updateWithdrawalById(@PathVariable Long id, @RequestBody WithdrawalDto withdrawalDto) {
        Withdrawal updatedWithdrawal = withdrawalService.update(id, withdrawalDto);
        return ResponseEntity.ok(updatedWithdrawal);
    }

    @DeleteMapping("/deleteWithdrawalById/{id}")
    public ResponseEntity<?> deleteWithdrawalById(@PathVariable Long id) {
        Withdrawal withdrawal = withdrawalService.getById(id);
        withdrawalService.delete(withdrawal);
        return ResponseEntity.ok("Withdrawal deleted successfully");
    }

    @PutMapping("/approveWithdrawalById/{id}")
    public ResponseEntity<?> approveWithdrawalById(@PathVariable Long id) {
        Withdrawal withdrawal = adminService.approvedWithdrawal(id);
        return ResponseEntity.ok(withdrawal);
    }

    @PutMapping("/rejectedWithdrawalById/{id}")
    public ResponseEntity<?> rejectedWithdrawalById(@PathVariable Long id) {
        Withdrawal withdrawal = adminService.rejectedWithdrawal(id);
        return ResponseEntity.ok(withdrawal);
    }

    @GetMapping("/getWithdrawalById/{id}")
    public ResponseEntity<Withdrawal> getWithdrawalById(@PathVariable Long id) {
        Withdrawal withdrawal = withdrawalService.getById(id);
        return ResponseEntity.ok(withdrawal);
    }

    @GetMapping("/getAllWithdrawals")
    public ResponseEntity<PageResponseDto<Withdrawal>> getAllWithdrawals() {
        PageResponseDto<Withdrawal> withdrawals = withdrawalService.getAllWithdrawals();
        return ResponseEntity.ok(withdrawals);
    }

    @GetMapping("/getWithdrawalByUser/{user}")
    public ResponseEntity<PageResponseDto<Withdrawal>> getWithdrawalByUser(@PathVariable User user, PageRequestDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize());
        PageResponseDto<Withdrawal> withdrawalByUser = withdrawalService.findByUser(user, pageable);
        return ResponseEntity.ok(withdrawalByUser);
    }
}