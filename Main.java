// This Activity is mainly to understand the Concept of Inheritance
// Parent Class
class Parent
{
    int Age,Id;
    String Name;
    void naming(String Name)
    {
        System.out.println("Name:"+Name);
    }
}

// Child Class
class Child extends Parent
{
    void ageN(int Age)
    {
        System.out.println("Age of Student is:"+Age);
    }
}
class Main
{
    public static void main(String [] er)
    {
        Child s= new Child(); // Creating Object of Child Class
        s.naming("John");
        s.ageN(20);
    }
}
