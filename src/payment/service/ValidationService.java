package payment.service;

import java.util.ArrayList;
import java.util.List;

public class ValidationService {
    public List<String> validateAll(List<? extends PaymentValidator> validators) {
        List<String> errors = new ArrayList<>();
        for (int i = 0; i < validators.size(); i++) {
            if (!validators.get(i).validate()) {
                errors.add("Платіж #" + (i + 1) + " не пройшов валідацію");
            }
        }
        return errors;
    }
}
