import asyncio

async def suma(n):
    sum = 0
    for i in range (0,n+1):
        sum +=i
    await asyncio.sleep(n/10)
    print(f"Suma pentru {n} este: {sum}")


async def main():
    coroutines = []
    v = [4, 7, 10, 14]
    for value in v:
        coroutines.append(suma(value))
    await asyncio.gather(*coroutines)

if __name__ == '__main__':
    asyncio.run(main())