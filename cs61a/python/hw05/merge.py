def merge(a,b):
    if next(a)<next(b):
        yield from a
    elif next(a)>next(b):
        yield from b    
    else:
        yield from a
        yield from b