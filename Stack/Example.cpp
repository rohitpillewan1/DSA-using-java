#include<iostream>
using namespace std;

class InfixToPostfix{
    public:
    char *stack;
    char *op;
    int top1,top2;
        InfixToPostfix(){
            stack = new char[100];
            op = new char[100];
            top1=-1;
            top2=-1;
        }
        char precision(char ch) {
            if(ch=='^'){
                return 3;
            }else if(ch=='*' || ch=='/'){
                return 2;
            }else if(ch=='+' || ch=='-'){
                return 1;
            }else {
                return 0;
            }
        }
        void push(char ch){
            top1=top1+1;
            stack[top1]=ch;
        }

        char pop(){
            char temp=stack[top1];
            top1=top1-1;
            return temp;
        }
        void output(char ch){
            top2=top2+1;
            op[top2]=ch;
        }

        void postfix(string str){ // (A+B)+(C-D*E)^((F-G)*H)
          char item,x;
          push('(');
          for(int i=0;str[i]!='\0';i++){
            x=pop();
            item=str[i];
            if(item>='a' || item<='z' && item>='A' && item<='Z'){
                push(x);
                output(item);
            }else if(item=='('){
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
               cout<<"Invalid Expression !"<<endl;
            }
          }

          for(int i=top1;stack[i]!='(';i--){
            x=pop();
            output(x);
          }
        }

        void display(){
            for(int i=0;i<=top2;i++){
                cout<<op[i];
            }
        }
};
int main(){
    InfixToPostfix *p = new InfixToPostfix();
    string str;
    cout<<"enter the infix expression ";
    cin>>str;
    p->postfix(str);
    p->display();
    return 0;

}