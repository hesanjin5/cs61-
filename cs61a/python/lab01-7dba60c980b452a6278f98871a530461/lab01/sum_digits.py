def sum_digits(y):
    """
    Sum all the digits of y.

    >>> sum_digits(4224)
    12
    >>> sum_digits(1234567890)
    45
    """
    total = 0
    while y > 0:
        total, y = total + y % 10, y // 10
    return total