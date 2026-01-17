def cumulative_mul(t):
    for b in t.branches:
        cumulative_mul(b)  # 先处理子树
        t.label *= b.label  # 再乘上子树的累积标签
