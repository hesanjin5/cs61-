def make_onion(f,g):
    def h(x,y,limit):
         if limit<0:
              return False
         elif f(x)==y or g(x)==y:
              return True
         else:
              return h(f(x),y,limit-1) or h(g(x),y,limit-1)
    return h