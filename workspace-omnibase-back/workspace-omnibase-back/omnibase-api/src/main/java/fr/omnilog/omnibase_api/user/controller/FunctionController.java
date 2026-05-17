package fr.omnilog.omnibase_api.user.controller;

import fr.omnilog.omnibase_api.exceptions.custom_exception.ExistingDataException;
import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import fr.omnilog.omnibase_api.user.dto.FunctionDto;
import fr.omnilog.omnibase_api.user.service.FunctionService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/functions")
public class FunctionController {
    private static final Logger LOGGER = LogManager.getLogger(FunctionController.class);
    @Autowired
    private final FunctionService functionService;

    public FunctionController(FunctionService functionService) {
        this.functionService = functionService;
    }

    @GetMapping
    @ResponseBody
    public List<FunctionDto> findAllFonction() {
        try {
            return this.functionService.findAll();
        } catch (Exception e) {
            LOGGER.error("get functions", e);
        }
        return null;
    }


    @PostMapping()
    public ResponseEntity<Object> create(@RequestBody FunctionDto functionDto) {
        try {
            FunctionDto response = functionService.create(functionDto);
            if (response == null) {
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (NotFoundException e) {
            e.printStackTrace();
            LOGGER.error(" create message d'error NotFoundException: "+e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (ExistingDataException e) {
            e.printStackTrace();
            LOGGER.error(" create message d'error ExistingDataException: "+e);
            return new ResponseEntity<>(e, HttpStatus.NOT_FOUND);
        }catch (Exception e){
            e.printStackTrace();
            LOGGER.error(" create message d'error Exception: "+e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> update(@PathVariable(value = "id") Long id, @RequestBody FunctionDto functionDto) {
        try {
            functionDto.setId(id);
            FunctionDto response = functionService.update(functionDto);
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
            LOGGER.error(" update message d'error Exception: "+e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteById(@PathVariable(value = "id") Long id) {
        try {
            functionService.deleteById(id);
            return new ResponseEntity<>(null, HttpStatus.OK);
        } catch (NotFoundException e) {
            e.printStackTrace();
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (ExistingDataException e) {
            e.printStackTrace();
            return new ResponseEntity<>(e, HttpStatus.NOT_FOUND);
        }catch (Exception e){
            e.printStackTrace();
            LOGGER.error(" update message d'error Exception: "+e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/codes/{functions}")
    @ResponseBody
    public List<FunctionDto> getFunctionsByCodes(@PathVariable(value = "functions") List<String> functions) {
        try {
            return functionService.getFunctionsByCodes(functions);
        } catch (Exception e) {
            LOGGER.error("get functions", e);
        }
        return null;
    }

    @GetMapping("/codes-not-in/{functions}")
    @ResponseBody
    public List<FunctionDto> getFunctionsByCodesNotIn(@PathVariable(value = "functions") List<String> functions) {
        try {
            return functionService.getFunctionsByCodeNotIn(functions);
        } catch (Exception e) {
            LOGGER.error("get functions", e);
        }
        return null;
    }

    @GetMapping("/getWhereCodeNotIn/{functions}")
    @ResponseBody
    public List<FunctionDto> getFunctionsWhereCodeNotIn(@PathVariable(value = "functions") List<String> functions) {
        try {
            return functionService.getFunctionsByCodeNotIn(functions);
        } catch (Exception e) {
            LOGGER.error("get functions", e);
        }
        return null;
    }

}
