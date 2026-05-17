package fr.omnilog.omnibase_api.user.service;

import fr.omnilog.omnibase_api.exceptions.custom_exception.ExistingDataException;
import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import fr.omnilog.omnibase_api.user.dto.FunctionDto;
import fr.omnilog.omnibase_api.user.entity.Function;
import fr.omnilog.omnibase_api.user.mapper.UserMapper;
import fr.omnilog.omnibase_api.user.repository.FunctionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.text.ParseException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FunctionService {

    private final FunctionRepository functionRepository;

    public List<FunctionDto> findAll() {
        return this.functionRepository.findAll().stream()
                .map(UserMapper::functionToDto)
                .collect(Collectors.toList());
    }


    @Transactional(rollbackFor = { RuntimeException.class, Exception.class, ParseException.class})
    public FunctionDto create(FunctionDto functionDto) {
        if (functionDto.getName() == null) {
            throw new NotFoundException("  Renseigner le nom de la fonction");
        }

        // Verify if id exist in eventType
        Function existingFunctionName = this.functionRepository.findByCode(functionDto.getCode());
        if(existingFunctionName != null){
            throw new ExistingDataException(" cette technologie -> "+functionDto.getName()+" existe déjà dans le  SI ");
        }
        Function function = UserMapper.dtoToFunction(functionDto);
        Function functionSaved = this.functionRepository.save(function);
        return UserMapper.functionToDto(functionSaved);
    }

    @Transactional(rollbackFor = { RuntimeException.class, Exception.class, ParseException.class})
    public FunctionDto update(FunctionDto functionDto) throws Exception {
        if (functionDto.getId() == null) {
            throw new NotFoundException("Prière renseigner obligatoirement l'attribut id");
        }

        // Verify if id exist in bd
        Optional<Function> existingFunction = this.functionRepository.findById(functionDto.getId());
        if(existingFunction.isEmpty()){
            throw new NotFoundException("Id -> "+ functionDto.getId() +" non trouvé dans le SI");
        }

        Function _existingFunction = existingFunction.get();

        Function existingFunctionCode = this.functionRepository.findByCode(functionDto.getCode());
        if(existingFunctionCode != null && !existingFunction.get().getName().equalsIgnoreCase(functionDto.getName())){
            throw new ExistingDataException("Cette fonction -> "+functionDto.getName()+" existe déjà dans le  SI");
        }

        if(!ObjectUtils.isEmpty(functionDto.getName())){
            _existingFunction.setName(functionDto.getName());
        }

        Function functionSaved = this.functionRepository.save(_existingFunction);
        return UserMapper.functionToDto(functionSaved);
    }

    @Transactional(rollbackFor = { RuntimeException.class, Exception.class})
    public void  deleteById(Long id) {
        if (id == null) {
            throw new NotFoundException(" Prière renseigner obligatoirement l'attribut id ");
        }
        // Verify if id exist in Function
        Optional<Function> existingFunction = functionRepository.findById(id);
        if(existingFunction.isEmpty()){
            throw new NotFoundException(" id -> "+id+" non trouvé dans le  SI ");
        }
        // Maj in BD
        functionRepository.delete(existingFunction.get());
    }

    public List<FunctionDto> getFunctionsByCodes(List<String> functionCodes) {
        return this.functionRepository.findByCodeIn(functionCodes).stream()
                .map(UserMapper::functionToDto)
                .toList();
    }

    public List<FunctionDto> getFunctionsByCodeNotIn(List<String> functionCodes) {
        return this.functionRepository.findByCodeNotIn(functionCodes).stream()
                .map(UserMapper::functionToDto)
                .toList();
    }

}
