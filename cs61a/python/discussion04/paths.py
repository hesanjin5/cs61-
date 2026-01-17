def paths(m,n):
    if m==0 and n==0:
        return 1
    if m==0:
        return paths(m,n-1)
    if n==0:
        return paths(m-1,n)
    return paths(m-1,n)+paths(m,n-1)
print(paths(4,6)) 
print(paths(1,157)) # 输出 6