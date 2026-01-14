import java.util.Stack;
public class StackExample{
    Stack<Integer> stack = new Stack<>();

    // a)Push element onto a stack
    public void pushElement(int value){
        stack.push(value);
        System.out.println(value + " Pushed into stack");
    }
    // b) Pop element from the stack

    public void popElement() {
        if (!stack.isEmpty()){
            int removed = stack.pop();
            System.out.println("Stack is empty. Cannot pop. ");
        }
    }

    // c) Check if stack is empty
    public void checkEmpty() {
        if (stack.isEmpty()){
            System.out.println("Stack is empty");
        } else{
            System.out.println("Stack is not empty");
        }
    }

    public static void main(String[] args)
    {
        StackExample obj = new StackExample();
        obj.pushElement(10);
        obj.pushElement(20);
        obj.pushElement(30);

        obj.checkEmpty();

        obj.popElement();
        obj.popElement();
        obj.popElement();
        obj.popElement();  //check extra pop
    }
}