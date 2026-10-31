package exercises;

/**
 * Exercise 5: Method demonstrating propagated exceptions with throw and throws.
 *
 * Explanation:
 * 'throw' is a keyword used to explicitly throw a single exception instance from within a method or block of code.
 * 'throws' is a keyword used in a method signature to declare that the method might throw one or more exceptions,
 * passing the responsibility of handling them to the caller of the method.
 */
public class Propagation {

    /**
     * Calls the second method and declares that it might throw an Exception.
     */
    public void firstMethod() throws Exception {
        secondMethod();
    }

    /**
     * Calls the third method and declares that it might throw an Exception.
     */
    public void secondMethod() throws Exception {
        thirdMethod();
    }

    /**
     * Throws an exception that propagates up the call stack.
     * 
     * @throws Exception always throws an exception to demonstrate propagation.
     */
    public void thirdMethod() throws Exception {
        // 'throw' is used to explicitly throw a new instance of an Exception
        throw new Exception("Exception propagated from thirdMethod to secondMethod, then to firstMethod.");
    }
}