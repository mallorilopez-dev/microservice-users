package co.com.pragma.domain.validation;

import co.com.pragma.domain.exception.DomainException;
import co.com.pragma.domain.model.UserModel;

import java.util.regex.Pattern;

public class EmployeeValidator {

    // "^[0-9]+$" (solo números)
    private static final Pattern DOCUMENT_PATTERN = Pattern.compile("^[0-9]+$");

    // "^\\+?[0-9]+$" (números y un '+' opcional al inicio)
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\+?[0-9]+$");

    // Un regex para email básico
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,6}$", Pattern.CASE_INSENSITIVE
    );

    public void validate(UserModel userModel) {
        if (userModel == null) {
            throw new DomainException("Se requieren datos de usuario");
        }

        if (userModel.getName() == null || userModel.getName().trim().isEmpty()) {
            throw new DomainException("El nombre es obligatorio");
        }
        if (userModel.getLastName() == null || userModel.getLastName().trim().isEmpty()) {
            throw new DomainException("El apellido es obligatorio");
        }
        if (userModel.getPassword() == null || userModel.getPassword().trim().isEmpty()) {
            throw new DomainException("La contraseña es obligatoria");
        }
        if (userModel.getRole() == null || userModel.getRole().trim().isEmpty()) {
            throw new DomainException("El rol es obligatorio");
        }

        if (userModel.getDocument() == null || userModel.getDocument().trim().isEmpty()) {
            throw new DomainException("El documento es obligatorio");
        }
        if (!DOCUMENT_PATTERN.matcher(userModel.getDocument()).matches()) {
            throw new DomainException("El documento debe contener solo números");
        }

        if (userModel.getPhone() == null || userModel.getPhone().trim().isEmpty()) {
            throw new DomainException("El celular es obligatorio");
        }
        if (userModel.getPhone().length() > 13) {
            throw new DomainException("El celular no puede tener más de 13 caracteres");
        }
        if (!PHONE_PATTERN.matcher(userModel.getPhone()).matches()) {
            throw new DomainException("Formato de celular inválido. Solo números y un '+' opcional al inicio");
        }

        if (userModel.getEmail() == null || userModel.getEmail().trim().isEmpty()) {
            throw new DomainException("El correo electrónico es obligatorio");
        }
        if (!EMAIL_PATTERN.matcher(userModel.getEmail()).matches()) {
            throw new DomainException("El formato del correo electrónico es inválido");
        }

        if (userModel.getRestaurantId() == null) {
            throw new DomainException("El Id del restaurante es obligatorio");
        }
    }
}

