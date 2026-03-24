import 'dart:html';
import 'dart:convert';

/// Classe para representar uma Tarefa
class Task {
  final int id;
  final String description;
  bool completed;

  Task({
    required this.id,
    required this.description,
    this.completed = false,
  });

  /// Converter Task para JSON
  Map<String, dynamic> toJson() {
    return {
      'id': id,
      'description': description,
      'completed': completed,
    };
  }

  /// Criar Task a partir de JSON
  factory Task.fromJson(Map<String, dynamic> json) {
    return Task(
      id: json['id'] as int,
      description: json['description'] as String,
      completed: json['completed'] as bool? ?? false,
    );
  }
}

/// Classe principal da aplicação To-Do List
class TodoApp {
  final List<Task> tasks = [];
  int nextId = 1;

  late InputElement taskInput;
  late ButtonElement addBtn;
  late UListElement taskList;
  late Element emptyMessage;
  late Element pendingCountSpan;
  late Element totalCountSpan;

  /// Inicializar a aplicação
  TodoApp() {
    _initializeElements();
    _attachEventListeners();
    _loadTasks();
    _render();
  }

  /// Obter elementos do DOM
  void _initializeElements() {
    taskInput = document.getElementById('taskInput') as InputElement;
    addBtn = document.getElementById('addBtn') as ButtonElement;
    taskList = document.getElementById('taskList') as UListElement;
    emptyMessage = document.getElementById('emptyMessage')!;
    pendingCountSpan = document.querySelector('#pendingCount span')!;
    totalCountSpan = document.querySelector('#totalCount span')!;
  }

  /// Vincular eventos aos elementos
  void _attachEventListeners() {
    addBtn.onClick.listen((_) => _addTask());

    taskInput.onKeyPress.listen((KeyboardEvent e) {
      if (e.keyCode == KeyCode.ENTER) {
        _addTask();
      }
    });
  }

  /// Adicionar nova tarefa
  void _addTask() {
    final description = taskInput.value?.trim() ?? '';

    if (description.isEmpty) {
      window.alert('Por favor, digite uma descrição da tarefa!');
      return;
    }

    final newTask = Task(
      id: nextId++,
      description: description,
    );

    tasks.add(newTask);
    taskInput.value = '';
    _saveTasks();
    _render();
  }

  /// Marcar tarefa como concluída/não concluída
  void _toggleTask(int id) {
    final taskIndex = tasks.indexWhere((t) => t.id == id);
    if (taskIndex != -1) {
      tasks[taskIndex].completed = !tasks[taskIndex].completed;
      _saveTasks();
      _render();
    }
  }

  /// Remover tarefa
  void _removeTask(int id) {
    tasks.removeWhere((t) => t.id == id);
    _saveTasks();
    _render();
  }

  /// Atualizar valores dos contadores
  void _updateCounter() {
    final pending = tasks.where((t) => !t.completed).length;
    final total = tasks.length;

    pendingCountSpan.text = pending.toString();
    totalCountSpan.text = total.toString();
  }

  /// Renderizar a lista de tarefas
  void _render() {
    // Limpar lista
    taskList.children.clear();

    // Mostrar ou esconder mensagem vazia
    if (tasks.isEmpty) {
      emptyMessage.classes.remove('hidden');
    } else {
      emptyMessage.classes.add('hidden');
    }

    // Renderizar cada tarefa
    for (final task in tasks) {
      final li = LIElement()..className = 'task-item${task.completed ? ' completed' : ''}';

      // Checkbox
      final checkbox = InputElement(type: 'checkbox')
        ..className = 'task-checkbox'
        ..checked = task.completed
        ..onChange.listen((_) => _toggleTask(task.id));

      // Texto da tarefa
      final span = SpanElement()
        ..className = 'task-text'
        ..text = task.description;

      // Botão de remover
      final removeBtn = ButtonElement()
        ..className = 'btn-remove'
        ..text = 'Remover'
        ..onClick.listen((_) => _removeTask(task.id));

      li.children.addAll([checkbox, span, removeBtn]);
      taskList.children.add(li);
    }

    // Atualizar contador
    _updateCounter();
  }

  /// Salvar tarefas no localStorage
  void _saveTasks() {
    final tasksJson = tasks.map((t) => t.toJson()).toList();
    final jsonString = jsonEncode(tasksJson);

    window.localStorage['tasks'] = jsonString;
    window.localStorage['nextId'] = nextId.toString();
  }

  /// Carregar tarefas do localStorage
  void _loadTasks() {
    final savedTasks = window.localStorage['tasks'];
    final savedNextId = window.localStorage['nextId'];

    if (savedTasks != null && savedTasks.isNotEmpty) {
      try {
        final jsonData = jsonDecode(savedTasks) as List;
        tasks.addAll(jsonData.map((item) => Task.fromJson(item as Map<String, dynamic>)));
      } catch (e) {
        print('Erro ao carregar tarefas: $e');
      }
    }

    if (savedNextId != null) {
      try {
        nextId = int.parse(savedNextId);
      } catch (e) {
        print('Erro ao carregar nextId: $e');
      }
    }
  }
}

/// Função main - executada quando a página carrega
void main() {
  window.onLoad.listen((_) {
    TodoApp();
  });
}
