class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> temp=new Stack<>();
        for(String s:operations){
        if(s.equals("D")){
                if(temp.isEmpty())continue;
                int top=temp.peek();
                top*=2;
                temp.push(top);
            }
            else if(s.equals("C")){
                if(temp.isEmpty())continue;
                temp.pop();}
            else if(s.equals("+")){
                if(temp.isEmpty())continue;
                int num2=temp.pop();
                int num1=temp.pop();
                temp.push(num1);
                temp.push(num2);
                temp.push(num1+num2);
            }
            else temp.push(Integer.parseInt(s));
        }
int sum=0;
while(!temp.isEmpty())
    sum+=temp.pop();
        return sum;
    }
}