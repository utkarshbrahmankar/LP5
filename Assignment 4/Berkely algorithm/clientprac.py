import socket,time,random
from datetime import datetime

HOST=input("Enter Host IP")
PORT=9999
c=socket.socket()
c.connect((HOST, PORT))

while True:
    local_time=time.time()+ random.uniform(-5,5)
    c.send(str(local_time).encode())
    offset=float(c.recv(1024).decode())
    adjusted_time=local_time+offset
    print(f"Client local time :",datetime.fromtimestamp(local_time).strftime("%H:%M:%S"))
    print(f"Client adjusted time :",datetime.fromtimestamp(adjusted_time).strftime("%H:%M:%S"))

    time.sleep(5)