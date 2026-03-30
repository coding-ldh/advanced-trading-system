FROM python:3.12-slim
WORKDIR /app
COPY collector ./collector
ENV PYTHONUNBUFFERED=1
CMD ["python", "-m", "collector.main"]
