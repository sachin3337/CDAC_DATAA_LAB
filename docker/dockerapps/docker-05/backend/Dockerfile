FROM node

WORKDIR /app

COPY . .

RUN npm install
ENV PORT=3000
EXPOSE ${PORT}

ENV DB_HOST=mern-db-c
ENV DB_USER=root
ENV DB_PASSWORD=sachin
ENV DB_NAME=store

ENTRYPOINT [ "node", "server.js" ]

