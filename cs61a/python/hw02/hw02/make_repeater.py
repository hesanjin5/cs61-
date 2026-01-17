square = lambda x: x * x
def make_repeater(f,n):
    def repeat(s):
        for i in range(1,n+1):
            s = f(s)
        return s
    return repeat

print(make_repeater(square,3)(5))
def make_repeater1(f,n,s):
    for i in range(1,n+1):
        s = f(s)
        print(s)
    return s
