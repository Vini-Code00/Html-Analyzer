# **HtmlAnalyzer**

Este programa foi desenvolvido em Java 17 e recebe uma URL como argumento, lê o HTML de forma simplificada e identifica o trecho de texto que está no maior nível de profundidade da estrutura HTML.

---

## **Para executar**

1. Compile o projeto:<br/>
```
Javac HtmlAnalyzer.java
```
2.  Em seguida execute:<br/>
```
java HtmlAnalyzer <URL>
```

---

## **Resumo da solução**

1. Um **contador de profundidade** é usado para acompanhar o nível atual da estrutura;<br/>
    - Tags de abertura aumentam a profundidade.<br/>
    - Tags de fechamento diminuem a profundidade.<br/>
2. Uma **Stack** é utilizada para validar a estrutura do HTML, garantindo que as tags sejam abertas e fechadas corretamente;
3. Sempre que um texto é encontrado, sua profundidade é comparada com a maior já registrada; o texto mais profundo é armazenado;
   
   **Ao final, o programa imprime no console o texto mais profundo encontrado, conforme especificado no desafio.**

---

## **Identificar de HTML mal-formado**

A verificação é feita usando uma Stack:
- Cada tag de abertura é empilhada.
- Cada tag de fechamento tenta remover a última tag aberta.
- Se a pilha estiver vazia ou a tag não corresponder, o HTML é considerado inválido.
- Ao final da leitura, se ainda existirem tags na pilha, o HTML também é considerado mal-formado.




