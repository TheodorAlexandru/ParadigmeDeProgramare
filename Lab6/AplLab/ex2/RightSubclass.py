from BaseClass import BaseClass

class RightSubclass(BaseClass):
    num_right_calls = 0

    def call_me(self, caller):
        print("Apel metoda din RightSubclass, caller=", caller)
        super().call_me("RightSubclass")
        self.num_right_calls += 1