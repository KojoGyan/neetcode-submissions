class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> num = new Stack<>();
        for (String i : tokens) {
            if (!Set.of("+", "-", "/", "*").contains(i)) {
                num.push(Integer.parseInt(i));
                continue;
            }

            int num2 = num.pop();
            int num1 = num.pop();
            num.push(performOperation(i, num1, num2));
        }
        return num.peek();
    }
}

int performOperation(String op, int num1, int num2) {
    int res = 0;
    switch (op) {
        case "+":
            res = num1 + num2;
            break;
        case "-":
            res = num1 - num2;
            break;
        case "/":
            res = num1 / num2;
            break;
        case "*":
            res = num1 * num2;
            break;
    }

    return res;
}
