def duplicate_link(s,val):
    """在链表 s 中每个等于 val 的元素后面都添加一个新的 val 元素。
    >>> s = Link(1, Link(2, Link(3)))
    >>> duplicate_link(s, 2)
    >>> s
    Link(1, Link(2, Link(2, Link(3))))
    >>> s = Link(1, Link(2, Link(3, Link(2, Link(4)))))
    >>> duplicate_link(s, 2)
    >>> s
    Link(1, Link(2, Link(2, Link(3, Link(2, Link(2, Link(4))))))
    """
    "*** YOUR CODE HERE ***"
    if s is Link.empty:
        return
    if s.first == val:
        s.rest = Link(val, s.rest)
        duplicate_link(s.rest.rest, val)
    else:
        duplicate_link(s.rest, val)