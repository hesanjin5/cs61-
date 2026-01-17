def next_smaller_coin(n):
    if n == 25:
        return 10
    elif n == 10:
        return 5
    elif n == 5:
        return 1
    else:
        return None
       
def count_coins(total):
    c = 25
    n = 1
    def helper(total,c,n):
        if total-c*n<0 :
             return helper(total, next_smaller_coin(c), 1)
        elif total-c*n == 0 :
            if c == 1:
                return 1
            else:
                return helper(total, next_smaller_coin(c), 1)+1
        elif total-c*(n+1) <0 :
            if c == 1:
                return 0
            else:
                return helper(total, next_smaller_coin(c), 1)
        else:
            return helper(total, c, n+1)+helper(total, next_smaller_coin(c), 1)
        
    return helper(total,c,n)
def next_smaller_coin(n):
    if n == 25:
        return 10
    elif n == 10:
        return 5
    elif n == 5:
        return 1
    else:
        return None

def count_coins(total):
    def helper(total, c):
        if total == 0:
            return 1  # 找到一种组合
        if total < 0 or c is None:
            return 0  # 无法组合
        # 使用当前硬币和不使用当前硬币的两种情况
        return helper(total - c, c) + helper(total, next_smaller_coin(c))
    
    return helper(total, 25)