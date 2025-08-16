//Name:Yi-Chun,Lien
//Course Number:ITC-5102
//Student Number:n01745009
package week2;

public class Person {
		private String name;
		private int age;

		public Person(String name, int age) {
			this.name=name;
			this.age=age;
		}
		public Person(Person object2) {
			this.name=object2.name;
			this.age=object2.age;
		}
	public boolean equals(Object obj) {
		if(this ==obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		Person newPerson =(Person) obj;
		return this.age== newPerson.age && this.name.equals(newPerson.name);
	}
	public String toString() {
		return "\nName: " + name + " \nAge:" +age;
	}
	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
	}
}
