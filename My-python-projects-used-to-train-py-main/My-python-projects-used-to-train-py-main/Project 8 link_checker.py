import requests
from colorama import Fore, Style, init

init()

def check_links(urls):
    print(f"{Fore.CYAN}--- Link Checker ---{Style.RESET_ALL}\n")

    for url in urls:
        url = url.strip()

        if not url.startswith("http"):
            url = "https://" + url
        try :
            request =requests.get(url, timeout=3)
            if request.status_code == 200:
                print(f"[UP] {url} {Fore.GREEN} is live {Style.RESET_ALL}")
            else :
                print(f"[DOWN] {url} {Fore.RED} is Down {Style.RESET_ALL}")
        
        except requests.exceptions.ConnectionError:
            print(f"{Fore.RED}[FAIL] {url} is not reachable{Style.RESET_ALL}")
        except Exception as e:
            print(f"{Fore.YELLOW}[ERR]  {url} ({str(e)}){Style.RESET_ALL}")
            
print(f"{Fore.CYAN} Link Checker started {Style.RESET_ALL}")

my_links = str(input("Enter URLs separated by commas: ")).split(",")

if __name__ == "__main__":
    check_links(my_links)
