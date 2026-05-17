package fr.omnilog.omnibase_api.client.controller;

import fr.omnilog.omnibase_api.client.dto.ClientCreateDto;
import fr.omnilog.omnibase_api.client.dto.ClientDto;
import fr.omnilog.omnibase_api.client.service.ClientService;
import fr.omnilog.omnibase_api.exceptions.custom_exception.ExistingDataException;
import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import fr.omnilog.omnibase_api.user.dto.UserCreateDto;
import fr.omnilog.omnibase_api.user.dto.UserDto;
import fr.omnilog.omnibase_api.user.entity.User;
import fr.omnilog.omnibase_api.user.mapper.UserMapper;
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

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {

    @Autowired
    private final ClientService clientService;
    private static final Logger LOGGER = LogManager.getLogger(ClientController.class);

    @GetMapping
    @ResponseBody
    public ResponseEntity<List<ClientDto>> getClients() {
        try {
            return new ResponseEntity<>(clientService.getClients(), HttpStatus.OK);
        } catch (Exception e) {
            LOGGER.error("get users", e);
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{id}")
    @ResponseBody
    public ResponseEntity<ClientCreateDto> getById(@PathVariable(value = "id") Long id) {
        try {
            return new ResponseEntity<>(clientService.findById(id), HttpStatus.OK);
        } catch (Exception e) {
            LOGGER.error("get by id error", e);
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping
    @ResponseBody
    public ResponseEntity<ClientDto> create(@RequestBody ClientCreateDto clientCreateDto) {
        try {
            return new ResponseEntity<>(clientService.createClient(clientCreateDto), HttpStatus.OK);
        } catch (Exception e) {
            LOGGER.error("create error", e);
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @RequestMapping("/{id}/{filename}")
    public void downloadResource(HttpServletResponse response,@PathVariable String id, @PathVariable String filename)
            throws IOException {
        String path = FileUtils.getSubFolderPath(Constant.FOLDER_LOGOS,id + "/" +filename);
        FileUtils.downloadFile(response, path);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateClient(@PathVariable(value = "id") Long id, @RequestBody ClientCreateDto clientCreateDto) {
        try {
            clientCreateDto.setId(id);
            ClientDto response = clientService.updateClient(clientCreateDto);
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

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteUser(@PathVariable(value = "id") Long id, @RequestBody ClientCreateDto clientCreateDto) {

        try {
            clientCreateDto.setId(id);
            ClientDto response = clientService.deleteClient(clientCreateDto);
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
}
