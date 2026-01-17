def suqares(s):
    from math import sqrt
    tracker=0
    returnlist=[]
    for i in s:
        if sqrt(s[i])==round(sqrt(s[i])):
            returnlist[tracker]=sqrt(s[i])
            tracker+=1
    return returnlist