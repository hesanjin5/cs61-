def buy(required_fruits,prices,total_amout):
    price = [0]*len(required_fruits)
    for count in range(len(required_fruits)):
        price[count] = prices[required_fruits[count]]
    free= total_amout - sum(price)
    if free < 0:
        return "Not enough money"
    def helper(free,price,list,tracker=-1):
        if free == 0:
            list[tracker] += 1
            return list
        if free < 0:
            return 0
        if tracker != -1:
          list[tracker] += 1
        
        for p in len(price):
            helper(free - price(p-1),price,list,p)
    result = helper(free,price,[1]*len(price))
    return {d:p for p in result for d in required_fruits}