package demo;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }
    //Создание пользователя
    public User create(User user) {
    		Optional<User> optionalUser  = userRepository.findByEmail(user.getEmail());
    		if(optionalUser.isPresent()) {
    			throw new IllegalStateException("юзер с таким имейлом уже существует");
    		}
    		return userRepository.save(user);
    }
    //Удаление пользователя
    public void delete(Integer id) {
    		Optional<User> optionalUser = userRepository.findById(id);
    		if(optionalUser.isPresent()) {
    		userRepository.deleteById(id);
    		}else {
    			throw new IllegalStateException("Пользователя с id: "+id+" не существует");
    		}
    }
    //Обновление данных пользователя
	public void update(Integer id, String name, String email, Integer age) {
		Optional<User> optionalUser = userRepository.findById(id);
		if(optionalUser.isEmpty()) {
			throw new IllegalStateException("Пользователя с id: "+id+" не существует");
		}
		User user = optionalUser.get();
		if(email!=null && !email.equals(user.getEmail())) {
			Optional<User> foundByEmail = userRepository.findByEmail(email);
			if(foundByEmail.isPresent()) {
				throw new IllegalStateException("Пользователь с таким email уже существует!");
			}
			user.setEmail(email);
		}
		if(name!=null && !name.equals(user.getName())) {
			user.setName(name);
		}
		if(user.getAge()==null) {
			user.setAge(age);
		}else if(user.getAge()!=null && age != user.getAge()) {
			throw new IllegalStateException("Возраст нельзя изменить после первоначальной установки");
		}
		userRepository.save(user);
	}

    
    
    
    
    
}