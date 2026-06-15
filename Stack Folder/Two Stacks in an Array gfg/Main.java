class twoStacks {
    int[] arr;
    int t1;
    int t2;
    int size;
    twoStacks() {
        arr=new int[200];
        size=200;
        t1=-1;
        t2=200;
    }

    // Function to push an integer into the stack1.
    void push1(int x) {
        if(t1+1<t2){
            arr[++t1]=x;
        }
    }

    // Function to push an integer into the stack2.
    void push2(int x) {
        
        if(t1+1<t2){
            arr[--t2]=x;
        }
    }

    // Function to remove an element from top of the stack1.
        
    int pop1() {
        if(t1>=0){
            return arr[t1--];
        }
        return -1;
        
    }

        
    // Function to remove an element from top of the stack2.
    int pop2() {
        if(t2<size)
            return arr[t2++];
        else
            return -1;
    }
}