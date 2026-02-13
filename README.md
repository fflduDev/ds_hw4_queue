# Queue Data Structure — Array-Based Implementation

## Overview

This assignment involves implementing a generic `Queue<T>` interface using an array-based queue class `QueueArray<T>`. The implementation uses a **floating front design**, meaning the front index advances as elements are dequeued rather than shifting all elements forward.

---

## Interface

```java
public interface Queue<T> {
    public boolean empty();
    public boolean full();
    public boolean enqueue(T data);
    public T dequeue();
    public void display();
}
```

---

## Requirements

- Implement the `Queue<T>` interface with the class `QueueArray<T>`
- Support a **floating front design**
- The implementation must be **generic**, supporting any object type (e.g., `Integer`, `String`) without modification
- Complete all `TODO` comments provided in the implementation file

---

## Testing

The provided client test program validates the following methods:

- `enqueue` — adds an element to the back of the queue
- `dequeue` — removes and returns the element at the front
- `display` — prints the current contents of the queue
- `full` — returns whether the queue has reached capacity

Tests are run against both `Integer` and `String` queue instances.

---

## Expected Output

```
-- testing with QueueArray with INT-- 
[ 3 4 8 0 2 9 ]  
[ 4 8 0 2 9 ]  
[ 8 0 2 9 ]  
[ 0 2 9 ]  
[ 2 9 ]  
[ 9 ][ ]


[ 2 4 6 8 10 12 14 16 18 20 22 ]  
[ 4 6 8 10 12 14 16 18 20 22 ]  
[ 6 8 10 12 14 16 18 20 22 ]  
[ 8 10 12 14 16 18 20 22 ]  
[ 10 12 14 16 18 20 22 ]  
[ 12 14 16 18 20 22 ]  
[ 14 16 18 20 22 ]  
[ 16 18 20 22 ]  
[ 18 20 22 ]  
[ 20 22 ]  
[ 22 ][ ]

[ 21 ][ 21 23 ]  
[ 21 23 25 ]  
[ 21 23 25 27 ]  
[ 21 23 25 27 29 ]  
[ 21 23 25 27 29 31 ]  
[ 21 23 25 27 29 31 33 ]  
[ 21 23 25 27 29 31 33 35 ]  
[ 21 23 25 27 29 31 33 35 37 ]  
[ 21 23 25 27 29 31 33 35 37 39 ]  
[ 21 23 25 27 29 31 33 35 37 39 41 ]  
[ 21 23 25 27 29 31 33 35 37 39 41 43 ]  
[ 21 23 25 27 29 31 33 35 37 39 41 43 45 ]  
[ 21 23 25 27 29 31 33 35 37 39 41 43 45 47 ]  
[ 21 23 25 27 29 31 33 35 37 39 41 43 45 47 49 ]  
[ 21 23 25 27 29 31 33 35 37 39 41 43 45 47 49 51 ]  
[ 21 23 25 27 29 31 33 35 37 39 41 43 45 47 49 51 53 ]  
[ 21 23 25 27 29 31 33 35 37 39 41 43 45 47 49 51 53 55 ]  
[ 21 23 25 27 29 31 33 35 37 39 41 43 45 47 49 51 53 55 57 ]  
[ 21 23 25 27 29 31 33 35 37 39 41 43 45 47 49 51 53 55 57 59 ]  
--------- 
--------- 
-- testing with QueueArray with STRING-- 
[ ]
[ hello ][ hello bye ]  
[ hello bye green ]  
[ hello bye green house ]  
[ hello bye green house desk ]  
[ hello bye green house desk freedom ]  
[ hello bye green house desk freedom element ]  
[ hello bye green house desk freedom element automobile ]  

[ bye green house desk freedom element automobile ]  
[ green house desk freedom element automobile ]  
[ house desk freedom element automobile ]  
[ desk freedom element automobile ]  
[ freedom element automobile ]  
[ element automobile ]  
[ automobile ][ ]
--------- 
---------
```

---

## Notes

- The floating front design means the `front` pointer moves forward on each dequeue; the underlying array is **not** shifted
- Because the implementation is generic, the same `QueueArray<T>` class handles both `Integer` and `String` queues with no changes
