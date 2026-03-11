class Contact:
    def __init__(self,name,email):
        self.name=name
        self.email=email

    def __repr__(self):
        return "Contact({}, {})".format(self.name, self.email)

