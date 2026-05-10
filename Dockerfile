FROM ubuntu:latest
LABEL authors="kazim"

ENTRYPOINT ["top", "-b"]