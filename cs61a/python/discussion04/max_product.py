def max_product(s):
    if not s:
        return 1  # 空列表的乘积为1
    if len(s) == 1:
        return s[0] 
    first, second = 0, 0
    first = s[0]*max_product(s[2:])
    second = max_product(s[1:])
    return max(first, second)
print(max_product([10, 3, 1, 9, 2]))
def max_product(s):
    # 递归终止条件：空列表或单个元素
    if not s:
        return 1  # 空列表的乘积为1
    if len(s) == 1:
        return s[0]  # 单个元素的乘积就是它本身

    # 选择第一个元素并跳过下一个
    first = s[0] * max_product(s[2:])
    # 不选择第一个元素
    second = max_product(s[1:])
    
    # 返回两种选择的最大值
    return max(first, second)