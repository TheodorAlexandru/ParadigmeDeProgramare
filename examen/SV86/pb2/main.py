from abc import ABC, abstractmethod
from tkinter import *


class AbstractFactory(ABC):
    @abstractmethod
    def createButton(self, parent,language):
        pass

class ButtonFactory(AbstractFactory):
    def clickExitButton(self):
        exit()
    def createButton(self, parent,language):
        if(language == "english"):
            b = Button(parent, text="EnglishButton", command=self.clickExitButton)
        elif (language == "german"):
            b = Button(parent, text="GermanButton", command=self.clickExitButton)
        elif (language == "spanish"):
            b = Button(parent, text="SpanishButton", command=self.clickExitButton)
        else:
            b = Button(parent, text="defaultButton", command=self.clickExitButton)
        return b

class Window(Frame):

    def __init__(self, language, master=None):
        Frame.__init__(self, master)
        self.master = master
        b = ButtonFactory()
        self.pack(fill=BOTH, expand=1)
        exitButton = b.createButton(self, language)
        exitButton.place(x=0, y=0)


if __name__ == '__main__':
    root = Tk()
    app = Window("german", root)
    root.wm_title("Tkinter button")
    root.geometry("320x200")
    root.mainloop()
