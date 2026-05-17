package fr.omnilog.omnibase_api.kpi.utils;

import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import org.springframework.util.ObjectUtils;

public class KpiResponseValidation {

    public static void checkExistingObjet(Object  response){
        if(ObjectUtils.isEmpty(response)){
            throw new NotFoundException(" Aucune données trouvées ");
        }
    }
}
