from operator import add, mul

square = lambda x: x * x

identity = lambda x: x

triple = lambda x: 3 * x

increment = lambda x: x + 1
def product(n,term):
    total=1
    for i in range(1,n+1):
        total=total*term(i)
    return total
print(product(3,identity))
print(product(5,square))
print(product(3,triple))
def accumulate(fuse,start,n,term):
    total=start
    for i in range(1,n+1):
        total=fuse(total,term(i))
    return total

a = accumulate(add, 11, 3, square) 
print(a)
def product_temp(n,term):
    return accumulate(mul,1,n,term)
print(product_temp(3,identity))
print(product_temp(5,square))
print(product_temp(3,triple))