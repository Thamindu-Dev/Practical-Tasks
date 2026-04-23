import random
import string

def pass_gen():
    
    print("Whelcome to the Password Generator!")

    while True:
        try:
            c_count =int(input("How many letters would you like in your password?(8-50): "))
            if 8 <= c_count <= 50:
                break
            else:
                print("Please enter a number between 8 and 50.")
        except ValueError:
            print("Invalid input. Please enter a valid number.")

    # Extra options
    s_want = (input("Do you want symbols? y/n: ")).strip().lower() in ['no', 'n', 'yes', 'y']
    n_want = (input("Do you want numbers? y/n: ")).strip().lower() in ['no', 'n', 'yes', 'y']
    u_want = (input("Do you want uppercase letters? y/n: ")).strip().lower() in ['no', 'n', 'yes', 'y']
    l_want = (input("Do you want lowercase letters? y/n: ")).strip().lower() in ['no', 'n', 'yes', 'y']
    
    characters = ""
    guaranteed = ""

    if s_want:
        characters += string.punctuation
        guaranteed += random.choice(string.punctuation)
    
    if n_want:
        characters += string.digits
        guaranteed += random.choice(string.digits)
    
    if u_want:
        characters += string.ascii_uppercase
        guaranteed += random.choice(string.ascii_uppercase)
    
    if l_want:
        characters += string.ascii_lowercase
        guaranteed += random.choice(string.ascii_lowercase)
    
    if not characters:
        print("None of above selected. Defaulting to all character types.")
        characters = string.ascii_letters + string.digits + string.punctuation
        guaranteed = "Ab1!"
    
    # Remaining characters random fill
    remaining_length = c_count - len(guaranteed)
    if remaining_length < 0:
        remaining_length = 0

    # Guaranteed letters shuffle
    pass_list = list(guaranteed)
    for _ in range(remaining_length):
        pass_list.append(random.choice(characters))
    random.shuffle(pass_list)
    password = ''.join(pass_list)
    
    # Final result
    print(f"Your generated password is: {password}")

    #Again
    while True:
        again = input("Do you want to try again? y/n: ").strip().lower()
        if again in ['yes', 'y']:
            pass_gen()
            return
        elif again in ['no', 'n']:
            print("Thank you for using the Password Generator. Goodbye!")
            return
        else:
            print("Invalid input. Please enter 'y' or 'n'.")
pass_gen()