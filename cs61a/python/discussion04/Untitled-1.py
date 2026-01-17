def squares(s):
    from math import sqrt
    returnlist = []
    for i in s:
        if sqrt(i) == round(sqrt(i)):  # 检查平方根是否为整数
            returnlist.append(int(sqrt(i)))  # 添加整数平方根到列表
    return returnlist