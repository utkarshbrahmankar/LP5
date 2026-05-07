import socket,time
from datetime import datetime;

HOST,PORT='',9999
s=socket.socket()
s.bind((HOST,PORT))
s.listen(10)

num=int(input("Enter number of processes"))
clients=[]
for _ in range(num):
    conn,addr=s.accept()
    print(f"Connected to {addr}")
    clients.append(conn)

while True:
    times=[]
    for c in clients:
        t=float(c.recv(1024).decode())
        times.append(t)
    
    server_time=time.time()
    avg=(sum(times)+server_time)/(len(times)+1)

    print("---------Synchronization Round------")
    for i,t in enumerate(times):
        print(f"Clien {i+1} Time :",datetime.fromtimestamp(t).strftime('%H:%M:%S'))

    print(f"Server time :",datetime.fromtimestamp(server_time).strftime('%H:%M:%S'))
    print(f"Average time :",datetime.fromtimestamp(avg).strftime('%H:%M:%S'))

    for i,c in enumerate(clients):
        offset=avg-times[i]
        c.send(str(offset).encode())

    server_time = avg

    print("Adjusted Server Time:", datetime.fromtimestamp(server_time).strftime('%H:%M:%S'))
    print("\n")

    time.sleep(5)