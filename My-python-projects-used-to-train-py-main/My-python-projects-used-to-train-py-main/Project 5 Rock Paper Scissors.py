import random

print("--- Rock, Paper, Scissors ---")
print("1. rock")
print("2. paper")
print("3. scissors")

options = ["rock", "paper", "scissors"]
user_choice = int(input('select your choice (1-3): '))
if user_choice > 3 or user_choice < 1:
    print("Invalid number! You must choose 1, 2, or 3.")
    user_choice = int(input('select your choice (1-3): '))
else:
    user_choice = options[user_choice - 1]

pc_choice = random.choice(options)
print(f"\nYou chose: {user_choice}")
print(f"PC chose:  {pc_choice}")

if user_choice == pc_choice:
    print("""It's a Tie!""")

elif (user_choice == "rock" and pc_choice == "scissors") or \
     (user_choice == "paper" and pc_choice == "rock") or \
     (user_choice == "scissors" and pc_choice == "paper"):
    print("User Won!")

else:
    print('PC Won!')
