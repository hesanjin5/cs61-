def close(s,k):
    sum=0
    for i in  s:
        if abs(i-k)<=k:
            sum+=1
    return sum