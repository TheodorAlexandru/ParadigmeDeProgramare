
from abc import ABC, abstractmethod
import threading

semafor = threading.Semaphore(1)

class operatie(threading.Thread, ABC):
    def __init__(self, dictionar, valoare):
        self.dictionar = dictionar
        self.valoare = valoare

    @abstractmethod
    def execute(self, dictionar, valoare):
        pass

class adunare(operatie):
    def execute(self, dictionar, valoare):
        semafor.acquire()
        for cheie in dictionar:
            dictionar[cheie] += valoare
        print(f"Adunare cu {valoare}, Dictionar: {dictionar}")
        semafor.release()

class scandere(operatie):
    def execute(self, dictionar, valoare):
        semafor.acquire()
        for cheie in dictionar:
            dictionar[cheie] -= valoare
        print(f"Inmultire cu {valoare}, Dictionar: {dictionar}")
        semafor.release()

class inmultire(operatie):
    def execute(self, dictionar, valoare):
        semafor.acquire()
        for cheie in dictionar:
            dictionar[cheie] *= valoare
        print(f"Inmultire cu {valoare}, Dictionar: {dictionar}")
        semafor.release()


if __name__ == '__main__':
    dictionar = {'a': 20 ,'b':40 , 'c':50}
    valoare = 2
    add = adunare(dictionar, valoare)
    sub = scandere(dictionar,valoare)
    mul = inmultire(dictionar,valoare)
    t1 = threading.Thread(target=add.execute, args=(dictionar,valoare))
    t2 = threading.Thread(target=sub.execute, args=(dictionar, valoare))
    t3 = threading.Thread(target=mul.execute, args=(dictionar, valoare))
    t1.start()
    t2.start()
    t3.start()
    t1.join()
    t2.join()
    t3.join()

