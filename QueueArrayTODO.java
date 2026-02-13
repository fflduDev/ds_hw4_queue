public class QueueArrayTODO<T> implements Queue<T>
{
	private T [] data;
	private int front;
	private int rear;
	private int size = 100; 
	
	public QueueArrayTODO (int size)
	{
		data = (T[]) new Object[size];
		front = -1;
		rear  = -1;
		this.size = size;
	}
	
	public QueueArrayTODO ()
	{
		data = (T[]) new Object[size];
		front = -1;
		rear  = -1;
	}
	
	public boolean empty() 
	{ 
		// TODO remove the line below and replace with correct line of code
		return true;
	}
	
	public boolean full() 
	{ 
		// TODO remove the line below and replace with correct line of code
		return true;
	}
	
	public boolean enqueue(T el)
	{
		// TODO
		// return false if the queue is full
		
		// TODO
		// check if queue if empty
		// if so, add new element into position 0
		// both front and rear need to be updated
		// return true
		
		
		// TODO
		// since you did not return and you are here the queue was not full or empty
		// bump the rear
		// add new element into the rear index
		// return true
		
		// delete the following line
		return true;
	}
	
	public T dequeue()
	{
		// TODO 
		// check if queue is empty
		// return null if it is
		
		// TODO
		// put the element at the front of the queue
		// into a local variable type T

		// TODO
		// check if there is ONLY 1 element in the queue
		
		// if ONLY one element, set front and rear to initial empty values
	
		// if queue has 2+ elements, just bump the front
		
		// return the local variable into which you removed the front element
			
		// TODO
		// delete the following line
		return null;
		
	}
	
	public void display()
	{
		// TODO
		// if queue is empty, print only [ ] 
		
		// TODO
		// else if queue has 1 element in it only
		// print [ <data front element> ]		
		
		// TODO
		// else print [
		
		// TODO
		// initialize int index to front
		// while (true)
		// print data[index]
		// if index == rear, break
		// otherwise bump the index continue the loop
		
		// print ]
			
	}

	private int bump(int index)
	{
		return (index + 1) % size;
	}
	
}
