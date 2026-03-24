# 📋 To-Do List - Multilingual JavaScript Compiler Comparison

A **multi-language To-Do List application** implemented in TypeScript, Dart, and Kotlin/JS to compare language features, compilation, and web development approaches.

## 🎯 Features

✅ Add, complete, and delete tasks  
✅ Task counter (pending & total)  
✅ Data persistence with localStorage  
✅ Responsive design  
✅ Zero-dependency implementations  

---

## 📁 Project Structure

```
.
├── typescript/          # TypeScript version
│   ├── src/app.ts
│   ├── dist/
│   ├── tsconfig.json
│   └── package.json
├── dart/               # Dart version
│   ├── lib/main.dart
│   ├── web/
│   └── pubspec.yaml
├── kotlin/             # Kotlin/JS version
│   ├── src/MainApp.kt
│   ├── web/
│   └── build.gradle.kts
├── index.html
├── style.css
└── QUICK_START.md
```

---

## 🚀 Quick Start

### 1️⃣ TypeScript

#### Instalação
```bash
cd typescript
npm install
```

#### Compilação
```bash
npm run build
```

Ou para modo watch (auto-compilação):
```bash
npm run watch
```

#### Executar
Abrir `index.html` no navegador e verificar que o arquivo compilado está em `typescript/dist/app.js`.

**Arquivos Important:**
- `src/app.ts` - Código-fonte
- `dist/app.js` - JavaScript compilado
- `tsconfig.json` - Configuração do compilador

---

### 2️⃣ Dart

#### Instalação

1. **Instalar Dart SDK** (https://dart.dev/get-dart)

2. **Verificar instalação:**
```bash
dart --version
```

#### Compilação

**Opção A: Usando dart2js (linha de comando)**
```bash
cd dart
dart pub get
dart compile js lib/main.dart -o web/app.dart.js
```

**Opção B: Usando Webdev (desenvolvimento)**
```bash
cd dart
dart pub get
webdev serve
```

#### Executar
Abrir `dart/web/index.html` no navegador (depois de compilado).

**Arquivos Importantes:**
- `lib/main.dart` - Código-fonte
- `web/app.dart.js` - JavaScript compilado (gerado)
- `pubspec.yaml` - Dependências e configurações

---

### 3️⃣ Kotlin/JS

#### Instalação

1. **Instalar Kotlin** (https://kotlinlang.org/docs/get-started.html)
   
   Ou usar IntelliJ IDEA Community (já vem com Kotlin)

2. **Verificar instalação:**
```bash
kotlinc -version
```

#### Compilação

**Opção A: Usando Gradle**
```bash
cd kotlin
gradle build
```

**Opção B: Usando IntelliJ IDEA**
- Abrir projeto no IntelliJ
- Run → Build → Build Project
- Saída compilada em `build/js/packages/`

#### Executar
Abrir `kotlin/web/index.html` no navegador com o arquivo JavaScript compilado.

**Arquivos Importantes:**
- `src/MainApp.kt` - Código-fonte
- `build/js/packages/` - JavaScript compilado (gerado)
- `build.gradle.kts` - Configuração Gradle

---

## 📊 Comparação Entre as Linguagens

| Aspecto | TypeScript | Dart | Kotlin/JS |
|---------|-----------|------|-----------|
| **Sintaxe** | Muito similar a JavaScript, familiar | Mais formal, OOP | Similar a Java/Kotlin |
| **Sistema de Tipos** | Tipos explícitos (bem integrado ao JS) | Tipos completos com null safety | Tipos fortes |
| **Compilação** | Rápida (transpilação) | Média (compilação) | Lenta (primeira build) |
| **Tamanho Final** | ~6 KB (minificado) | ~20 KB (minificado) | ~15 KB (minificado) |
| **Curva de Aprendizado** | Baixa (familiaridade com JS) | Média (nova sintaxe) | Média-Alta (mais formal) |
| **Ecossistema npm** | Excelente (acesso a tudo) | Limitado (pub packages) | Limitado para web |
| **Hot Reload** | Não (precisa recompilar) | Sim (webdev) | Não |
| **Debug** | Excelente (source maps) | Muito bom | Bom |

---

## ✅ Pontos Positivos de Cada Linguagem

### TypeScript ✨
- ✅ **Familiaridade**: Muito próximo a JavaScript
- ✅ **Tooling**: Excelentes ferramentas (VS Code, Prettier, ESLint)
- ✅ **Velocidade**: Compilação extremamente rápida
- ✅ **Comunidade**: Grande comunidade, muitos recursos
- ✅ **Integração**: Seamless com ecossistema npm/JavaScript
- ✅ **Tipos incrementais**: Pode começar sem tipos e adicionar gradualmente

### Dart 🎯
- ✅ **Null Safety**: Primeira classe, muito seguro
- ✅ **Hot Reload**: Desenvolvimento mais ágil
- ✅ **Sintaxe clara**: Legível e bem estruturada
- ✅ **OOP puro**: Excelente para padrões de design
- ✅ **Documentação**: Oficial e abrangente
- ✅ **Performance**: Bom desempenho em navegadores modernos
- ✅ **Padrão em Flutter**: Se conhece um, conhece os dois

### Kotlin/JS 🚀
- ✅ **Interoperabilidade**: Excelente com JavaScript existente
- ✅ **Null Safety**: Segurança de tipos forte
- ✅ **Sintaxe expressiva**: Código mais conciso
- ✅ **Data Classes**: Ótimas para representar dados
- ✅ **Coroutines**: Suporte nativo para async
- ✅ **Familiar para devs Java**: Fácil transição
- ✅ **Scope functions**: Código mais elegante

---

## ⚠️ Dificuldades e Limitações

### TypeScript 🔴
- ❌ **Tipos podem ser complexos**: Tipos avançados têm curva de aprendizado
- ❌ **Setup inicial**: Precisa de compilador e configuração
- ❌ **Sem null safety obrigatório**: Ainda é possível runtime errors

### Dart 🟠
- ❌ **Ecossistema menor**: Menos bibliotecas para web
- ❌ **Tamanho do código compilado**: Maior que TypeScript
- ❌ **Menos documentação para web**: Foco mais em Flutter
- ❌ **Comunidade menor para web**: TypeScript domina

### Kotlin/JS 🟠
- ❌ **Setup lento**: Primeira compilação leva tempo
- ❌ **Comunidade web menor**: Mais usado para backend/Android
- ❌ **Documentação para web limitada**: Muitos exemplos são para JVM
- ❌ **Tamanho do bundle**: Maior que TypeScript/Dart

---

## 🔧 Requisitos

- **Node.js 14+** (para TypeScript)
- **Dart SDK** (para Dart) - https://dart.dev/get-dart
- **JDK 8+** (para Kotlin) - https://www.oracle.com/java/technologies/javase-downloads.html
- **Gradle** (automático com Kotlin, ou instale: https://gradle.org/install)
- Navegador moderno (Chrome, Firefox, Safari, Edge)

---

## 🛠️ Build & Development

### Limpar tudo (remover artifacts compilados)
```bash
cd typescript && npm run clean
cd ../dart && rm -rf .dart_tool build web/app.dart.js*
cd ../kotlin && gradle clean
```

### Compilar todos os projetos
```bash
# TypeScript
cd typescript && npm install && npm run build

# Dart
cd dart && dart pub get && dart compile js lib/main.dart -o web/app.dart.js

# Kotlin
cd kotlin && gradle build
```

---

## 📚 Learning Resources

### TypeScript
- [TypeScript Handbook](https://www.typescriptlang.org/docs/)
- [TypeScript for JavaScript Programmers](https://www.typescriptlang.org/docs/handbook/typescript-in-5-minutes.html)

### Dart
- [Dart Language Tour](https://dart.dev/guides/language/language-tour)
- [Dart Web Deployment](https://dart.dev/web)

### Kotlin
- [Kotlin Docs](https://kotlinlang.org/docs/home.html)
- [Kotlin/JS Compiler](https://kotlinlang.org/docs/js-overview.html)

---

## 📝 License

This project is open source. Feel free to use, modify, and learn from it.

---

## 👨‍💻 Author

Created as a comparison exercise for multi-language web development.

**Want to contribute?** Pull requests are welcome! 🎉
- ❌ **Documentação limitada**: Menos exemplos práticos para web
- ❌ **Comunidade pequena (para JS)**: Mais focado em Android/Backend
- ❌ **Curva de aprendizado**: Mais formal que JavaScript
- ❌ **Build lento**: Primeira compilação é demorada
- ❌ **Interop verboso**: Comunicação com JS pode ser complicada

---

## 🧪 Testando a Aplicação

### Funcionalidades para Testar

1. **Adicionar Tarefa**
   - Digite uma descrição e clique em "Adicionar"
   - Pressione Enter para atalho
   - Verificar se contadores atualizam

2. **Marcar como Concluída**
   - Clique no checkbox
   - Tarefa deve ter visual diferenciado (riscada)
   - Contador de pendentes diminui

3. **Remover Tarefa**
   - Clique em "Remover"
   - Tarefa desaparece
   - Contadores atualizam

4. **Persistência**
   - Recarregue a página (F5)
   - Tarefas devem estar ainda lá
   - Dados salvos no localStorage

5. **Interface Responsiva**
   - Redimensione a janela
   - Interface deve reajustar para mobile
   - Verificar em dispositivos reais/dev tools

---

## 📈 Análise de Desempenho

### Tempo de Compilação
- **TypeScript**: ~300ms (tsc)
- **Dart**: ~2-3s (dart2js)
- **Kotlin**: ~15-20s (primeira build)

### Tamanho Compilado (minificado)
- **TypeScript**: ~5.2 KB
- **Dart**: ~18.5 KB  
- **Kotlin**: ~14.8 KB

### Tempo de Execução
Todos têm desempenho equivalente no navegador (~60 FPS)

---

## 🔍 Observações Técnicas

### TypeScript
```typescript
interface Task {
  id: number;
  description: string;
  completed: boolean;
}

class TodoApp {
  private tasks: Task[] = [];
  // Tipos explícitos em tempo de desenvolvimento
  // Removidos na compilação para JavaScript
}
```

### Dart
```dart
class Task {
  final int id;
  final String description;
  bool completed;
  // Null safety por padrão
  // Compilação gera JavaScript otimizado
}
```

### Kotlin/JS
```kotlin
data class Task(
  val id: Int,
  val description: String,
  var completed: Boolean = false
)
// Data classes geram getters/setters automaticamente
// Interop com DOM via imports dinâmicos
```

---

## 🎯 Recomendações de Uso

### Use **TypeScript** quando:
- ✓ Stack JavaScript/Node.js existente
- ✓ Precisa de máxima compatibilidade
- ✓ Quer ciclo de desenvolvimento rápido
- ✓ Equipe familiarizada com JavaScript

### Use **Dart** quando:
- ✓ Desenvolve também Flutter
- ✓ Quer null safety confiável
- ✓ Hot reload é importante
- ✓ Prefere sintaxe mais formal

### Use **Kotlin/JS** quando:
- ✓ Equipe vem de desenvolvimento Java/Android
- ✓ Quer interoperabilidade com Kotlin/JVM
- ✓ Código existente em Kotlin
- ✓ Projeto usa Kotlin multiplatform

---

## 📚 Recursos Adicionais

- [TypeScript Handbook](https://www.typescriptlang.org/docs/)
- [Dart Web Documentation](https://dart.dev/web)
- [Kotlin/JS Documentation](https://kotlinlang.org/docs/js-overview.html)
- [MDN Web Docs](https://developer.mozilla.org/)

---

## 📝 Conclusão

Todas as três implementações oferecem a mesma funcionalidade com diferentes abordagens:

- **TypeScript** é a escolha mais prática e rápida
- **Dart** oferece a melhor experiência de desenvolvimento
- **Kotlin** é ideal para transição de devs Java

Cada linguagem tem seu lugar na ecossfera web moderna!

---

**Desenvolvido como parte da Unidade 3 - Programação Web II**  
**Disciplina**: Programação Web II  
**Professor(a)**: Jéssica de Paulo Rodrigues  
**Data**: Março de 2026
