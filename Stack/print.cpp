#include<iostream>
using namespace std;

class InfixToPostfix{
    public:
        char *stack;
        int top,top2;
        char *op;
        char x,item;
        InfixToPostfix(){
            stack = new char[100];
            op = new char[100];
            top=-1;
            top2 = -1;
        }

        int precision(char ch){
            if(ch=='^'){
                return 3;
            }else if(ch=='+' || ch=='-'){
                return 1;
            }else if(ch=='/'||ch=='*'){
                return 2;
            }else{
                return 0;
            }
        }

        void push(char ch){
            top=top+1;
            stack[top]=ch;
        }
        char pop(){
            char temp=stack[top];
            top=top-1;
            return temp;
        }
        void output(char ch){
            top2=top2+1;
            op[top2]=ch;
        }

        void postfixExpression(string str)
        {
          push('(');
          for(int i=0;i<str[i]!='\0';i++){
            x=pop();
            item=str[i];
            fflush(stdin);
            if((item>='a' && item<='z') || (item>='A' && item<='Z')){
                push(x);
                output(item);
            } else if(item=='('){
                push(x);
                push(item);
            }else if(item==')'){
                while(x!='('){
                    output(x);
                    x=pop();
                }
            }else if(precision(item)<=precision(x)){
                while(precision(item)<=precision(x)){
                    output(x);
                    x=pop();
                }
                push(x);
                push(item);
            }else if(precision(item)>precision(x)){
                push(x);
                push(item);
            }else{
                cout<<"Invalid Expression"<<endl;
            }
          }
          for(int i=top;stack[i]!='(';i--){
            x=pop();
            output(x);
          }
        }

        void display(){
            for(int i=0;op[i]!='\0';i++){
                cout<<op[i];
            }
        }

};

int main(){
    InfixToPostfix p ;
    string str;
    cout<<"enter the infix expression "<<endl;
    cin >> str;
    p.postfixExpression(str);
    p.display();
    return 0;
}