import java.util.Iterator;
import java.util.NoSuchElementException;

class Animals<T> implements Iterator<T>, Iterable<T> {
	T[] data;
  	int current = 0;
   
  	public Animals( T[] d ) {
   		this.data = d;
    	this.current = 0;
  	}

	public boolean hasNext() {
		return current < data.length;
	}

	public T next() {
  		if( hasNext() ) return data[current++];
  		throw new RuntimeException( "There are no more elements to iterate" );
	}

	public Iterator<T> iterator() {
		current = 0;
  		return this;
	}
}
