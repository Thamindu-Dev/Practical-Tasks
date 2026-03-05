print("Welcome to Project 3: Odd or Even Checker")

num = input('Enter the number: ')
while num == "":
    print('Please enter a number')
    num = input('Enter the number: ')

num = int(num)

if num % 2 == 0:
    print('your number is even number')
else:
    print('your number is odd number')
