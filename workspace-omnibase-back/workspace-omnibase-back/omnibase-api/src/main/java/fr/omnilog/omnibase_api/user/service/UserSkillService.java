package fr.omnilog.omnibase_api.user.service;

import fr.omnilog.omnibase_api.user.entity.UserSkill;
import fr.omnilog.omnibase_api.user.repository.UserSkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserSkillService {
    private final UserSkillRepository userSkillRepository;

    public List<UserSkill> findAll() {
        return this.userSkillRepository.findAll();
    }

    public List<UserSkill> findAllByUserId(Long idUser) {
        return this.userSkillRepository.findAllByUserId(idUser);
    }

    public UserSkill createUserSkill(UserSkill userSkill) {
        UserSkill userSkillToSave = null;
        System.out.println(" userSkill.getUser().getId() ===> "+userSkill.getUser().getId());
        System.out.println(" userSkill ===> "+userSkill);
        if(!ObjectUtils.isEmpty(userSkill.getSkill())){
            userSkill.setId(userSkill.getUser().getId()+""+userSkill.getSkill().getId());
            userSkillToSave = this.userSkillRepository.save(userSkill);
        }
        return userSkillToSave;
    }
    public UserSkill edit(UserSkill userSkill) {
        return this.userSkillRepository.save(userSkill);
    }
    public void delete(UserSkill userSkill){
        this.userSkillRepository.delete(userSkill);
    }
}
