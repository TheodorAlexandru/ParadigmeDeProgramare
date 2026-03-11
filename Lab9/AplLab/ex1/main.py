import copy
from abc import ABCMeta
from typing import List

class File(metaclass=ABCMeta):
    def __init__(self,title: str, author: str, paragraphs: List[str]):
        self.title=title
        self.author=author
        self.paragraphs = paragraphs

    @classmethod
    def read_file_from_stdin(cls):
        title=input("Titlu: ")
        author=input("Autor: ")
        n=int(input("Numar paragrafe: "))
        paragraphs = [input(f"Paragraf {i + 1}:") for i in range(0,n)]
        return title, author, paragraphs

class HTMLFile(File):
    def __init__(self,title,author,paragraphs):
        super().__init__(title,author,paragraphs)

    def print_html(self):
        print("<html>")
        print("<body>")
        print(f"<h1>{self.title}</h1><h2>{self.author}</h2>")
        for i in self.paragraphs:
            print(f"<p>{i}</p>")
        print("</html>")
        print("</body>")

class JSONFile(File):
    def __init__(self,title,author, paragraphs):
        super().__init__(title,author,paragraphs)
    def print_json(self):
        print("{")
        print(f"\tTitle: {self.title}")
        print(f"\tAuthor: {self.author}")
        print("\tParagraphs: [")
        n=len(self.paragraphs)
        for i in range(0,n-1):
            print(f"\t\t{self.paragraphs[i]},")
        print(f"\t\t{self.paragraphs[n-1]}")
        print("\t]")
        print("}")

class TextFile(File):
    def __init__(self,title,author, paragraphs,template):
        super().__init__(title,author,paragraphs)
        self.template=template
    def print_text(self):
        pass
    def clone(self):
        return copy.copy(self)

class ArticleTextFile(TextFile):
    def __init__(self, title, author, paragraphs):
        super().__init__(title,author,paragraphs,template="Article")
    def print_text(self):
        print(f"Template: {self.template}")
        print(f"\tTitle: {self.title}")
        print(f"\t\tBy: {self.author}")
        for i in self.paragraphs:
            print(f"{i}")

class BlogTextFile(TextFile):
    def __init__(self,title,author,paragrapghs):
        super().__init__(title,author,paragrapghs,template="Blog")
    def print_text(self):
        print(f"Template: {self.template}")
        print(f"Title: {self.title}")
        for i in self.paragraphs:
            print(f"{i}")
        print(f"\nWritten by: {self.author}")

class FileFactory:
    def factory(file_type: str, title: str, author: str, paragraphs: List[str]):
        if file_type == "html":
            return HTMLFile(title,author,paragraphs)
        elif file_type == "json":
            return JSONFile(title, author, paragraphs)
        elif file_type == "article":
            prototype = ArticleTextFile(title,author,paragraphs)
            return prototype.clone()
        elif file_type == "blog":
            prototype = BlogTextFile(title,author,paragraphs)
            return prototype.clone()
        else:
            raise ValueError("Tip fisier necunoscut")

def main():
    title,author,paragraphs = File.read_file_from_stdin()
    file_type = input("Tip fisier (html/json/article/blog): ")
    file = FileFactory.factory(file_type,title,author,paragraphs)
    if isinstance(file,HTMLFile):
        file.print_html()
    elif isinstance(file,JSONFile):
        file.print_json()
    elif isinstance(file,TextFile):
        file.print_text()

if __name__ == "__main__":
    main()