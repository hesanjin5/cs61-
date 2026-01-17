def count_occurrences(t,n,x):
    count = 0
    for i in range(n):
        if next(t) == x:
            count += 1
    return count