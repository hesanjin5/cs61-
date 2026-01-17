def wipe(n):
    if n <10:
        print(n)
    else:
        print(n%10)
        wipe(n//10)
        print(n%10)
wipe(123467)