FROM docker.io/library/node:22-alpine

WORKDIR /app/frontend

COPY frontend/package*.json ./

RUN npm config set fetch-retry-maxtimeout 120000 && \
    npm config set fetch-retry-mintimeout 20000 && \
    npm config set fetch-retries 5

RUN npm ci

COPY frontend ./

EXPOSE 3000

CMD ["npx", "next", "dev", "-H", "0.0.0.0", "-p", "3000"]