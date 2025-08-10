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

//introduced resource cleanup into my DBMS simulation
class MarvellousDBMS
{
    public LinkedList <Employee> lobj;

    public MarvellousDBMS()
    {
        System.out.println("Marvellous DBMS started succesfully..");
        lobj = new LinkedList<Employee>();
    }

    protected void finalize()
    {
        System.out.println("Deallocating all resources of Marvellous DBMS...");
        lobj.clear();
        lobj = null;
    }
}

class program580
{
    public static void main(String args[])
    {
        MarvellousDBMS mobj = new MarvellousDBMS();



        mobj = null;        // Removes the reference to the DBMS object.
        System.gc();

    }
}