FROM node

WORKDIR /app

COPY . .

RUN npm install

ENV DB_HOST=food-app-database
ENV DB_USER=root
ENV DB_PASSWORD=sachin
ENV DB_NAME=store

ENTRYPOINT ["node", "server.js"]