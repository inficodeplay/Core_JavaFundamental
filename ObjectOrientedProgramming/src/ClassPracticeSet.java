// 1. Create a class Employee with 'salary', 'getSalary(return int)', 'name', 'getName(return string)', setName(change name)
class Employee{
    int salary;
    String name;

    public int getSalary(){
        return salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String str){
        name = str;
    }

}


// Mobile Methods
class Cellphone{
    public void ring(){
        System.out.println("ringing...");
    }

    public void vibrate(){
        System.out.println("Vibrating...");
    }

    public void calling(){
        System.out.println("Calling...");
    }
}

public class ClassPracticeSet {

    public static void main(String[] args){
        // Employee details
        Employee myEmp = new Employee();
        myEmp.setName("Suraj");
        myEmp.salary = 3000;

        System.out.println(myEmp.getName());
        System.out.println(myEmp.getSalary());

        // Mobile Methods
        System.out.println("CellPhone class' obj: ");
        Cellphone samsung = new Cellphone();
        samsung.vibrate();
        samsung.calling();
        samsung.ring();

    }
}
