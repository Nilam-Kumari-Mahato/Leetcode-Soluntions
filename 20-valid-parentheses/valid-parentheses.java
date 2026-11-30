class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        if(s.length() % 2 !=0){
            return false;
        }
        for(int i=0 ; i<s.length() ; i++){
            if (s.charAt(i) == '(' || 
                s.charAt(i) == '[' || 
                s.charAt(i) == '{'){
                    stack.push(s.charAt(i));
            }
            else if(s.charAt(i) == ')' ||
                s.charAt(i) == ']'||
                s.charAt(i) == '}'){

                    if(i == 0 || stack.size() ==0){
                        return false;
                    }
                    Character ch = s.charAt(i);
                    switch (ch){
                        case ')':
                            if(stack.pop() != '('){
                                return false;
                            }
                            break;
                        case ']':
                            if(stack.pop() != '['){
                                return false ;
                            }

                            break;
                        case '}':
                            if(stack.pop() != '{'){
                                return false;
                            }
                            break;
                    }
            }
            
        }

        if(stack.size() != 0){
            return false;
        }

        return true;
    }
}