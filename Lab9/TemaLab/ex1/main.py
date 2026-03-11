import subprocess
from abc import abstractmethod

class FileHandler:
    def __init__(self, next = None):
        self.next = next
    def handle_file(self,file_content):
        if self.can_handle(file_content):
            language = self.get_language()
            return language
        elif self.next:
            return self.next.handle_file(file_content)

    @abstractmethod
    def can_handle(self, file_content):
        pass

    @abstractmethod
    def get_language(self):
        pass

class kotlinHandler(FileHandler):
    def can_handle(self, file_content):
        return "fun" in file_content or "when" in file_content

    def get_language(self):
        return "kotlin"


class pythonHandler(FileHandler):
    def can_handle(self, file_content):
        return "def" in file_content or "import" in file_content

    def get_language(self):
        return "python"


class javaHandler(FileHandler):
    def can_handle(self, file_content):
        return "public static void main" in file_content

    def get_language(self):
        return "java"


class bashHandler(FileHandler):
    def can_handle(self, file_content):
        return "#!/bin/bash" in file_content

    def get_language(self):
        return "bash"

class Command:
    def __init__(self,content):
        self.content = content

    @abstractmethod
    def execute(self):
        pass

class kotlinCommand(Command):
    def execute(self):
        output = subprocess.check_output(["kotlin", "-e", self.content], text=True)
        return output

class pythonCommand(Command):
    def execute(self):
        output = subprocess.check_output(["python3", "-c", self.content], text=True )
        return output

class javaCommand(Command):
    def execute(self):
        output = subprocess.check_output(["java", "Main", self.content], text=True)
        return output

class bashCommand(Command):
    def execute(self):
        output = subprocess.check_output(["bash", "-c", self.content], text=True)
        return output

def get_command(language, content):
    commands = {
        "python": pythonCommand,
        "bash": bashCommand,
        "java": javaCommand,
        "kotlin": kotlinCommand
    }
    return commands[language](content)

def main():
    with open("file.txt", "r") as file:
       file_content = file.read()

    handler_chain = kotlinHandler(pythonHandler(javaHandler(bashHandler())))
    language = handler_chain.handle_file(file_content)
    command = get_command(language, file_content)
    output = command.execute()
    print(output)

if __name__ == '__main__':
    main()


