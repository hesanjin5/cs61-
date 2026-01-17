def failling(n,k):
    r=1
    while k>0:
        k=k-1
        r=r*n
        n=n-1
    return r
