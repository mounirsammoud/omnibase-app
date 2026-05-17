package fr.omnilog.omnibase_api.agence.utils;

import fr.omnilog.omnibase_api.agence.dto.AgencyCreateDto;
import fr.omnilog.omnibase_api.exceptions.custom_exception.BadRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.validation.Validator;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class AgencyRequiredFields {
    private final Validator validator;
    public void validateRequiredAgencyFields(AgencyCreateDto agencyCreateDto) {
            // Validation
            BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(agencyCreateDto, "agencyCreate");
            validator.validate(agencyCreateDto, bindingResult);
            if (bindingResult.hasErrors()) {
                List<ObjectError> errors = bindingResult.getAllErrors();
                List<String> errorMessages = new ArrayList<>();
                for (ObjectError error : errors) {
                    errorMessages.add(error.getDefaultMessage());
                }
                // Vous pouvez manipuler errorMessages ici, par exemple, les renvoyer dans une réponse JSON.
                throw new BadRequestException("Erreur de validation : " + String.join(", ", errorMessages));
            }

    }
}
