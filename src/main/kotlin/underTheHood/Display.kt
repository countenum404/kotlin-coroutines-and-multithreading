package org.example.underTheHood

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
            loadData()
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

    private fun loadData(step: Int = 0, data: Any? = null) {
        when (step) {
            0 -> {
                loadButton.isEnabled = false
                infoArea.text = "Loading book information...\n"
                loadBook { loadData(1, it) }
            }
            1 -> {
                data as Book
                infoArea.append("Book: ${data.title}\nYear: ${data.year}\nGenre: ${data.genre}\n")
                infoArea.append("Loading author information...\n")
                loadAuthor(data) { loadData(2, it) }
            }
            2 -> {
                data as Author
                infoArea.append("Author: ${data.name}\n Bio: ${data.bio}\n")
                loadButton.isEnabled = true
            }
        }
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