package org.example.callback

import org.example.entities.Author
import org.example.entities.Book
import java.awt.BorderLayout
import java.awt.Dimension
import java.awt.event.WindowAdapter
import java.awt.event.WindowEvent
import javax.swing.*
import kotlin.concurrent.thread
import kotlin.system.exitProcess


object Display {
    private const val WIDTH = 400
    private const val HEIGHT = 300

    private val infoArea = JTextArea().apply {
        isEditable = false
        caret.isVisible = false
        isFocusable = false
    }

    private val loadButton = JButton("Load Book").apply {
        addActionListener {
            isEnabled = false

            loadBook { book ->
                infoArea.text = "Loading book information...\n"
                infoArea.append("Book: ${book.title}\nYear: ${book.year}\nGenre: ${book.genre}\n")
                loadAuthor(book) {author ->
                    infoArea.append("Loading author information...\n")
                    infoArea.append("Author: ${author.name}\n Bio: ${author.bio}\n")
                }
            }


            isEnabled = true
        }
    }

    private val timerLabel = JLabel("Time: 00:00")
    private val topPanel = JPanel(BorderLayout()).apply {
        add(timerLabel, BorderLayout.WEST)
        add(loadButton, BorderLayout.EAST)
    }

    private val mainFrame = JFrame("Book and Author info").apply {
        layout = BorderLayout()
        add(topPanel, BorderLayout.NORTH)
        add(JScrollPane(infoArea), BorderLayout.CENTER)
        size = Dimension(WIDTH, HEIGHT)
        isResizable = false

        addWindowListener(
            object : WindowAdapter() {
                override fun windowClosing(e: WindowEvent?) {
                    exitProcess(0)
                }
            }
        )
    }

    private fun startTimer() {
        var totalSeconds = 0
        while (true) {
            val minutes = totalSeconds / 60
            val seconds = totalSeconds % 60
            timerLabel.text = String.format("Time: %02d:%02d", minutes, seconds)
            Thread.sleep(1000)
            totalSeconds++
        }
    }

    fun show() {
        mainFrame.isVisible = true
        startTimer()
    }

    private fun loadAuthor(book: Book, callback: (Author) -> Unit) {
        thread {
            Thread.sleep(3000)
            val author = Author("George Orwell", "British writer and journalist")
            callback(author)
        }
    }

    private fun loadBook(callback: (Book) -> Unit) {
        thread {
            Thread.sleep(3000)
            val book = Book("1984", 1984, "Dystopia")
            callback(book)
        }
    }
}