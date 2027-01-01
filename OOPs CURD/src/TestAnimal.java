
class Animal{
    private String name;
    private short age;

    void eat(){
        System.out.println("Animal is eating.");
    }

    // getter setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public short getAge() {
        return age;
    }

    public void setAge(short age) {
        this.age = age;
    }
}

// Dog class / child class of animal
class Dog extends Animal{
    String breed;
}




public class TestAnimal{
    public static void main(String[] args){

        Dog dog = new Dog();
        dog.setName("Zakky");
        dog.setAge((short) 8);  // why (short) bcs java treats an integer

        System.out.println(dog.getName());
        System.out.println(dog.getAge());
        dog.eat();
    }
}