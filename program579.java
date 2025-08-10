//7:45 explaination class start 6

import java.util.*;

class Employee
{
    public int Eno;
    public String Ename;
    public int Eage;
    public String Eaddress;
    public int Esalary;

    public Employee(int A , String B ,int C , String D , int E)
    {
        Eno = A;
        Ename = B;
        Eage = C;
        Eaddress = D;
        Esalary = E;
    }

    public void DisplayInformation()
    {
        System.out.println("Employee no : "+Eno+ " Name : "+Ename+" Address : "+Eaddress+" Age : "+Eage+" Salary : "+Esalary );
    }

}

class MarvellousDBMS
{
    public LinkedList <Employee> lobj;

    public MarvellousDBMS()  //Equivalent to INSERT
    {
        System.out.println("Marvellous DBMS started succesfully..");
        lobj = new LinkedList<Employee>();        //lobj is the data storage
        //lobj →  [  ]  (Empty LinkedList object in Heap)
    }
}

class program579
{
    public static void main(String args[])
    {
        MarvellousDBMS mobj = new MarvellousDBMS(); 
        //Now, you’re encapsulating that logic inside a class.
    }
}