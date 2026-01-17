def Repeated(t,k):
    if k <= 0:
        return 0
    def helper(t, k, count,emp=None):
        empp=next(t)
        if empp==emp:
            count+=1
            if count==k:
                return emp
        else:
            emp=empp
            count=1
            if count==k:
                return emp
        return helper(t, k, count,emp)
    return helper(t, k, 0)
    