def composite_identity(f, g):
    def h(x):
        if f(g(x)) == g(f(x)):
            return True
        else: return False
    return h
add_one = lambda x: x + 1        # 将 x 加一
square = lambda x: x**2          # 对 x 求平方 [返回 x^2]
b1 = composite_identity(square, add_one)
b1(0)
b1(4)                            # (0 + 1) ** 2 == 0 ** 2 + 1
