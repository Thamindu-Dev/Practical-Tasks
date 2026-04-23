print('Welcome to celsius to fahrenheit converter')

cel_text = input('Input Temp in Celsius: ')
while cel_text == "":
    print('Enter the value')
    cel_text = input('Input Temp in Celsius: ')

cel_fl = float(cel_text)

fahr = (cel_fl * 9/5) + 32

print(f"Celsius: {cel_fl}, \nFahrenheit: {fahr}")
