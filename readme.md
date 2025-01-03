# Career Connections: Implementing a Singly Linked List for Task Management

## Overview
Imagine you’re working as a software developer for a productivity company that helps teams manage their daily tasks. 
The company has tasked you with creating a lightweight, custom task management system for a small, resource-constrained
embedded device used in remote environments.

However, due to the memory limitations of the device, you cannot use the existing Java ArrayList or other built-in data
structures because they rely heavily on arrays that may cause issues with memory reallocation. Instead, you’ve decided
that a Singly Linked List would be ideal for managing tasks since it efficiently handles dynamic memory and allows easy
addition/removal of tasks without shifting elements in memory.

## Your Task
You’ve been provided with this starter repository to begin your project. This repo includes an interface that outlines
the essential features your singly linked list class must implement. Additionally, it contains test files that will 
help you verify the functionality and correctness of your code before it can be integrated into the task management 
system.

As you know, a linked list is a fundamental data structure an initial capacity defined that can grow/shrink as needed. 
In this assignment, your challenge is to build a "singly linked list" that can handle n-number of elements. Although
we’re creating our own dynamic structure, the underlying data structure must be a Node class. **You
are NOT allowed to use an ArrayList or any other data structure as the underlying storage.**

## Instructions

- accept the assignment through GitHub classroom
- take a look at the `SinglyLinkedList` interface and read through the documentation
- this file is located at `src/main/java/edu/ensign/cs335/careerconnection/structure/list/SinglyLinkedList.java`
    - **note: do NOT change this class!**
- open `SinglyLinkedListImpl` and complete the code anywhere there is a `TODO` comment
    - this file is located at `src/main/java/edu/ensign/cs335/careerconnection/structure/list/SinglyLinkedListImpl.java`
- check your work by running mvn test
- submit your finished work to GitHub