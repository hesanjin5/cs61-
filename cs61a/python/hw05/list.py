def hailstone_sequence(n):
    """
    生成一个冰雹序列。

    参数:
        n: 序列的起始正整数。

    产生:
        序列中的每个数字。
    """
    while n > 1:
        yield n
        if n % 2 == 0:
            n = n // 2
        else:
            n = 3 * n + 1
    yield 1

# 从 10 开始创建冰雹序列的生成器
hail = hailstone_sequence(10)

# 打印序列中的前10个值
for _ in range(10):
    try:
        print(next(hail))
    except StopIteration:
        print("序列结束")
        break