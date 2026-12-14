class BrowserHistory {
    Stack<String> st1;
    Stack<String> st2;
    String curr;

    public BrowserHistory(String homepage) {
        st1 = new Stack<>();
        st2 = new Stack<>();
        curr = homepage;
    }

    public void visit(String url) {
        st1.push(curr);
        curr = url;

        st2 = new Stack<>();
    }

    public String back(int steps) {
        
        while (!st1.isEmpty() && steps-- > 0) {
            st2.push(curr);
            curr = st1.peek();
            st1.pop();
        }
        return curr;
    }

    public String forward(int steps) {
        
        while (!st2.isEmpty() && steps-- > 0) {
            st1.push(curr);
            curr = st2.peek();
            st2.pop();
        }
        return curr;
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */