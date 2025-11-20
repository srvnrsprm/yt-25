class AnimalsDemo {
  public static void main( String args[] ) {
    String[] names = { "elephant", "monkey", "cat", "dog" };
    Animals<String> animals = new Animals<>( names );
    for( String s: animals ) 
      System.out.println( s );
  }
}
