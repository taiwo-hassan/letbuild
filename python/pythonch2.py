#2.1
#x=2
# value of 2 + 2 is 4
# x=
#5=5
#2.2
#it will collect the integer but store it as a string
#2.3
grade=int(input("enter grade"))
if grade >= 90:
    print("Congratulations ! Youur grade of 90 earns you an A in this course ")

#2.4
left=27.5
right=2
result=left + 27.5
minus=left-right
multiply=left*right
divide=left/right
quotient=left//right
expo=left**right
print(f""" Addition {result}
subtract = {minus}
multiplication = {multiply}
division = {divide}
quotient={quotient}
expo={expo}
""")

#2.5
pi=3.14159
radius=2
diameter=2 *radius
circumference=2*pi*radius
area=pi*radius**2
print( f" diameter = {diameter}\n circumference= {circumference},area={area} ")


#2.6
digit=int (input("enter digit "))
if (digit%2==0) :
    print("it is an even number")
else  :
    print("it is an odd number")

#2.7
number=1024
if (number%4==0) :
    print("it is amultiple of 4")
if (2%10==0) :
    print("it is amultiple of 10")
else :
    print("it is not")
    
#2.8
print(f"{'number':<9}     square    {'cube':>9}")
for number in range(1,6) :
    square=number**2
    cube=number**3
    print(f"{number:<9}     {square}        {cube:>9} ")
    
    
print("    ")    
    
    
#2.9
 
print(ord('A') )
print(ord('B') )
print(ord('C') )
print(ord('D') )
print(ord('b') )
print(ord('c') )
print(ord('d') ) 
print(ord('0') )
print(ord('1') )
print(ord('2') )
print(ord('$') )
print(ord('*') )
print(ord('+') )
print(ord(' ') )



#2.10
number=int(input("enter number"))
number1=int(input("enter number"))
number2=int(input("enter number"))   
sum=number+number1+number2
average=sum/3
product=number*number1*number2
small=number
large=number
if(number2>small<number1):
    print(small ,"is the  smallest")
elif(small>number2<number1) : 
     print(number2 ,"is the  smallest")
elif(small>number1<number2) : 
     print(number1 ,"is the  smallest")  
     
if(number2<large>number1):
    print(large ,"is the  largest")
elif(large<number2>number1) : 
     print(number2 ,"is the   largest")
elif(large<number1>number2) : 
     print(number1 ,"is the   largest")  
print(f"Sum={sum},Average = {average},Product={product}")

#2.11
digit=int(input("enter number"))  
while(digit%10!=0) :
    seperated=digit%10
    digit//=10
    print(seperated)
#2.12
principal=1000
rate=7/100
n=10
while(n<=30) :
    amount=principal*(1+rate)**n
    
    print(f"after {n} years = {amount}")
    n+=10
#2.13
number=2**-16
print(number)

#2.14
age=int(input("enter your age"))
maximum_heart_rate=220-age


#2.15
number=float(input("enter number"))
number1=float(input("enter number"))
number2=float(input("enter number"))  
small=number
if(number2>small<number1):
    print(small ,"is the  smallest")
elif(small>number2<number1) : 
        small=number2
        print(small,"is the  smallest")
elif(small>number1<number2) :
        small=number
        print(small ,"is the  smallest")  
if (number1!=small and number2!=small) :
        smallest=number1
        if(smallest>number2) : 
            smallest=number2
            print(smallest)
        else :
                print(smallest)
                
if (number!=small and number1!=small) :
        smallest=number
        if(smallest>number1) : 
            smallest=number1
            print(smallest)
        else :
                print(smallest)  
if (number!=small and number2!=small) :
        smallest=number
        if(smallest>number2) : 
            smallest=number2
            print(smallest)
        else :
                print(smallest)
                
if(small!=number and smallest!=number) :
    print(number)
if(small!=number1 and smallest!=number1) :
    print(number1)
if(small!=number2 and smallest!=number2) :
    print(number2)
