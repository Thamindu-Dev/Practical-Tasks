def calc():
    while True:
        try:
            num1 = int(input("Enter first number:"))
            break
        except ValueError:
            print("Invalid input. Please enter a valid integer.")

    while True:
        try:
            num2 = int(input("Enter second number:"))
            break
        except ValueError:
            print("Invalid input. Please enter a valid integer.")

    while True:
        oprt = input("Enter operation(+,-,*,/): ")
        if len(oprt) == 1 and oprt in ['+', '-', '*', '/']:
            break
        else:
            print("Error: Invalid operation. Please enter one of +, -, *, /.")

    if oprt == '+':
        result = num1 + num2   
    elif oprt == '-':
        result = num1 - num2
    elif oprt == '*':
        result = num1 * num2
    elif oprt == '/':
        if num2 != 0:
            result = num1 / num2
        else:
            result = "Error: Division by zero"
    else:
        result = "Error: Invalid operation"

    print(f"Answer: {num1} {oprt} {num2} = {result}")

    while True:
        again = input("Want to try again? (yes/no) ➜ ").strip().lower()
        if again in ['yes', 'y']:
            print("\n Restarting the calculator...\n")
            calc()
            return

        elif again in ['no', 'n']:
            print("\n Thank you see you again!")
            return
        else:
            print(" y/n only! ")

calc()