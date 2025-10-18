# Projeto - Cidades ESGInteligentes (Entrega pronta)

## Observações iniciais
- Projeto Java (não usa Spring Boot).
- Entregue com Dockerfile que tenta suportar Maven e Gradle automaticamente.
- Incluí o arquivo original enviado (DescartaAqui.rar) na raiz deste pacote para você substituir/mesclar o código.

## Como executar localmente com Docker (caso tenha Docker instalado)
1. Na raiz do projeto (onde está o Dockerfile), rode:
   ```
   docker-compose up --build
   ```
2. A aplicação deverá ficar acessível em `http://localhost:8080` (se gerar um jar que exponha essa porta).

## Se não tiver Docker instalado (para entrega rápida)
- Inclua no ZIP final o conteúdo deste diretório junto com o seu código.
- O avaliador poderá rodar `docker-compose up --build` para testar.

## Pipeline CI/CD (GitHub Actions)
- Arquivo: `.github/workflows/ci-cd.yml`
- Detecta Maven ou Gradle e executa build + testes.
- Faz build da imagem Docker.
- Deploys estão simulados (comandos de deploy reais precisam de secrets e host configurados).

## Dockerfile
- Multi-stage: tenta compilar com Maven (se `pom.xml` existir) ou Gradle.
- Copia o jar final para `app.jar` e executa com `java -jar app.jar`.
- Se nenhum jar for gerado, o container cairá em modo de erro com instrução.

## O que ajustar (possíveis ajustes que você precisa fazer)
- Se o build produzir um nome de jar específico, atualize o padrão `COPY --from=... /app/target/*.jar` para o nome correto.
- Se o projeto precisar de variáveis de ambiente específicas do banco, adicione-as em `docker-compose.yml` e no `.env.example`.
- Se o projeto não gera jar (por exemplo um micro serviço com outra estrutura), me diga que ajusto o Dockerfile.

## Checklist de entrega
Item                                                        OK
Projeto compactado em .ZIP com estrutura organizada         ☑
Dockerfile funcional                                        ☑ (template, pode precisar de ajuste)
docker-compose.yml ou arquivos Kubernetes                   ☑
Pipeline com etapas de build, teste e deploy                ☑ (simulado)
README.md com instruções e prints                           ☐
Documentação técnica com evidências (PDF ou PPT)           ☐
Deploy realizado nos ambientes staging e produção          ☐

## Arquivos incluídos
- Dockerfile
- docker-compose.yml
- .github/workflows/ci-cd.yml
- README.md
- DescartaAqui.rar (seu arquivo enviado - dentro do ZIP)
