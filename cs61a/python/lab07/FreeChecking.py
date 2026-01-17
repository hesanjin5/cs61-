class FreeChecking(Account):
    """一种银行账户，取款会收取费用，但前两次免费！
    >>> ch = FreeChecking('Jack')
    >>> ch.balance = 20
    >>> ch.withdraw(100)  # 第一次是免费的。即使取款不成功，仍然算作一次免费取款机会
    'Insufficient funds'
    >>> ch.withdraw(3)    # 第二次取款也是免费的
    17
    >>> ch.balance
    17
    >>> ch.withdraw(3)    # 好的，两次免费取款次数已经用完，因为 free_withdrawals 的值为 2
    13
    >>> ch.withdraw(3)
    9
    >>> ch2 = FreeChecking('John')
    >>> ch2.balance = 10
    >>> ch2.withdraw(3) # 免手续费
    7
    >>> ch.withdraw(3)  # ch 仍然会收取手续费
    5
    >>> ch.withdraw(5)  # 余额不足，无法支付手续费和取款金额
    'Insufficient funds'
    """
    withdraw_fee = 1
    free_withdrawals = 2

    "*** YOUR CODE HERE ***"
    def withdraw(self, amount):
        if self.free_withdrawals > 0:
            self.free_withdrawals -= 1
            return super().withdraw(amount)
        else:
            return super().withdraw(amount + self.withdraw_fee)