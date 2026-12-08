import javax.sql.RowSet;
import javax.sql.rowset.FilteredRowSet;
import javax.sql.rowset.Predicate;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;
import java.sql.SQLException;

 class Fltr implements Predicate
{
   float low;
   float high;

   Fltr(float low,float high)
   {
       this.low=low;
       this.high=high;
   }
   //THIS METHOD WILL BE CALLED AT THE TIME OF ROW INSERTION
   public boolean evaluate(Object value ,String columnname) throws SQLException
   {
      return false;
   }

    @Override
    //THIS METHOD WILL BE CALLED AT THE TIME OF ROW INSERTION
    public boolean evaluate(Object value, int columnindex) throws SQLException
    {
        return false;
    }
    public boolean evaluate(RowSet rs)
    {
        boolean eval=false;
        try
        {
            FilteredRowSet frs=(FilteredRowSet) rs;
            float esal=frs.getFloat(3);
            if ((esal>=low)&&(esal<=high))
            {
                eval=true;
            }
            else
            {
                eval=false;
            }
        }catch (Exception e)
        {
            e.printStackTrace();
        }
        return eval;
    }
}
public class FilteredRowSetDemo
{
    public static void main(String[] args) throws Exception
    {
        RowSetFactory rsf=RowSetProvider.newFactory();
        FilteredRowSet frs=rsf.createFilteredRowSet();
        frs.setUrl("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS");
        frs.setUsername("root");
        frs.setPassword("HARENDRA@5");
        frs.setCommand("SELECT * FROM EMPLOYEE");
        frs.execute();
        System.out.println("DATA BEFORE FILTERING");
        while (frs.next())
        {
            System.out.println(frs.getInt(1)+"\t"+frs.getString(2)+"\t"+frs.getFloat(3)+"\t"+frs.getString(4));
        }
        Fltr ftr=new Fltr(50000,150000);
        frs.setFilter(ftr);
        frs.beforeFirst();
        System.out.println("\t");
        System.out.println("DATA AFTER FILTER");
        while (frs.next())
        {
            System.out.println(frs.getInt(1)+"\t"+frs.getString(2)+"\t"+frs.getFloat(3)+"\t"+frs.getString(4));
        }
        frs.close();
    }
}
