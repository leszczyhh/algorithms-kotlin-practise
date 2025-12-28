package com.example.zabawacwiczenia

fun gameOfLife(board: Array<IntArray>) {

    val m: Int = board.size
    val n: Int = board[0].size

    val newTable = Array(m) { IntArray(n) }

    for (row in 0 until m) {

        for (col in 0 until n) {
            var liveNeighbors = 0

            for (dr in -1..1) {
                for (dc in -1..1) {
                    if (dr == 0 && dc == 0) {
                        continue
                    }
                    val newRow = row + dr
                    val newCol = col + dc
                    if (newRow in 0 until m && newCol in 0 until n) {
                        if (board[newRow][newCol] == 1) {
                            liveNeighbors++
                        }
                    }
                }
            }
            when {
                board[row][col] == 1 && liveNeighbors < 2 -> {
                    newTable[row][col] = 0
                }

                board[row][col] == 1 && liveNeighbors == 2 -> {
                    newTable[row][col] = 1
                }

                board[row][col] == 1 && liveNeighbors == 3 -> {
                    newTable[row][col] = 1
                }

                board[row][col] == 1 && liveNeighbors > 3 -> {
                    newTable[row][col] = 0
                }

                board[row][col] == 0 && liveNeighbors == 3 -> {
                    newTable[row][col] = 1
                }
            }
        }
    }
    for (i in 0 until m) {
        for (j in 0 until n) {
            board[i][j] = newTable[i][j]
        }
    }
}

