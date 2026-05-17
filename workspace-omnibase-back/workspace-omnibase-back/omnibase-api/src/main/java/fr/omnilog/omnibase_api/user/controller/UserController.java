package fr.omnilog.omnibase_api.user.controller;

import fr.omnilog.omnibase_api.exceptions.custom_exception.ExistingDataException;
import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import fr.omnilog.omnibase_api.user.dto.UserCreateDto;
import fr.omnilog.omnibase_api.user.dto.UserDto;
import fr.omnilog.omnibase_api.user.entity.User;
import fr.omnilog.omnibase_api.user.mapper.UserMapper;
import fr.omnilog.omnibase_api.user.service.UserService;
import fr.omnilog.omnibase_api.utils.Constant;
import fr.omnilog.omnibase_api.utils.FileUtils;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private static final Logger LOGGER = LogManager.getLogger(UserController.class);
    @Autowired
    private final UserService userService;

    @GetMapping
    @ResponseBody
    public List<UserDto> getUsers() {
        try {
            return userService.getUsers();
        } catch (Exception e) {
            LOGGER.error("get users", e);
        }
        return null;
    }

    @GetMapping("/getUsersByfunction/{functions}")
    @ResponseBody
    public List<UserDto> getUsersByFunction(@PathVariable(value = "functions") List<String> functions) {
        try {
            return userService.getUsers(functions);
        } catch (Exception e) {
            LOGGER.error("get users", e);
        }
        return null;
    }

    @GetMapping("/{id}")
    @ResponseBody
    public ResponseEntity<Object> getById(@PathVariable(value = "id") Long id) {
        try {
            UserCreateDto response = userService.findById(id);
            if (response == null) {
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (NotFoundException e) {
            e.printStackTrace();
            LOGGER.error(" get message d'error NotFoundException: "+e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (ExistingDataException e) {
            e.printStackTrace();
            LOGGER.error(" get message d'error ExistingDataException: "+e);
            return new ResponseEntity<>(e, HttpStatus.NOT_FOUND);
        }catch (Exception e){
            e.printStackTrace();
            LOGGER.error(" get message d'error Exception: "+e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping
    @ResponseBody
    public UserDto createUser(@RequestBody UserCreateDto userCreateDto) {
        try {
            User userSave = userService.createUser(userCreateDto);
            return UserMapper.userToDto(userSave);
        } catch (Exception e) {
            e.printStackTrace();
            LOGGER.error("create error", e);
        }
        return null;
    }

    @PutMapping("/{id}")
    @ResponseBody
    public ResponseEntity<Object> updateUser(@PathVariable(value = "id") Long id, @RequestBody UserCreateDto userCreateDto) {
        try {
            userCreateDto.setUserId(id);
            UserCreateDto response = userService.updateUser(userCreateDto);
            if (response == null) {
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
            LOGGER.error(" update message d'error Exception: "+e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    @ResponseBody
    public UserDto deleteUser(@PathVariable(value = "id") Long id) {
        return UserMapper.userToDto(userService.deleteUser(id));
    }

    @RequestMapping("/{id}/{filename}")
    @ResponseBody
    public void downloadResourceSubfolder(HttpServletResponse response, @PathVariable String id, @PathVariable String filename)
            throws IOException {
        String path = FileUtils.getSubFolderPath(Constant.FOLDER_PROFILE_IMAGE, id + "/" + filename);
        FileUtils.downloadFile(response, path);
    }


    @PostMapping("/login")
    public ResponseEntity<Object> auth(@RequestBody UserDto userDto) {
        try {
            UserDto response = userService.authenticate(userDto);
            if (response == null) {
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(Map.of("message", "Email ou mot de passe incorrect", "hasError", "true"), HttpStatus.FORBIDDEN);
        }
    }

    @GetMapping("/getUsersWherefunctionNotIn/{functions}")
    @ResponseBody
    public List<UserDto> getUsersWhereFunctionNotIn(@PathVariable(value = "functions") List<String> notInfunctions) {
        try {
            return userService.getUsersWhereFunctionNotIn(notInfunctions);
        } catch (Exception e) {
            LOGGER.error("get users", e);
        }
        return null;
    }



    // findProfilePictureById

}
