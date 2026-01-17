def double_eight(n):
    if n%100==88:
        return True
    elif(n<10):
        return False
    else:
        return double_eight(n//10)