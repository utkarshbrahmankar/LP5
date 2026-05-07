import socket, time
from datetime import datetime

HOST, PORT = '', 9999   # Server will listen on all network interfaces on port 9999

# Create socket (Master node in Berkeley Algorithm)
s = socket.socket()

# Bind socket to IP and port
s.bind((HOST, PORT))

# Start listening for incoming client (slave) connections
s.listen(10)

# Number of clients (slave nodes) to connect
num = int(input("Enter number of clients: "))

clients = []

# Accept connections from all clients
for _ in range(num):
    conn, addr = s.accept()   # Accept client connection
    print(f"Connected to {addr}")
    clients.append(conn)      # Store client socket

# Infinite loop → Server acts as TIME DAEMON (continuous synchronization)
while True:
    times = []   # List to store all client times

    # STEP 1: Receive time from all clients
    for c in clients:
        t = float(c.recv(1024).decode())  # Receive time sent by client
        times.append(t)                   # Store client time

    # STEP 2: Get server's own current time (Master clock)
    server_time = time.time()

    # STEP 3: Compute average time (Berkeley Algorithm core step)
    # Includes both client times and server time
    avg = (sum(times) + server_time) / (len(times) + 1)

    # Display all times (for understanding/demo)
    print("\n--- Synchronization Round ---")
    for i, t in enumerate(times):
        print(f"Client {i+1} Time:", datetime.fromtimestamp(t).strftime('%H:%M:%S'))

    print("Server Time:", datetime.fromtimestamp(server_time).strftime('%H:%M:%S'))
    print("Average Time:", datetime.fromtimestamp(avg).strftime('%H:%M:%S'))

    # STEP 4: Send OFFSET (difference) to each client
    # Berkeley sends adjustment, NOT absolute time
    for i, c in enumerate(clients):
        offset = avg - times[i]    # Calculate how much client should adjust
        c.send(str(offset).encode())

    # STEP 5: IMPORTANT FIX → Server adjusts its own clock
    # This makes implementation complete Berkeley Algorithm
    server_time = avg

    print("Adjusted Server Time:", datetime.fromtimestamp(server_time).strftime('%H:%M:%S'))
    print("\n")

    time.sleep(5)   # Wait before next synchronization round