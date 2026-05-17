package fr.omnilog.omnibase_api.user.service;

import fr.omnilog.omnibase_api.exceptions.custom_exception.ExistingDataException;
import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import fr.omnilog.omnibase_api.user.dto.SkillDto;
import fr.omnilog.omnibase_api.user.entity.Skill;
import fr.omnilog.omnibase_api.user.mapper.UserMapper;
import fr.omnilog.omnibase_api.user.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.ParseException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SkillService {
    private final SkillRepository skillRepository;
    private final UserMapper userMapper;

    public List<SkillDto> findAll() {
        return this.skillRepository.findAll().stream()
                .map(UserMapper::skillToDto)
                .collect(Collectors.toList());
    }

    @Transactional(rollbackFor = { RuntimeException.class, Exception.class})
    public SkillDto create(SkillDto skillDto) {
        if (skillDto.getName() == null) {
            throw new NotFoundException("  Prière renseigner obligatoirement l'attribut nom");
        }

        if (skillDto.getColor() == null) {
            throw new NotFoundException("  Prière renseigner obligatoirement l'attribut color");
        }
        // Verify if id exist in eventType
        Skill existingSkillName = this.skillRepository.findByName(skillDto.getName());
        if(existingSkillName != null){
            throw new ExistingDataException(" cette technologie -> "+skillDto.getName()+" existe déjà dans le  SI ");
        }

        Skill existingSkillColor = this.skillRepository.findByColor(skillDto.getColor());
        if(existingSkillColor != null){
            throw new ExistingDataException(" cette color -> "+skillDto.getColor()+" existe déjà dans le  SI ");
        }

        Skill skill = UserMapper.dtoToSkill(skillDto);
        Skill skillSaved = this.skillRepository.save(skill);
        return UserMapper.skillToDto(skillSaved);
    }

    @Transactional(rollbackFor = { RuntimeException.class, Exception.class, ParseException.class})
    public SkillDto update(SkillDto skillDto) throws Exception {
        if (skillDto.getId() == null) {
            throw new NotFoundException(" Prière renseigner obligatoirement l'attribut id ");
        }

        // Verify if id exist in bd
        Optional<Skill> existingSkill = this.skillRepository.findById(skillDto.getId());
        if(existingSkill.isEmpty()){
            throw new NotFoundException(" id -> "+skillDto.getId()+" non trouvé dans le  SI ");
        }

        Skill _existingSkill = existingSkill.get();

        Skill existingSkillName = this.skillRepository.findByName(skillDto.getName());
        if(existingSkillName != null && !existingSkill.get().getName().equalsIgnoreCase(skillDto.getName())){
            throw new ExistingDataException(" cette technologie -> "+skillDto.getName()+" existe déjà dans le  SI ");
        }

        Skill existingSkillColor = this.skillRepository.findByColor(skillDto.getColor());
        if(existingSkillColor != null
                && !existingSkill.get().getId().equals(skillDto.getId())){
            throw new ExistingDataException(" cette color -> "+skillDto.getColor()+" existe déjà dans le  SI ");
        }

        if(!skillDto.getName().isEmpty()){
            _existingSkill.setName( skillDto.getName() );
        }
        if(!skillDto.getColor().isEmpty()){
            _existingSkill.setColor( skillDto.getColor() );
        }

        Skill skillSaved = this.skillRepository.save(_existingSkill);
        return UserMapper.skillToDto(skillSaved);
    }

    @Transactional(rollbackFor = { RuntimeException.class, Exception.class})
    public void  deleteById(Long id) {
        if (id == null) {
            throw new NotFoundException(" Prière renseigner obligatoirement l'attribut id ");
        }
        // Verify if id exist in Skill
        Optional<Skill> existingSkill = skillRepository.findById(id);
        if(existingSkill.isEmpty()){
            throw new NotFoundException(" id -> "+id+" non trouvé dans le  SI ");
        }
        // Maj in BD
        skillRepository.delete(existingSkill.get());
    }


}
