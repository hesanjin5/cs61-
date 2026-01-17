class VendingMachine:
    """A vending machine that vends some product for some price."""

    def __init__(self, product, price):
        self.product = product
        self.price = price
        self.stock = 0
        self.balance = 0

    def vend(self):
        if self.stock == 0:
            return f'Nothing left to vend. Please restock.'
        elif self.balance < self.price:
            return f'Please add ${self.price - self.balance} more funds.'
        change = self.balance - self.price
        self.stock -= 1
        self.balance = 0
        if change:
            return f'Here is your {self.product} and ${change} change.'
        else:
            return f'Here is your {self.product}.'

    def add_funds(self, amount):
        if self.stock == 0:
            return f'Nothing left to vend. Please restock. Here is your ${amount}.'
        self.balance += amount
        return f'Current balance: ${self.balance}'

    def restock(self, amount):
        self.stock += amount
        return f'Current {self.product} stock: {self.stock}'
