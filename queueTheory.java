//Also known as FIFO (First In First Out) data structure
//consist of Front and Rear,elements are added at the rear and removed from the front.
//operations: enqueue(Add), dequeue(Remove), Front((Peek).
//implementation using array,linked list,circular queue.
//since size of array is fixed,we generally do not use array to implement queue.
//if if force to use array, we first check if the queue is full,if not we add element at rear and increment rear by 1.
//initially both front and rear are -1,when we add first element we set both front and rear to 0,for subsequent elements we only increment rear by 1.
//to remove element from queue we check if queue is empty,if not we remove element at front and increment front by 1,if after removing element front becomes greater than rear we set both front and rear to -1.