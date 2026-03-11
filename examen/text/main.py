from functools import reduce
olista= ['Python', 'Hater']
def fun(x):
    numere = [1,2,3]
    return reduce(lambda x,y: x+y, numere)
if __name__ == '__main__':
    print(fun(olista))

