def interleaved_sum(n, odd_func,even_func):
    tracker = 1
    def helper(k,n,tracker):
        if k > n:
            return 0
        elif tracker ==1:
            tracker = 0
            return odd_func(k) + helper(k+1,n,tracker) 
        else:
            tracker = 1
            return even_func(k) + helper(k+1,n,tracker)
    return helper(1,n,tracker)
identity = lambda x: x
square = lambda x: x * x
triple = lambda x: x * 3
print(interleaved_sum(5, identity, square))
        
