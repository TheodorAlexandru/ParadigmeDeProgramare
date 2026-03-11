from Contact import Contact
from Agenda import Agenda
from ContactList import ContactList
from Friend import Friend

if __name__ == '__main__':
    agenda=Agenda()
    contact1=Contact("Theodor Alexandru","theodor.talmaciu@gmail.com")
    contact2=Contact("Monica Stefania","monicastefania@gmail.com")
    contact3=Contact("Macovei Paul","pauliulian@gmail.com")
    agenda.add_contact(contact1)
    agenda.add_contact(contact2)
    agenda.add_contact(contact3)
    agenda.print_agenda()

    print(Agenda.all_contacts.search("salut"))
    friend=Friend("Theo","Salut@gmail.com","0743214568")
    print(friend)


