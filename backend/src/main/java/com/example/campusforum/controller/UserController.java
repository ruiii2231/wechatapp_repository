package com.example.campusforum.controller;

import com.example.campusforum.dto.response.Result;
import com.example.campusforum.entity.User;
import com.example.campusforum.service.UserService;
import com.example.campusforum.util.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@Tag(name = "用户管理", description = "用户登录、注册、信息查询")
public class UserController {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    public UserController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    @Operation(summary = "微信登录", description = "通过openid登录或注册")
    public ResponseEntity<Result> login(@RequestBody UserLoginRequest request) {
        if (request.openid() == null || request.openid().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Result.fail(400, "openid不能为空"));
        }

        User user = userService.findByOpenid(request.openid().trim());
        if (user == null) {
            user = new User();
            user.setOpenid(request.openid().trim());
            String nickname = (request.nickname() != null && !request.nickname().trim().isEmpty()) 
                    ? request.nickname().trim() 
                    : "用户" + System.currentTimeMillis();
            user.setUsername(nickname.length() > 20 ? nickname.substring(0, 20) : nickname);
            user.setAvatar(request.avatar());
            user.setStatus(1);
            userService.save(user);
        } else {
            if (user.getStatus() == 0) {
                return ResponseEntity.status(403).body(Result.fail(403, "账号已被禁用"));
            }
            if (request.nickname() != null && !request.nickname().trim().isEmpty()) {
                user.setUsername(request.nickname().trim());
                userService.updateById(user);
            }
        }

        String token = jwtUtil.generateToken(user.getId().toString());
        return ResponseEntity.ok(Result.success(new LoginResponse(user, token)));
    }

    @GetMapping("/info")
    @Operation(summary = "获取用户信息", description = "根据token获取用户信息")
    public ResponseEntity<Result> getUserInfo(@RequestAttribute("userId") String userId) {
        try {
            Long id = Long.parseLong(userId);
            User user = userService.getById(id);
            if (user == null) {
                return ResponseEntity.status(404).body(Result.fail(404, "用户不存在"));
            }
            if (user.getStatus() == 0) {
                return ResponseEntity.status(403).body(Result.fail(403, "账号已被禁用"));
            }
            return ResponseEntity.ok(Result.success(user));
        } catch (NumberFormatException e) {
            return ResponseEntity.badRequest().body(Result.fail(400, "用户ID格式错误"));
        }
    }

    @PutMapping("/info")
    @Operation(summary = "更新用户信息", description = "更新用户个人资料")
    public ResponseEntity<Result> updateUserInfo(@RequestAttribute("userId") String userId, @RequestBody UserUpdateRequest request) {
        try {
            Long id = Long.parseLong(userId);
            User user = userService.getById(id);
            if (user == null) {
                return ResponseEntity.status(404).body(Result.fail(404, "用户不存在"));
            }

            if (request.username() != null && !request.username().trim().isEmpty()) {
                String newUsername = request.username().trim();
                if (newUsername.length() > 20) {
                    return ResponseEntity.badRequest().body(Result.fail(400, "用户名长度不能超过20个字符"));
                }
                User existingUser = userService.findByUsername(newUsername);
                if (existingUser != null && !existingUser.getId().equals(id)) {
                    return ResponseEntity.badRequest().body(Result.fail(400, "用户名已被使用"));
                }
                user.setUsername(newUsername);
            }
            if (request.avatar() != null) user.setAvatar(request.avatar());
            if (request.gender() != null) user.setGender(request.gender());
            if (request.phone() != null) user.setPhone(request.phone());
            if (request.email() != null) user.setEmail(request.email());
            if (request.school() != null) user.setSchool(request.school());
            if (request.studentId() != null) user.setStudentId(request.studentId());
            if (request.bio() != null) user.setBio(request.bio());

            userService.updateById(user);
            return ResponseEntity.ok(Result.success(user));
        } catch (NumberFormatException e) {
            return ResponseEntity.badRequest().body(Result.fail(400, "用户ID格式错误"));
        }
    }

    @PostMapping("/register")
    @Operation(summary = "用户注册", description = "创建新用户（用户名密码方式）")
    public ResponseEntity<Result> register(@RequestBody UserRegisterRequest request) {
        if (request.username() == null || request.username().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Result.fail(400, "用户名不能为空"));
        }
        if (request.password() == null || request.password().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Result.fail(400, "密码不能为空"));
        }
        if (request.password().length() < 6) {
            return ResponseEntity.badRequest().body(Result.fail(400, "密码长度不能少于6位"));
        }

        User existingByUsername = userService.findByUsername(request.username().trim());
        if (existingByUsername != null) {
            return ResponseEntity.badRequest().body(Result.fail(400, "用户名已被使用"));
        }

        User user = new User();
        user.setOpenid("local_" + System.currentTimeMillis());
        user.setUsername(request.username().trim());
        user.setPassword(request.password().trim());
        user.setStatus(1);
        userService.save(user);

        String token = jwtUtil.generateToken(user.getId().toString());
        return ResponseEntity.ok(Result.success(new LoginResponse(user, token)));
    }

    public record UserLoginRequest(
            @NotBlank(message = "openid不能为空") String openid,
            String nickname,
            String avatar
    ) {}

    public record UserRegisterRequest(
            @NotBlank(message = "用户名不能为空") String username,
            @NotBlank(message = "密码不能为空") @Size(min = 6, message = "密码长度不能少于6位") String password
    ) {}

    public record LoginResponse(User user, String token) {}

    public record UserUpdateRequest(
            String username,
            String avatar,
            Integer gender,
            String phone,
            String email,
            String school,
            String studentId,
            String bio
    ) {}

}
