package thecalculator.nator;
import java.util.*;

public class MathyMathyThings {
    double pemdas(String doMath){
        doMath = doMath.replace(" ", "");
        String mathEqu = sya(doMath);
        mathEqu = mathEqu.replaceAll(" ", "");
        return doTheMath(mathEqu);
    }
    static double doTheMath(String mathEqu){
        Stack<Double> evaluate = new Stack<Double>();
        for(int i = 0; i < mathEqu.length(); i++){
            char c = mathEqu.charAt(i);
            if(!(leftToRightOps(c) || c == '^')){
                System.out.println((double) (c - '0'));
                evaluate.push((double) (c - '0'));
            }else{
                double num2 = evaluate.pop();
                double num1 = evaluate.pop();
                System.out.println(num2 + " " + num1);
                evaluate.push(calculate(num1, num2, c));
            }
        }
        return evaluate.pop();
    }
    static double calculate(double num1, double num2, char opp){
        if(opp == '+'){return num1 + num2;}
        else if(opp == '-'){return num1 - num2;}
        else if(opp == '*'){return num1 * num2;}
        else if(opp == '/'){return num1 / num2;}
        else if(opp == '^'){return Math.pow(num1, num2);}
        else{
            System.out.println("This operator is unknown");
            System.exit(1);
            return 0;
        }
    }
    static int operations(char ch){
        if(ch == '+'||ch == '-'){return 1;
        }else if(ch == '*'||ch == '/'){return 2;
        }else if(ch == '^'){return 3;
        }else{return -1;}
    }

    static boolean leftToRightOps(char ch){
        if(ch =='+'||ch=='-'||ch=='*'||ch=='/'){
            return true;
        }else{return false;}
    }
    public static String sya(String equ){
        Stack<String> stack = new Stack<String>();
        String output = new String("");

        for(int i = 0; i < equ.length(); i++){
            char c = equ.charAt(i);
            System.out.println(c);
            if(Character.isDigit(c)){
                output += c;
            }else if(c == '('){
                stack.push(String.valueOf(c));
            }else if(c == ')'){
                while(!stack.isEmpty() && (stack.peek() != "(")){
                    output += stack.pop();
                }
                output = output.replace("(", "");
            }else{
                while(!stack.isEmpty() && operations(c) <= operations(stack.peek().charAt(0)) && leftToRightOps(c)){
                    output += stack.pop();
                }
                stack.push(String.valueOf(c));
            }
            System.out.println(output);
        }
        while(!stack.isEmpty()){
            if(stack.peek().charAt(0) == '('){
                return "Invalid";
            }
            output += stack.pop();
        }
        System.out.println(output);
        return output;
    }
}
