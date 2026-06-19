package com.powerzone.config;

import com.powerzone.model.Exercise;
import com.powerzone.model.Role;
import com.powerzone.model.User;
import com.powerzone.repository.ExerciseRepository;
import com.powerzone.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ExerciseRepository exerciseRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, ExerciseRepository exerciseRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.exerciseRepository = exerciseRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            // Creación de Usuarios de Prueba Encriptados
            userRepository.save(new User("admin", passwordEncoder.encode("admin123"), "admin@powerzone.com", Role.ROLE_ADMIN));
            userRepository.save(new User("entrenador", passwordEncoder.encode("coach123"), "coach@powerzone.com", Role.ROLE_ENTRENADOR));
            userRepository.save(new User("usuario", passwordEncoder.encode("user123"), "user@powerzone.com", Role.ROLE_USUARIO));
            System.out.println("--> Usuarios base creados de forma segura en la Base de Datos.");
        }

        if (exerciseRepository.count() == 0) {
            // Catálogo inicial de Ejercicios
            Exercise e1 = new Exercise(); e1.setName("Sentadillas"); e1.setMuscleGroup("Piernas"); e1.setDescription("Sentadillas libres con barra barra olímpica");
            Exercise e2 = new Exercise(); e2.setName("Press de Banca"); e2.setMuscleGroup("Pecho"); e2.setDescription("Press plano horizontal");
            Exercise e3 = new Exercise(); e3.setName("Dominadas"); e3.setMuscleGroup("Espalda"); e3.setDescription("Pull-ups estrictas");
            
            exerciseRepository.save(e1);
            exerciseRepository.save(e2);
            exerciseRepository.save(e3);
            System.out.println("--> Ejercicios base inicializados.");
        }
    }
}