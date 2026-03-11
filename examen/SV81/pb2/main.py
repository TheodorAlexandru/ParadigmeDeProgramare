from abc import ABC, abstractmethod

class command(ABC):
    @abstractmethod
    def execute(self):
        pass

class student:
    def __init__(self, nume, stare):
        self.nume = nume
        self.stare = stare

    def schimbare_stare(self, noua_stare):
        print(f"studentul {self.nume} are starea {noua_stare}")
        self.stare = noua_stare

class fericit(command):
    def __init__(self, student):
        self.student = student

    def execute(self):
        self.student.schimbare_stare("fericit")


class trist(command):
    def __init__(self, student):
        self.student = student

    def execute(self):
        self.student.schimbare_stare("trist")


class disperat(command):
    def __init__(self, student):
        self.student = student

    def execute(self):
        self.student.schimbare_stare("disperat")


class indragostit(command):
    def __init__(self, student):
        self.student = student

    def execute(self):
        self.student.schimbare_stare("indragostit")

class colega:
    def __init__(self):
        self.istoric = []

    def trimite_comanda(self, comanda: command):
        comanda.execute()
        self.istoric.append(comanda)


if __name__ == '__main__':
    s1 = student("Monica" , "neutru")
    s2 = student("Sebi" , "nervos")
    t = trist(s1)
    c = colega()
    c.trimite_comanda(t)
