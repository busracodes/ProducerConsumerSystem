# ProducerConsumerSystem
Java console Producer-Consumer system with semaphores and an ASCII terminal dashboard. (COME 361 term project)


# Producer–Consumer (Java)

A console implementation of the classic Producer–Consumer problem using semaphores, with a live ASCII dashboard in the terminal. Made for our Operating Systems course project.

## How it works

- A **Producer** thread creates items and puts them into a shared bounded buffer.
- A **Consumer** thread takes items out of the buffer.
- Synchronization uses three semaphores inside `SharedBuffer.java` (with capacity > 0 validation and `finally` lock releases):
  - `emptySlots`: counts free slots (starts at the buffer capacity)
  - `fullSlots`: counts filled slots (starts at 0)
  - `mutex`: makes sure only one thread touches the buffer at a time
- The ASCII dashboard prints the buffer state after every produce/consume action.

**Default settings:** buffer capacity = 5, total items = 10.

## Project structure

```
ProducerConsumerSystem/
├── SharedBuffer.java   # bounded buffer + semaphores
├── Producer.java       # producer thread
├── Consumer.java       # consumer thread
├── Dashboard.java      # an ASCII dashboard to follow operations from consumer, producer and also shows the state of the buffer
├── Main.java           # creates the buffer, starts the threads
└── README.md
```

## Requirements

- JDK 11 or newer (check with `java -version` and `javac -version`)

## Dashboard

`Dashboard.java` shows a live ASCII view of the system in the terminal. It updates every time the producer or consumer does something.

It shows:
- **Buffer:** bar with current size/capacity, plus `FULL` or `EMPTY` when needed
- **Producer / Consumer:** current status (producing, waiting, processing, done) and a progress bar
- **Recent events:** last 6 actions, with the thread names

All prints go through `synchronized` methods, so lines never come out of order.

Run it in a real terminal (cmd, PowerShell, Terminal) to get the live refresh. In an IDE console it prints a new block on each update instead.

```
==============================================
        PRODUCER - CONSUMER DASHBOARD
==============================================
 BUFFER    [###--] 3/5
----------------------------------------------
 PRODUCER  PRODUCING item 7
   progress [==============      ] 7/10
----------------------------------------------
 CONSUMER  PROCESSING item 4
   progress [========            ] 4/10
----------------------------------------------
 RECENT EVENTS
   Producer produced item 6
   Consumer consumed item 4
==============================================
```


## Compile

From the parent folder containing `ProducerConsumerSystem`:

```bash
javac ProducerConsumerSystem/*.java
```

## Run

```bash
java ProducerConsumerSystem.Main
```

You should see the dashboard update as items are produced and consumed, and the program exits once all 10 items have been consumed.

## Team

| Member | Module |
|--------|----------------|
| Büşra | `Producer.java, Dashboard.java` |
| Yalda | `Consumer.java` |
| Yağmur | `SharedBuffer.java`|
| All  | `Main.java` |

## Course

Operating Systems, Doğuş University
