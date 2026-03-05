animal = input('Name an animal: ')
while animal == "":
    print("enter exact details")
    animal = input('Name an animal: ')
    
color = input('Namae a color: ')
while color == "":
    print("enter exact details")
    color = input('Namae a color: ')
    
action = input('Input action: ')
while action == "":
    print("enter exact details")
    action = input('Input action: ')

print(f"I saw a {color} {animal} {action} in my dream!")
