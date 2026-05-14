# FROM ubuntu

# WORKDIR /rehan/welcome

# ADD welcome.txt welcome.txt

# ENTRYPOINT cat welcome.txt

# https://download.java.net/java/GA/jdk25.0.2/b1e0dfa218384cb9959bdcb897162d4e/10/GPL/openjdk-25.0.2_linux-x64_bin.tar.gz
# apt-get update
#  apt-get install curl wget
#  tar -xvzf java25.tar.gz
#  rm java25.tar.gz
#   export PATH=$PATH:/jdk-25.0.2/bin

FROM ubuntu

WORKDIR java

# RUN apt-get update

# RUN apt-get install curl -y

# RUN curl https://download.java.net/java/GA/jdk25.0.2/b1e0dfa218384cb9959bdcb897162d4e/10/GPL/openjdk-25.0.2_linux-x64_bin.tar.gz -o java25.tar.gz
ADD https://download.java.net/java/GA/jdk25.0.2/b1e0dfa218384cb9959bdcb897162d4e/10/GPL/openjdk-25.0.2_linux-x64_bin.tar.gz java25.tar.gz

RUN tar -xvzf java25.tar.gz

RUN rm java25.tar.gz

ENV PATH $PATH:/java/jdk-25.0.2/bin

