import os
import tkinter as tk
import pygubu
from math import sqrt


def is_prime(number):
    if number < 2:
        return False
    for i in range(2, int(sqrt(number)) + 1):
        if number % i == 0:
            return False
    return True

class Parser:
    ROOT_DIR = os.path.dirname(os.path.abspath(__file__))

    def __init__(self, master):
        self.master = master
        # 1: Create a builder
        self.builder = builder = pygubu.Builder()

        # 2: Load an ui file
        ui_path = os.path.join(self.ROOT_DIR, 'parser0.ui')
        builder.add_from_file(ui_path)

        # 3: Create the widget using a master as parent
        self.parser = builder.get_object('Parser', master)

        self.add_list_btn = self.builder.get_object('add_list_btn')
        self.filter_odd_btn=self.builder.get_object('filter_odd_btn')
        self.filter_prime_btn=self.builder.get_object('filter_prime_btn')
        self.sum_btn = self.builder.get_object('sum_btn')
        self.result_text=self.builder.get_object('result_text')
        self.integer_list_text = self.builder.get_object('integer_list_text')



        self.add_list_btn['command'] = self.add_list
        self.filter_odd_btn['command'] = self.filter_odd
        self.filter_prime_btn["command"] = self.filter_prime
        self.sum_btn["command"]=self.sum_numbers

        builder.connect_callbacks(self)
        self.integer_list = None

    def add_list(self):
        result = self.integer_list_text.get("1.0", tk.END)
        result = result.strip().replace(' ', '')
        result = [int(item) for item in result.split(',')]
        self.integer_list = result
        self.afiseaza_in_result_text()

    def filter_odd(self):
        if self.integer_list == None:
            print("Lista goala")
            return
        for number in self.integer_list:
            if number %2 == 0:
                self.integer_list.remove(number)
        self.afiseaza_in_result_text()


    def filter_prime(self):
        if self.integer_list == None:
            print("Lista goala")
            return
        self.integer_list = [number for number in self.integer_list if is_prime(number)]
        self.afiseaza_in_result_text()

    def sum_numbers(self):
        if self.integer_list == None:
            print("Lista goala")
            return
        result=sum(self.integer_list)
        self.integer_list.clear()
        self.integer_list.append(result)
        self.afiseaza_in_result_text()

    def afiseaza_in_result_text(self):
        sir = ""
        for number in self.integer_list:
            if sir != "":
                sir += ", "
            sir += str(number)
        self.result_text.delete(1.0, tk.END)
        self.result_text.insert(1.0,sir)

if __name__ == '__main__':
    root = tk.Tk()
    root.title('Exemplul 1 cu Tkinter si PyGubu')
    app = Parser(root)
    root.mainloop()
