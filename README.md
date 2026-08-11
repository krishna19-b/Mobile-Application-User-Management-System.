# Generics
What are Generics?

Generics allow us to write one class or method that works with different data types while maintaining type safety.

Without Generics:

ArrayList list = new ArrayList();

list.add(10);
list.add("Hello");
list.add(true);

Integer n = (Integer) list.get(1); // Runtime Error

Output

ClassCastException

Because Java doesn't know what type is inside.

With Generics

ArrayList<Integer> list = new ArrayList<>();

list.add(10);
list.add(20);

Integer n = list.get(0);

Compiler checks everything.

If we do

list.add("Hello");

Compile Time Error

This is why generics exist.

Why are Generics Required?

Before Java 5

Object

was used everywhere.

Example

class Box{

    Object value;

    public void setValue(Object value){
        this.value=value;
    }

    public Object getValue(){
        return value;
    }

}

Using

Box b=new Box();

b.setValue(100);

String s=(String)b.getValue();

Runtime Error.

Generics solve this.

Advantages
Type Safety
Compile Time Checking
No Type Casting
Code Reusability
Better Readability
Generic Class

Syntax

class ClassName<T>{

}

Example

class Box<T>{

    T value;

    public void setValue(T value){
        this.value=value;
    }

    public T getValue(){
        return value;
    }

}

Using Integer

Box<Integer> box=new Box<>();

box.setValue(100);

System.out.println(box.getValue());

Output

100

Using String

Box<String> box=new Box<>();

box.setValue("Java");

System.out.println(box.getValue());

Output

Java

Same class.

Different datatype.

Multiple Generic Types
class Pair<K,V>{

    K key;
    V value;

    Pair(K key,V value){
        this.key=key;
        this.value=value;
    }

    void display(){
        System.out.println(key+" "+value);
    }

}

Using

Pair<Integer,String> p=new Pair<>(101,"Krishna");

p.display();

Output

101 Krishna
Generic Method

Syntax

public <T> void method(T value)

Example

class Demo{

    public <T> void print(T value){

        System.out.println(value);

    }

}

Using

Demo d=new Demo();

d.print(100);

d.print("Java");

d.print(true);

Output

100
Java
true
Generic Return Type
public <T> T display(T value){

    return value;

}

Using

String s=display("Hello");

Integer n=display(10);
Bounded Generics

Sometimes we don't want every datatype.

Suppose only Numbers.

Syntax

<T extends Number>

Example

class Calculator{

    public <T extends Number> void square(T value){

        double result=value.doubleValue()*value.doubleValue();

        System.out.println(result);

    }

}

Using

square(10);

square(5.5);

Works.

But

square("Java");

Compile Error.

Multiple Bounds
<T extends Number & Comparable<T>>

Meaning

Must extend Number

AND

Must implement Comparable
Wildcards
1. <?>

Unknown Type

Means

"I don't know what datatype."

Example

public void print(List<?> list){

    for(Object obj:list){

        System.out.println(obj);

    }

}

Using

print(List.of(1,2,3));

print(List.of("A","B"));

print(List.of(true,false));

All work.

Can Read.

Cannot Add.

list.add(10);

Compile Error.

2. <? extends>

Upper Bound

Syntax

<? extends Number>

Means

Number

or

Subclass of Number

Example

public void sum(List<? extends Number> list){

    double sum=0;

    for(Number n:list){

        sum+=n.doubleValue();

    }

    System.out.println(sum);

}

Using

List<Integer>

List<Double>

List<Float>

All accepted.

Cannot add elements.

Why?

Suppose

List<Integer>

Method receives

List<? extends Number>

If Java allows

list.add(5.5);

Now

Integer List

contains

Double

Impossible.

Therefore adding is prohibited.

3. <? super>

Lower Bound

Means

Superclass

Example

public void addNumbers(List<? super Integer> list){

    list.add(10);

    list.add(20);

}

Accepts

List<Integer>

List<Number>

List<Object>
PECS Rule

Very important Interview Question.

Producer

Extends

Consumer

Super

PECS

Producer → extends

Consumer → super

If data is only produced (read)

extends

If data is consumed (written)

super
Generic Interface
interface Printer<T>{

    void print(T value);

}

Implementation

class IntegerPrinter implements Printer<Integer>{

    public void print(Integer value){

        System.out.println(value);

    }

}

-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------

# Part 2 Advanced Collections


# 1 ArrayList

Implementation

Dynamic Array

Storage

[Index]

0

1

2

3

Features

Ordered
Duplicate Allowed
Fast Random Access
Slow Middle Insert/Delete

Example

ArrayList<String> list=new ArrayList<>();

list.add("Java");

list.add("Python");

System.out.println(list.get(1));
------------------------------------------------------------------------------------------------------------------------------------------------------------------------
# 2 LinkedList

Uses

Nodes

[data|next]

Features

Ordered
Duplicate Allowed
Fast Insert/Delete
Slow Random Access

Example

LinkedList<String> list=new LinkedList<>();

list.addFirst("A");

list.addLast("B");
-------------------------------------------------------------------------------------------------------------------------------------------------------------------
3 HashSet

Uses

Hash Table

Features

No Duplicates
No Order
Very Fast

Example

HashSet<Integer> set=new HashSet<>();

set.add(10);

set.add(20);

set.add(10);

System.out.println(set);

Output

10 20
--------------------------------------------------------------------------------------------------------------------------------------------------------------------------
4 LinkedHashSet

Same Hash Table

Linked List

Maintains insertion order.
----------------------------------------------------------------------------------------------------------------------------------------------------------------------------
5 TreeSet

Uses

Red Black Tree

Automatically sorted.

Example

TreeSet<Integer> set=new TreeSet<>();

set.add(50);

set.add(10);

set.add(30);

System.out.println(set);

Output

10 30 50
------------------------------------------------------------------------------------------------------------------------------------------------------------------------
6 HashMap

Stores

Key → Value

Example

HashMap<Integer,String> map=new HashMap<>();

map.put(101,"Java");

Duplicate Keys

Not Allowed.

Duplicate Values

Allowed.
---------------------------------------------------------------------------------------------------------------------------------------------------------------------
7 LinkedHashMap

Same HashMap

Maintains insertion order.
-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------
8 TreeMap

Keys always sorted.

Uses

Red Black Tree
------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
9 Queue

FIFO

10

20

30

Remove

10

Example

Queue<Integer> q=new LinkedList<>();

q.offer(10);

q.offer(20);

System.out.println(q.poll());

Output

10
-------------------------------------------------------------------------------------------------------------------------------------------------------------------------
10 PriorityQueue

Elements stored by Priority.

Smallest element comes first (default).

PriorityQueue<Integer> pq=new PriorityQueue<>();

pq.offer(50);

pq.offer(10);

pq.offer(30);

System.out.println(pq.poll());

Output

10
-------------------------------------------------------------------------------------------------------------------------------------------------------------------------
11 Deque

Double Ended Queue.

Can insert/remove from both ends.

Deque<Integer> dq=new LinkedList<>();

dq.addFirst(10);

dq.addLast(20);

dq.removeFirst();

dq.removeLast();


