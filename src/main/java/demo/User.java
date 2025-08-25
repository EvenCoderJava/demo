package demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



@Entity
@Table(name="users")
public class User {
	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY )
	private Integer id;
	private String name;
	private Integer age;
	private String email;
	private String password;
	public String getName() {
		return name;
	}
	@Override
	public String toString() {
		return "User [id=" + id + ", name=" + name + ", age=" + age + ", email=" + email + ", password=" + password
				+ "]";
	}
	public Integer getAge() {
		return age;
	}
	public String getEmail() {
		return email;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setAge(Integer age) {
		this.age = age;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public User(Integer id, String name, Integer age,String password,String email) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.email = email;
		this.password = password;
		
	}
	 public User() {
	    }
	 public String getPassword() {
		return password;
	 }
	 public void setPassword(String password) {
		this.password = password;
	 }
	 public Integer getId() {
		return id;
	 }
	 public void setId(Integer id) {
		this.id = id;
	 }
	
	
	
}