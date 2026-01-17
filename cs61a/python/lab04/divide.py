def divide(q1,d1):
    return {d:[q for q in q1 if len(q) == d] for d in d1}
print(divide(["apple", "bat", "banana", "cat", "dog"], [3, 5, 6]))