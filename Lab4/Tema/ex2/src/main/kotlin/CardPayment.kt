class CardPayment (
    private var bankAccount: BankAccount,
        ) : PaymentMethod
{
    override fun pay(fee: Double): Boolean
    {
    return bankAccount.updateAmount(fee)
    }

    override fun toString(): String
    {
        return "\nAvailable amount: "+bankAccount.getAvailableAmount()+
                "\n\tCARD PAYMENT"
    }
}