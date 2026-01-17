def sevens(n, k):
    """Return the (clockwise) position of who says n among k players.

    >>> sevens(2, 5)
    2
    >>> sevens(6, 5)
    1
    >>> sevens(7, 5)
    2
    >>> sevens(8, 5)
    1
    >>> sevens(9, 5)
    5
    >>> sevens(18, 5)
    2
    """
    def f(i, who, direction):
        if i == n:
            print(f"Player {who} says {i}")
            return who
        print(f"Player {who} says {i}")
        if has_seven(i):
            direction = -direction
        next_who = (who - 1 + direction) % k + 1
        return f(i + 1, next_who, direction)

    return f(1, 1, 1)

def has_seven(n):
    return '7' in str(n) or n % 7 == 0

# Example calls
sevens(18, 5)
sevens(2, 5)