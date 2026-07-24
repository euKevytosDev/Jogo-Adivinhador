# Jogo Adivinhador

Brincadeira em Java console: você faz uma pergunta de sim/não e o “gênio” responde.

O truque é o espaçamento. Se a pergunta começa com espaço, a resposta é **Sim**; senão, **Não**. Serve pra zoar amigo que não programa — e pra lembrar que `charAt` e `Scanner` existem.

## Como roda

```bash
git clone https://github.com/euKevytosDev/Jogo-Adivinhador.git
cd Jogo-Adivinhador
```

Abre no IntelliJ (ou compila o `.java` na mão) e roda a classe `GênioAdvinhador`.

```text
O grande software de previsão do futuro
DIGITE SUA PERGUNTA E EU RESPONDEREI SINCERAMENTE COM SIM OU NÃO!
```

Digita a pergunta (com ou sem espaço na frente) e vê o veredito.

## O que tem de Java nisso

- `Scanner` lendo linha do teclado
- `String.charAt(0)` pra olhar o primeiro caractere
- `if / else` bem direto

Projeto curto de introdução — não tem POO pesada de propósito.

## Autor

Raian Kevin — [@euKevytosDev](https://github.com/euKevytosDev)
