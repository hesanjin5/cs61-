
def digit_abs(n):
    if n<10:
        return 0
    elif n<100:
        return abs(n//10-n%10)
    else:
        return digit_abs((n-n%10)//10)+digit_abs(n%100)
print(digit_abs(72153))