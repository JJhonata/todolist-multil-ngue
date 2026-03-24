// Interface para definir a estrutura de uma Tarefa
interface Task {
  id: number;
  description: string;
  completed: boolean;
}

// Classe principal da aplicação To-Do List
class TodoApp {
  private tasks: Task[] = [];
  private nextId: number = 1;
  private taskInput: HTMLInputElement;
  private addBtn: HTMLButtonElement;
  private taskList: HTMLUListElement;
  private emptyMessage: HTMLElement;
  private pendingCountSpan: HTMLElement;
  private totalCountSpan: HTMLElement;

  constructor() {
    // Obter elementos do DOM
    this.taskInput = document.getElementById('taskInput') as HTMLInputElement;
    this.addBtn = document.getElementById('addBtn') as HTMLButtonElement;
    this.taskList = document.getElementById('taskList') as HTMLUListElement;
    this.emptyMessage = document.getElementById('emptyMessage') as HTMLElement;
    this.pendingCountSpan = document.querySelector('#pendingCount span') as HTMLElement;
    this.totalCountSpan = document.querySelector('#totalCount span') as HTMLElement;

    // Vincular eventos
    this.addBtn.addEventListener('click', () => this.addTask());
    this.taskInput.addEventListener('keypress', (e: KeyboardEvent) => {
      if (e.key === 'Enter') {
        this.addTask();
      }
    });

    // Carregar tarefas do localStorage
    this.loadTasks();
    this.render();
  }

  // Adicionar nova tarefa
  private addTask(): void {
    const description = this.taskInput.value.trim();

    if (description === '') {
      alert('Por favor, digite uma descrição da tarefa!');
      return;
    }

    const newTask: Task = {
      id: this.nextId++,
      description: description,
      completed: false
    };

    this.tasks.push(newTask);
    this.taskInput.value = '';
    this.saveTasks();
    this.render();
  }

  // Marcar tarefa como concluída ou não
  private toggleTask(id: number): void {
    const task = this.tasks.find(t => t.id === id);
    if (task) {
      task.completed = !task.completed;
      this.saveTasks();
      this.render();
    }
  }

  // Remover tarefa
  private removeTask(id: number): void {
    this.tasks = this.tasks.filter(t => t.id !== id);
    this.saveTasks();
    this.render();
  }

  // Atualizar a contagem de tarefas
  private updateCounter(): void {
    const pending = this.tasks.filter(t => !t.completed).length;
    const total = this.tasks.length;

    this.pendingCountSpan.textContent = pending.toString();
    this.totalCountSpan.textContent = total.toString();
  }

  // Renderizar a lista de tarefas
  private render(): void {
    // Limpar lista
    this.taskList.innerHTML = '';

    // Mostrar ou esconder mensagem vazia
    if (this.tasks.length === 0) {
      this.emptyMessage.classList.remove('hidden');
    } else {
      this.emptyMessage.classList.add('hidden');
    }

    // Renderizar cada tarefa
    this.tasks.forEach(task => {
      const li = document.createElement('li');
      li.className = `task-item ${task.completed ? 'completed' : ''}`;

      const checkbox = document.createElement('input');
      checkbox.type = 'checkbox';
      checkbox.className = 'task-checkbox';
      checkbox.checked = task.completed;
      checkbox.addEventListener('change', () => this.toggleTask(task.id));

      const span = document.createElement('span');
      span.className = 'task-text';
      span.textContent = task.description;

      const removeBtn = document.createElement('button');
      removeBtn.className = 'btn-remove';
      removeBtn.textContent = 'Remover';
      removeBtn.addEventListener('click', () => this.removeTask(task.id));

      li.appendChild(checkbox);
      li.appendChild(span);
      li.appendChild(removeBtn);
      this.taskList.appendChild(li);
    });

    // Atualizar contador
    this.updateCounter();
  }

  // Salvar tarefas no localStorage
  private saveTasks(): void {
    localStorage.setItem('tasks', JSON.stringify(this.tasks));
    localStorage.setItem('nextId', this.nextId.toString());
  }

  // Carregar tarefas do localStorage
  private loadTasks(): void {
    const savedTasks = localStorage.getItem('tasks');
    const savedNextId = localStorage.getItem('nextId');

    if (savedTasks) {
      this.tasks = JSON.parse(savedTasks);
    }

    if (savedNextId) {
      this.nextId = parseInt(savedNextId, 10);
    }
  }
}

// Inicializar a aplicação quando o DOM estiver pronto
document.addEventListener('DOMContentLoaded', () => {
  new TodoApp();
});
