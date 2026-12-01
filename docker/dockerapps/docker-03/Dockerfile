FROM node

WORKDIR /app

COPY . .

RUN npm install 

ENV PORT=5000

ENTRYPOINT ["node", "server.js"]
