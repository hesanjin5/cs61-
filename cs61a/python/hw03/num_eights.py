def num_eights(n):
    if n < 10:
        if n == 8:
            return 1
        else:
            return 0
    else:
        return num_eights(n // 10) + num_eights(n % 10)
print(num_eights(88888888))  # Should print 8