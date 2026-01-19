

public class Tile
{
    
    private char letter; 
    private int value; 
    
    public static void main ( String []args){
        
        Tile z= new Tile( 'z', 10 );
        Tile.printTile(z); 
        Tile m = new Tile ( 'm', 10 ); 
        
        //final means locking the variable so it cannot be changed while static does not mean unchanging
        
        
    }
    
    public Tile ( char ch, int v){
        
        this.letter= ch; 
        this.value = v; 
        
    }
    
    public static void printTile(Tile t){
        
        //Static allows you to call it from the class instead of calling from the other base
        System.out.println(t); 
        
    }
    
    public String toString(){
        
        return "Tile" + letter + "worth" + value + "pts"; 
        
    }
    
    public boolean equals( Tile t){
        
        return this.letter == t.letter; 
        
    }
    
    public char getLetter(){
        
        return this.letter; 
        
    }
    
    public void setLetter(char ch){
        
        this.letter= ch; 
        
    }

    
    //getter returns the private and setter returns the one 
}