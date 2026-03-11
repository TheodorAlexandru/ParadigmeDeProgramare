
import numpy as np
from matplotlib.backends.backend_tkagg import FigureCanvasTkAgg
from matplotlib.figure import Figure


n0=20
S=[]
for i in range(0,n0):
    a = n0 + sum(i)
    if a < 50:
        S.append(a)
    else:
        break
print(S)
