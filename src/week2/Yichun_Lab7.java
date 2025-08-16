//Name:Yi-Chun,Lien
//Course Number:ITC-5102
//Student Number:n01745009

package week2;

public class Yichun_Lab7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person person1 = new Person("Allison",25);
		System.out.println("Person 1:" + person1.toString());
		
		System.out.println("");
		
		Person person2 = new Person(person1);
		System.out.println("Person 2:" + person2.toString());
		
		System.out.println("");
		
		System.out.println("Are person1 equal person2?" + person1.equals(person2));
		
		System.out.println("");
		
		person1 = new Person("Allison",26);
		
		System.out.println("Updated age of Person 1 :" + person1.getAge());
		
		System.out.println("");
		
		System.out.println("Are person1 equal person2 after update?" + person1.equals(person2));


		
	}

}
