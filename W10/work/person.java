package W10.work;



public class person
{
    private int id;
    private String name;
    public person (int id,String name)
    {
        this.id=id;
        this.name=name;
    }
    public int getid()
    {
        return id;
    }
    public void setid(int id)
    {
       this.id=id; 
    }
    public String getname()
    {
        return name;
    }
    public void setname(String name)
    {
        this.name=name;
    }
    public double calculateSalary(){
        return 1000.0;
    }
    @Override
    public String toString(){
        return"id:"+id+",Name:"+name;
    }
}