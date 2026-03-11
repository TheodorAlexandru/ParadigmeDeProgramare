class Originator:
    def __init__(self, data):
        self.data = data

    def apply_lambda(self, nr):
        if nr == 1:
            self.data = list(map(lambda x: x+1 if x%2 != 0 else x, self.data))
        elif nr == 2:
            self.data = list(map(lambda x: 3*x*x - 2*x + 1, self.data))
        elif nr == 3:
            self.data = list(map(lambda x: x*x, self.data))

    def save_state(self):
        return Memento(self.data)

    def undo_state(self, memento):
        self.data = memento.get_state()

class Memento:
    def __init__(self, lista):
        self.lista = lista

    def get_state(self):
        return self.lista

class CareTaker:
    def __init__(self, originator):
        self.mementos = []
        self.originator = originator

    def addMemento(self):
        self.mementos.append(self.originator.save_state())

    def undo(self):
        memento = self.mementos.pop()
        self.originator.undo_state(memento)

if __name__ == "__main__":
    lista = [1, 2, 3, 4]

    originator = Originator(lista)
    caretaker = CareTaker(originator)

    print(originator.data)
    caretaker.addMemento()
    originator.apply_lambda(1)

    print(originator.data)
    caretaker.addMemento()
    originator.apply_lambda(2)

    print(originator.data)
    caretaker.addMemento()
    originator.apply_lambda(3)
    print(originator.data)

    ok = (int)(input("Doriti restaurarea: "))

    if ok == 1:
        caretaker.undo()
        print(originator.data)

        caretaker.undo()
        print(originator.data)

        caretaker.undo()
        print(originator.data)