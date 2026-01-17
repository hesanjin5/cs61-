def insert(s,before,after):
    if before ==after:
        return s
    return s.replace(before, before + after)