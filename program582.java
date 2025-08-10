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
    //Field Declaration
    public LinkedList <Employee>lobj; //lobj exists as a reference, but it’s null — no actual LinkedList object yet.

    public MarvellousDBMS()
    {
        System.out.println("Marvellous DBMS started succesfully..");
        lobj = new LinkedList<Employee>();
    }

    protected void finalize()
    {
        System.out.println("Deallocating all resources of Marvellous DBMS...");
        lobj.clear();    //This empties the LinkedList
        lobj = null;    //removes your reference to the LinkedList object.
    }

    //Insert into employee values(1 , "Piyush" , 34 , "Pune" , 11000);
    public void InsertIntoTable(int no , String name , int age , String address , int salary)
    {
        Employee eobj = new Employee(no , name , age , address , salary);
        lobj.addLast(eobj);
        System.out.println("Record inserted succefully into the table");
    }
}

class program582
{
    public static void main(String args[])
    {
        MarvellousDBMS mobj = new MarvellousDBMS();

        mobj.InsertIntoTable(1,"Sagar",27,"Pune",11000);
        mobj.InsertIntoTable(1,"Amit",28,"Mumbai",21000);

        mobj = null;
        System.gc();

    }
}