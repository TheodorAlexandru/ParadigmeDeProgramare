import subprocess

comanda = input("introduceti comanda(ex: ip a | grep inet | wc -l): ")

comenzi_separate = [cmd.strip() for cmd in comanda.split("|")]

proces_anterior = None

for cmd in comenzi_separate:
    if proces_anterior is None:
        proces_anterior = subprocess.Popen(cmd, stdout = subprocess.PIPE, shell = True, text = True)
    else:
        proces_anterior = subprocess.Popen(cmd, stdin = proces_anterior.stdout, stdout = subprocess.PIPE, shell = True, text=True)

output, err= proces_anterior.communicate()
print(output)

