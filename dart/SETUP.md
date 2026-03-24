# 🏗️ Setup e Execução - Dart

## Pré-requisitos
- Dart SDK instalado (https://dart.dev/get-dart)
- Verificar: `dart --version`

## Instruções Passo a Passo

### 1. Obter Dependências
```bash
cd dart
dart pub get
```

### 2. Compilar Dart para JavaScript

#### Opção A: Compilação Manual (dart2js)
```bash
dart compile js lib/main.dart -o web/app.dart.js
```

#### Opção B: Usar Webdev (Recomendado para Desenvolvimento)
```bash
dart pub global activate webdev

webdev serve
```

Isso inicia um servidor local em `http://localhost:8080`

### 3. Executar a Aplicação

Abra no navegador:
```
file:///path/to/dart/web/index.html
```

Ou usando webdev (já abre automaticamente):
```bash
webdev serve
```

### 4. Build para Produção
```bash
webdev build
```

Saída em `build/output/app.dart.js`

## Estrutura Criada
- `lib/main.dart` - Código-fonte Dart
- `web/index.html` - Página HTML específica
- `web/app.dart.js` - JavaScript compilado (gerado)
- `pubspec.yaml` - Configuração de dependências

## Verificação
Abra as DevTools do navegador (F12) e verifique:
1. Console sem erros (pode ter avisos de null safety)
2. Elementos HTML renderizados
3. localStorage funcionando

## Pontos-Chave Dart
- ✅ Null safety integrado (String? vs String)
- ✅ Classe `Task` com const constructor
- ✅ Métodos privados com prefixo `_`
- ✅ `.map()`, `.where()` para processamento de listas
- ✅ `dart:html` para manipulação do DOM
- ✅ `jsonEncode`/`jsonDecode` para localStorage

## Troubleshooting

### Erro: "No such file or directory"
Certifique-se de estar na pasta `dart/`

### JavaScript não carrega
Compilar novamente com `dart compile js`

### Null safety warnings
Normal no Dart! Use `?.` para safe navigation

## Web Dev Server Features
- 🔥 Hot reload automático
- 🐛 Debugging com DevTools
- 📁 Serve local
- 🏗️ Build otimizado
