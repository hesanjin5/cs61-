square = lambda x: x * x
def make_repeater(f,n):
    def repeat(s):
        total = s
        for i in range(1,n+1):
         total = f(total) 
        return total
    return repeat