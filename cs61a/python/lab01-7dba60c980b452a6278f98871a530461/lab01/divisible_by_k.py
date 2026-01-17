def divisible_by_k(n, k):
    c=0
    while n >0:
        if n%k==0:
            print(n)
            c+=1
            n=n-1
        else:
            n=n-1
    return c
divisible_by_k(10,2)