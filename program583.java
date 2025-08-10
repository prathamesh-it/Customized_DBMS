import java.util.*;

class Employee
{
    public int Eno;
    public String Ename;
    public int Eage;
    public String Eaddress;
    public int Esalary;

    public static int Counter;

    static   //static block initialiser not method
    {
        Counter = 1;    //instead of passing Employee number manually, your system auto-generates unique IDs for each employee.
    }

    public Employee(String B ,int C , String D , int E)
    {
        Eno = Counter++;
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
    public LinkedList <Employee>lobj;

    public MarvellousDBMS()
    {
        System.out.println("Marvellous DBMS started auccesfully..");
        lobj = new LinkedList<Employee>();
    }

    protected void finalize()
    {
        System.out.println("Deallocating all resources of Marvellous DBMS...");
        lobj.clear();
        lobj = null;
    }

    //Insert into employee values("Piyush" , 34 , "Pune" , 11000);
    public void InsertIntoTable(String name , int age , String address , int salary)
    {
        Employee eobj = new Employee(name , age , address , salary);
        lobj.addLast(eobj);
        System.out.println("Record inserted succefully into the table");
    }
}

class program583
{
    public static void main(String args[])
    {
        MarvellousDBMS mobj = new MarvellousDBMS();

        mobj.InsertIntoTable("Sagar",27,"Pune",11000);
        mobj.InsertIntoTable("Amit",28,"Mumbai",21000);

        mobj = null;
        System.gc();

    }
}