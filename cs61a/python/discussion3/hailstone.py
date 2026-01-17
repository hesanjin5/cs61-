def hailstone(n):
    """Print out the hailstone sequence starting at n, 
    and return the number of elements in the sequence.
    >>> a = hailstone(10)
    10
    5
    16
    8
    4
    2
    1
    >>> a
    7
    >>> b = hailstone(1)
    1
    >>> b
    1
    """
    print(n)
    if n % 2 == 0:
        return even(n)
    else:
        return odd(n)

def even(n):
    print(n // 2)
    if (n/2)%2 == 0:
        return even(n//2)
    else:
        return odd(n//2)

def odd(n):
    if n == 1:
        return 1
    print(3*n + 1)
    if (3*n + 1)%2 == 0:
        return even(3*n + 1)
    else:    
        return odd(3*n + 1)
a = hailstone(80)