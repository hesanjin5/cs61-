    def time_to_retire(self, amount):
        """返回账户余额增长到 amount 所需的年数。"""
        assert self.balance > 0 and amount > 0 and self.interest > 0
        "*** 在此处编写你的代码 ***"
        years = 0
        current_balance = self.balance
        while current_balance < amount:
            current_balance += current_balance * self.interest
            years += 1
        return years