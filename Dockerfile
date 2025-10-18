# Usa uma imagem base com o Java 17 e suporte ao apt-get
FROM openjdk:17-jdk-slim

# Define o diretório de trabalho dentro do container
WORKDIR /app

# Copia todos os arquivos do seu projeto para o container
COPY . .

# Instala dependências básicas (wget e unzip)
RUN apt-get update && apt-get install -y wget unzip

# Instala o Android SDK (Command Line Tools)
RUN mkdir -p /usr/lib/android-sdk/cmdline-tools/latest && \
    wget https://dl.google.com/android/repository/commandlinetools-linux-11076708_latest.zip -O cmdline-tools.zip && \
    unzip cmdline-tools.zip -d /usr/lib/android-sdk/cmdline-tools/latest && \
    rm cmdline-tools.zip && \
    # Move os binários para o diretório correto (ajuste essencial!)
    mv /usr/lib/android-sdk/cmdline-tools/latest/cmdline-tools/* /usr/lib/android-sdk/cmdline-tools/latest/ && \
    rm -rf /usr/lib/android-sdk/cmdline-tools/latest/cmdline-tools

# Define variáveis de ambiente do SDK
ENV ANDROID_HOME=/usr/lib/android-sdk
ENV PATH=$PATH:$ANDROID_HOME/cmdline-tools/latest/bin:$ANDROID_HOME/platform-tools

# Aceita as licenças e instala as ferramentas e plataformas necessárias
RUN yes | $ANDROID_HOME/cmdline-tools/latest/bin/sdkmanager --sdk_root=$ANDROID_HOME --licenses && \
    yes | $ANDROID_HOME/cmdline-tools/latest/bin/sdkmanager --sdk_root=$ANDROID_HOME "platform-tools" "platforms;android-34" "build-tools;34.0.0"

# Cria o arquivo local.properties (para o Gradle saber onde está o SDK)
RUN echo "sdk.dir=/usr/lib/android-sdk" > local.properties

# Dá permissão de execução ao gradlew
RUN chmod +x ./gradlew

# Executa o build do aplicativo (gera o APK de debug)
RUN ./gradlew assembleDebug
