# 🏗️ Setup e Execução - TypeScript

## Pré-requisitos
- Node.js instalado (versão 14+)
- npm (vem com Node.js)

## Instruções Passo a Passo

### 1. Instalar Dependências
```bash
cd typescript
npm install
```

### 2. Compilar TypeScript para JavaScript
```bash
npm run build
```

Você verá a saída compilada em `typescript/dist/app.js`

### 3. Executar a Aplicação
Abra o arquivo `index.html` no navegador:
```bash
# Windows
start ../index.html

# macOS  
open ../index.html

# Linux
xdg-open ../index.html
```

Ou use um servidor local:
```bash
# Python 3
python -m http.server 8000

# Node.js com http-server
npm install -g http-server
http-server
```

### 4. Modo Watch (auto-compilação)
Para desenvolvimento, compilar automaticamente quando o arquivo muda:
```bash
npm run watch
```

## Estrutura Criada
- `src/app.ts` - Código TypeScript com tipos
- `dist/app.js` - Saída JavaScript compilada
- `dist/app.d.ts` - Arquivo de tipos para TypeScript
- `tsconfig.json` - Configuração do compilador

## Verificação
Abra as DevTools do navegador (F12) e verifique:
1. Console sem erros
2. Elementos no DOM funcionando
3. localStorage salvando dados

## Pontos-Chave TypeScript
- ✅ Tipos explícitos na compilação (removidos no JS)
- ✅ Interface `Task` para estrutura de dados
- ✅ Classe `TodoApp` para organização do código
- ✅ Uso de `document.querySelector` com type casting
- ✅ Event listeners com lambdas type-safe
