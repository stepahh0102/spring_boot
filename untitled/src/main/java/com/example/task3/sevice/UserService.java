package com.example.task3.sevice;
import com.example.task3.model.User;
import com.example.task3.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @PostConstruct
    public void demo() {
        System.out.println("НУ НАЧНЁМ ХЕХЕХЕХЕХЕХ");
        System.out.println("\nСОЗДАНИЕ ПОЛЬЗОВАТЕЛЕЙ:");
        User user1 = new User("Стёпа", "stepahh0102@vk.ru", "01-01-2026");
        User user2 = new User("Тихон Перфоратор", "perforatorswagg@mail.ru", "02-02-2026");
        User user3 = new User("Педро", "g-pedddro@mail.ru", "03-03-2026");

        userRepository.save(user1);
        userRepository.save(user2);
        userRepository.save(user3);

        System.out.println("Создано 3 пользователя");
        System.out.println("\nВСЕ ПОЛЬЗОВАТЕЛИ В БД:");
        List<User> allUsers = userRepository.findAll();
        for (User user : allUsers) {
            System.out.println("   " + user.getId() + " | " + user.getName() + " | " + user.getEmail() + " | " + user.getDate());
        }

        System.out.println("\nПОЛУЧЕНИЕ ПО ID (id=2)");
        Optional<User> foundUser = userRepository.findById(2L);
        if (foundUser.isPresent()) {
            User user = foundUser.get();
            System.out.println("Найден: " + user.getName() + " | " + user.getEmail());
        } else {
            System.out.println("Пользователь не найден");
        }

        System.out.println("\nРЕДАКТИРОВАНИЕ");
        Optional<User> userToUpdate = userRepository.findById(1L);
        if (userToUpdate.isPresent()) {
            User user = userToUpdate.get();
            System.out.println("   До: " + user.getEmail());
            user.setEmail("stepahh0102@vk.ru");
            userRepository.save(user);
            System.out.println("   После: " + user.getEmail());
        }

        System.out.println("\nУДАЛЕНИЕ (удаляем пользователя с id=3):");
        Optional<User> userToDelete = userRepository.findById(3L);
        if (userToDelete.isPresent()) {
            User user = userToDelete.get();
            System.out.println("Удаляем: " + user.getName());
            userRepository.deleteById(3L);
        }

        System.out.println("\nОСТАВШИЕСЯ ПОЛЬЗОВАТЕЛИ:");
        List<User> remainingUsers = userRepository.findAll();
        for (User user : remainingUsers) {
            System.out.println("   " + user.getId() + " | " + user.getName() + " | " + user.getEmail());
        }

        System.out.println("\nВСЁУУУУУ");
    }
}
