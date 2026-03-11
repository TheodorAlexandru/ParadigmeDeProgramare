import os

def isFile(paths):
    for path in paths:
        if os.path.isfile(path):
            yield path

def isTXT(paths):
    for path in paths:
        name,extensie = os.path.splitext(path)
        if extensie == ".txt":
            yield path

def count_lines(paths):
    for path in paths:
        with open(path,'r') as file:
            count_lines = 0
            for line in file:
                count_lines+=1
            filename=os.path.basename(path)
            yield filename,count_lines


def display_results(paths):
    for path, count_lines in paths:
        print(f"{path}: {count_lines} lines")


if __name__ == "__main__":
    file_list = ["salut1.txt", "salut2.txt", "salut3.txt", "ceva.jpg", "ceva2.pdf"]

    files = isFile(file_list)
    txtFile = isTXT(files)
    lines = count_lines(txtFile)

    display_results(lines)