

public class Date
{
    
    private int year=2067; 
    private int month=06; //implicit default constructor
    private int day=7; 
    
    public static void main ( String []args){
        
        Date bday = new Date(); 
        System.out.println(bday); 
        
    }
    
    public Date (){
        
        year = 2067; 
        month = 06; 
        day = 7; 
        
        
    }
    
    public Date(int y, int m , int d){
        
        this.year = y; 
        this.month = m; 
        this.day = d; 
        
        
    }
    
    
}