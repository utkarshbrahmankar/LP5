import socket, time, random
from datetime import datetime

HOST = input("Enter server IP: ")
PORT = 9999

# Create client socket (Slave node)
c = socket.socket()
c.connect((HOST, PORT))

while True:
    # Simulate clock drift (different clocks)
    local_time = time.time() + random.uniform(-5, 5)

    # STEP 2: Send local time + send timestamp
    c.send(str(local_time).encode())

    # STEP 3: Receive OFFSET from master
    offset = float(c.recv(1024).decode())

    # STEP 4: Adjust local clock
    adjusted_time = local_time + offset

    print("\nClient Local Time:", datetime.fromtimestamp(local_time).strftime('%H:%M:%S'))
    print("Adjusted Time:", datetime.fromtimestamp(adjusted_time).strftime('%H:%M:%S'))

    time.sleep(5)
