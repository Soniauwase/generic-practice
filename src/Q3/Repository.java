package Q3;

import java.util.ArrayList;
import java.util.List;

public class Repository<T> {

    List< T>items=new ArrayList<>();

     public  void addNewObject( T item){
         items.add(item);
     }
      public void displayAll(){
          for( T item: items)
          System.out.println(item);
      }
      public  void count(){
          System.out.println( "total:"+ items.size());
      }






}
