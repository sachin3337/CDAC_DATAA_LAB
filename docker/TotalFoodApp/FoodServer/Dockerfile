FROM node 

WORKDIR /app

COPY . .

RUN npm install

ENV PORT=5000 

ENV DB_HOST=food-database
ENV DB_PASSWORD=sachin
ENV DB_USER=root
ENV DB_NAME=foodordering_db

ENTRYPOINT [ "node", "server.js" ] 