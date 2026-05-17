package fr.omnilog.omnibase_api.user.controller;

import fr.omnilog.omnibase_api.exceptions.custom_exception.ExistingDataException;
import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import fr.omnilog.omnibase_api.user.dto.PermissionDto;
import fr.omnilog.omnibase_api.user.dto.UserCreateDto;
import fr.omnilog.omnibase_api.user.dto.UserPermissionDto;
import fr.omnilog.omnibase_api.user.service.PermissionService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/permissions")
public class PermissionController {
    private static final Logger LOGGER = LogManager.getLogger(PermissionController.class);
    @Autowired
    private final PermissionService permissionService;

    public PermissionController(PermissionService permissionService) {
        this.permissionService = permissionService;
    }

    @GetMapping
    public List<PermissionDto> findAllPermission() {
        try {
            return this.permissionService.findAll();
        } catch (Exception e) {
            LOGGER.error("get permissions", e);
        }
        return null;
    }


    @PostMapping()
    public ResponseEntity<Object> create(@RequestBody PermissionDto permissionDto) {
        try {
            PermissionDto response = permissionService.create(permissionDto);
            if (response == null) {
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (NotFoundException e) {
            LOGGER.error(" create message d'error NotFoundException: "+e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (ExistingDataException e) {
            LOGGER.error(" create message d'error ExistingDataException: "+e);
            return new ResponseEntity<>(e, HttpStatus.NOT_FOUND);
        }catch (Exception e){
            LOGGER.error(" create message d'error Exception: "+e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> update(@PathVariable(value = "id") Long id, @RequestBody PermissionDto permissionDto) {
        try {
            permissionDto.setId(id);
            PermissionDto response = permissionService.update(permissionDto);
            if (response == null) {
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (NotFoundException e) {
            LOGGER.error(" update message d'error NotFoundException: "+e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (ExistingDataException e) {
            LOGGER.error(" update message d'error ExistingDataException: "+e);
            return new ResponseEntity<>(e, HttpStatus.NOT_FOUND);
        }catch (Exception e){
            LOGGER.error(" update message d'error Exception: "+e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable(value = "id") Long id) {
        try {
            permissionService.deleteById(id);
            return new ResponseEntity<>(null, HttpStatus.OK);
        } catch (NotFoundException e) {
            LOGGER.error(" delete message d'error NotFoundException: "+e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (ExistingDataException e) {
            LOGGER.error(" delete message d'error ExistingDataException: "+e);
            return new ResponseEntity<>(e, HttpStatus.NOT_FOUND);
        }catch (Exception e){
            LOGGER.error(" delete message d'error Exception: "+e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    /*

    @GetMapping("/{userId}")
    public ResponseEntity<Object> findPermissionsByUserId(@PathVariable(value = "userId") Long userId) {
        try {
            List<PermissionDto> response = permissionService.findUserPermissionsByUserId(userId);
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
    */

    @GetMapping("/whoseUserHasNot/{userId}")
    public ResponseEntity<Object> whoseUserHasNot(@PathVariable(value = "userId") Long userId) {
        try {
            List<PermissionDto> response = permissionService.findPermissionsWhoseUserHasNot(userId);
            if (response == null) {
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (NotFoundException e) {
            e.printStackTrace();
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (ExistingDataException e) {
            e.printStackTrace();
            return new ResponseEntity<>(e, HttpStatus.NOT_FOUND);
        }catch (Exception e){
            e.printStackTrace();
            LOGGER.error(" whoseUserHasNot message d'error Exception: "+e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
