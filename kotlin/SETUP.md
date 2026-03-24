# 🏗️ Setup e Execução - Kotlin/JS

## Pré-requisitos
- Java JDK 8+ instalado  
- Gradle 7.0+ (será baixado automaticamente)
- Kotlin CLI (opcional, mas recomendado)

## Verificar Instalação
```bash
java -version
gradle --version
```

## Instruções Passo a Passo

### 1. Compilar com Gradle
```bash
cd kotlin
gradle build
```

A primeira build demora (~20-30s), pois baixa dependências

### 2. Ver Saída Compilada
Arquivo JavaScript gerado em:
```
build/js/packages/kotlin-js-1.0.0-beta/
```

### 3. Executar a Aplicação
Abra em seu navegador:
```
file:///path/to/kotlin/web/index.html
```

Com servidor local (recomendado):
```bash
# Python 3
cd kotlin/web
python -m http.server 8000

# Node.js
cd kotlin/web  
npx serve
```

Depois acesse: `http://localhost:8000`

### 4. Desenvolvimento Contínuo
```bash
gradle build --continuous
```

Recompila automaticamente ao detectar mudanças

### 5. Build Otimizado
```bash
gradle build -x test
```

Pula testes para build mais rápido

## Estrutura Criada
- `src/MainApp.kt` - Código-fonte Kotlin
- `web/index.html` - Página HTML específica
- `build/js/packages/` - JavaScript compilado (gerado)
- `build.gradle.kts` - Configuração Gradle

## Verificação
Abra as DevTools do navegador (F12) e verifique:
1. Console sem erros
2. Elementos HTML renderizados
3. localStorage salvando corretamente

## Pontos-Chave Kotlin/JS
- ✅ Data class `Task` com getters automáticos
- ✅ Funções privadas com prefixo `_`
- ✅ Lambdas com `{ }` para event handlers
- ✅ `mutableListOf<Task>()` para listas dinâmicas
- ✅ Script tags com `src="arquivo.js"`
- ✅ Interop com DOM via `document.getElementById()`

## Troubleshooting

### Build muito lenta
Primeira build é lenta. Builds subsequentes são rápidas.
Use `--continuous` para não recompilação completa.

### "Cannot find symbol" no Kotlin
Certifique-se que `src` está conforme esperado pelo gradle

### JavaScript não carrega no navegador
Verifique o caminho em `index.html` points to correct JS file

### Erro de compilação
Limpar build com:
```bash
gradle clean
gradle build
```

### ClassNotFound ou módulo não encontrado
Dar refresh (Ctrl+F5) no navegador para limpar cache

## Performance Tips

- 🚀 Usar Gradle wrapper: `./gradlew` ao invés de `gradle`
- ⚡ Mode continuous: `gradle build --continuous`
- 📦 Build sem testes: `gradle build -x test`
- 🔍 Verbose: `gradle build --debug` para diagnosticar

## Integração IDE

### IntelliJ IDEA / Android Studio
1. Abrir projeto
2. Gradle sincroniza automaticamente
3. Run → Edit Configurations
4. Adicionar Gradle task: `build`
5. Run → Build Project (ou Ctrl+F9)

### VS Code + Kotlin Language Server
1. Instalar "Kotlin Language" extension
2. Ctrl+Shift+B para compilar
3. Terminal aberto para gradle commands

