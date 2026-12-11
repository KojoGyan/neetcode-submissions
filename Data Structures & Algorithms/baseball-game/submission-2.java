class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> record = new Stack<>();
        int sum=0;

        for(String op: operations){
            if(op.equals("+")){
                int num2=record.pop();
                int num1=record.pop();
                record.push(num1);
                record.push(num2);
                record.push(num1+num2);
            }
            else if(op.equals("D")){
                int num=record.peek()*2;
                record.push(num);
            }
            else if(op.equals("C")){
                record.pop();
            }
            else{
                record.push(Integer.parseInt(op));
            }
        }
        while (!record.isEmpty()){
            sum+=record.pop();
        }
        return sum;
    }
}