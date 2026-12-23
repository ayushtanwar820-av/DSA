class BrowserHistory {
        
    Deque<String> browserHistory;
    Deque<String> forwardHistory;

    public BrowserHistory(String homepage) {
        browserHistory = new ArrayDeque<>();
        forwardHistory = new ArrayDeque<>();

        browserHistory.push(homepage);
    }
    
    public void visit(String url) {
        browserHistory.push(url);
        forwardHistory.clear();
    }
    
    public String back(int steps) {
        for(int i=1 ; i<=steps ; i++){
            if(browserHistory.size() > 1){
                String temp = browserHistory.pop();
                forwardHistory.push(temp);
            }
            else{
                break;
            }
        }

        return browserHistory.peek();
    }
    
    public String forward(int steps) {
        if(browserHistory.size() > 0){
            for(int i=1 ; i<=steps ; i++){
                if(!forwardHistory.isEmpty()){
                    String temp = forwardHistory.pop();
                    browserHistory.push(temp);
                }
                else{
                    break;
                }
            }
        }

        return browserHistory.peek();
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forwardHistory(steps);
 */