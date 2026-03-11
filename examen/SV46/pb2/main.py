from  abc import ABC, abstractmethod

class ErrorHandlerStrategy(ABC):
    @abstractmethod
    def handle(self, message):
        pass

class Warning(ErrorHandlerStrategy):
    def handle(self, message):
        f = open("warnings.txt", "w")
        f.write("Warning: "+message)

class Error(ErrorHandlerStrategy):
    def handle(self, message):
        f = open("errors.txt", "w")
        f.write("Error: "+message)
        print(f"Error: {message}")

class CriticalError(ErrorHandlerStrategy):
    def handle(self, message):
        f = open("critical.txt", "w")
        f.write("Critical error: "+message)

def getError(type) -> ErrorHandlerStrategy:
    if type == 2:
        return Warning()
    elif type == 1:
        return Error()
    elif type == 0:
        return CriticalError()
    else:
        return None

class ErrorContext:
    def __init__(self):
        self.strategy = None

    def set_strategy(self, strategy: ErrorHandlerStrategy):
        self.strategy=strategy

    def handle_error(self, message):
        if self.strategy:
            self.strategy.handle(message)

if __name__ == '__main__':
    context = ErrorContext()
    context.set_strategy(getError(2))
    context.handle_error("Ai uitat sa faci identarea")