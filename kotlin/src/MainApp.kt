import org.w3c.dom.*
import org.w3c.dom.events.KeyboardEvent

/**
 * Data class para representar uma Tarefa
 */
data class Task(
    val id: Int,
    val description: String,
    var completed: Boolean = false
)

/**
 * Classe principal da aplicação To-Do List
 */
class TodoApp {
    private val tasks = mutableListOf<Task>()
    private var nextId = 1

    private lateinit var taskInput: HTMLInputElement
    private lateinit var addBtn: HTMLButtonElement
    private lateinit var taskList: HTMLUListElement
    private lateinit var emptyMessage: Element
    private lateinit var pendingCountSpan: Element
    private lateinit var totalCountSpan: Element

    init {
        initializeElements()
        attachEventListeners()
        loadTasks()
        render()
    }

    /**
     * Obter elementos do DOM
     */
    private fun initializeElements() {
        taskInput = document.getElementById("taskInput") as HTMLInputElement
        addBtn = document.getElementById("addBtn") as HTMLButtonElement
        taskList = document.getElementById("taskList") as HTMLUListElement
        emptyMessage = document.getElementById("emptyMessage")!!
        pendingCountSpan = document.querySelector("#pendingCount span")!!
        totalCountSpan = document.querySelector("#totalCount span")!!
    }

    /**
     * Vincular eventos aos elementos
     */
    private fun attachEventListeners() {
        addBtn.onclick = { addTask() }

        taskInput.onkeypress = { e: dynamic ->
            val event = e as KeyboardEvent
            if (event.key == "Enter") {
                addTask()
            }
        }
    }

    /**
     * Adicionar nova tarefa
     */
    private fun addTask(): dynamic {
        val description = taskInput.value.trim()

        if (description.isEmpty()) {
            window.alert("Por favor, digite uma descrição da tarefa!")
            return null
        }

        val newTask = Task(
            id = nextId++,
            description = description,
            completed = false
        )

        tasks.add(newTask)
        taskInput.value = ""
        saveTasks()
        render()
        return null
    }

    /**
     * Marcar tarefa como concluída ou não
     */
    private fun toggleTask(id: Int): Unit {
        val task = tasks.find { it.id == id }
        if (task != null) {
            task.completed = !task.completed
            saveTasks()
            render()
        }
    }

    /**
     * Remover tarefa
     */
    private fun removeTask(id: Int): Unit {
        tasks.removeAll { it.id == id }
        saveTasks()
        render()
    }

    /**
     * Atualizar valores dos contadores
     */
    private fun updateCounter(): Unit {
        val pending = tasks.count { !it.completed }
        val total = tasks.size

        pendingCountSpan.textContent = pending.toString()
        totalCountSpan.textContent = total.toString()
    }

    /**
     * Renderizar a lista de tarefas
     */
    private fun render(): Unit {
        // Limpar lista
        taskList.innerHTML = ""

        // Mostrar ou esconder mensagem vazia
        if (tasks.isEmpty()) {
            emptyMessage.classList.remove("hidden")
        } else {
            emptyMessage.classList.add("hidden")
        }

        // Renderizar cada tarefa
        tasks.forEach { task ->
            val li = document.createElement("li") as HTMLElement
            li.className = "task-item" + if (task.completed) " completed" else ""

            // Checkbox
            val checkbox = document.createElement("input") as HTMLInputElement
            checkbox.type = "checkbox"
            checkbox.className = "task-checkbox"
            checkbox.checked = task.completed
            checkbox.onchange = { toggleTask(task.id) }

            // Texto da tarefa
            val span = document.createElement("span") as HTMLElement
            span.className = "task-text"
            span.textContent = task.description

            // Botão de remover
            val removeBtn = document.createElement("button") as HTMLButtonElement
            removeBtn.className = "btn-remove"
            removeBtn.textContent = "Remover"
            removeBtn.onclick = { removeTask(task.id) }

            li.appendChild(checkbox)
            li.appendChild(span)
            li.appendChild(removeBtn)
            taskList.appendChild(li)
        }

        // Atualizar contador
        updateCounter()
    }

    /**
     * Salvar tarefas no localStorage
     */
    private fun saveTasks(): Unit {
        val tasksJson = JSON.stringify(tasks.map { task ->
            js("{}")
                .apply {
                    this.id = task.id
                    this.description = task.description
                    this.completed = task.completed
                }
        }.toTypedArray())

        window.localStorage.setItem("tasks", tasksJson)
        window.localStorage.setItem("nextId", nextId.toString())
    }

    /**
     * Carregar tarefas do localStorage
     */
    private fun loadTasks(): Unit {
        val savedTasks = window.localStorage.getItem("tasks")
        val savedNextId = window.localStorage.getItem("nextId")

        if (!savedTasks.isNullOrEmpty()) {
            try {
                val tasksArray = JSON.parse<Array<Any>>(savedTasks)
                tasksArray.forEach { item ->
                    val obj = item as? JsObject
                    if (obj != null) {
                        val task = Task(
                            id = (obj.id as? Number)?.toInt() ?: 0,
                            description = obj.description?.toString() ?: "",
                            completed = obj.completed?.toString().toBoolean()
                        )
                        tasks.add(task)
                    }
                }
            } catch (e: Exception) {
                console.log("Erro ao carregar tarefas: $e")
            }
        }

        if (!savedNextId.isNullOrEmpty()) {
            nextId = savedNextId.toIntOrNull() ?: 1
        }
    }
}

/**
 * Função main - inicializar quando o documento carregar
 */
fun main() {
    window.onload = {
        TodoApp()
    }
}
