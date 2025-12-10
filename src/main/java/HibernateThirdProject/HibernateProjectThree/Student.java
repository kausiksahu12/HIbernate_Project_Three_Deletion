package HibernateThirdProject.HibernateProjectThree;
import java.util.Objects;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table()
public class Student {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
		@Column
		private String name;
		@Column
		private int marks;
		@Column
		private String email;
		
	Student(){
			
		}
		
		Student(int id,String name,int marks,String email){
			this.id=id;
			this.name=name;
			this.marks=marks;
			this.email=email;
		}
		
		Student(String name,int marks,String email){
			this.name=name;
			this.marks=marks;
			this.email=email;
		}
		     public int getId() {
			  return id;
		    }
		     public String getName() {
			     return name;
		     }
		     public int getMarks() {
			    return marks;
		     }
		
		     public String getEmail() {
			    return email;
		     }
		     
		     public void  setId(int id) {
		    	 this.id=id;
		     }
		     public void  setName(String name) {
		    	 this.name=name;
		     }
		     public void  setPlace(int marks) {
		    	 this.marks=marks;
		     }
		     public void setSalary(String email) {
		    	 this.email=email;
		     }
			@Override
			public int hashCode() {
				return Objects.hash(id, name, marks, email);
			}
			@Override
			public boolean equals(Object obj) {
				if (this == obj)
					return true;
				if (obj == null)
					return false;
				if (getClass() != obj.getClass())
					return false;
				Student other = (Student) obj;
				return id == other.id && Objects.equals(name, other.name) && Objects.equals(marks, other.marks)
						&& email == other.email;
			}
		    
	}
