package com.java.oops.abstractiondemo;

/* Abstraction is the process of hiding the essential details and showing only the important details.
 * In java perspective abstraction is achieved using abstract classes and interfaces and override the abstract methods for implementation.
 * *** in overriding process the abstract classes are being extended by a sub class (use "extends" keyword).
 * *** in overriding process the interfaces are being implemented by a subclass(use "implements" keyword)
 * 
 * abstract classes does not achieve pure abstraction, where as interfaces are achieves 100% abstraction.
 * reasons: 
 * 1) abstract classes can have both abstract methods(incomplete methods) and concrete methods(complete methods)
 * 2) where as methods declared in interfaces are by default public and abstract.  
 * 
 * 
 * 
 * 
 */


public abstract class A {
	
	abstract void bike();

}
