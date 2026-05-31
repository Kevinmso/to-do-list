(ns to-do-api.routes
  (:require [compojure.core :refer [defroutes GET POST DELETE]]
            [compojure.route :as route]
            [to-do-api.handlers :as handlers]))

(defroutes app-routes
  (GET    "/tarefas"     req (handlers/listar-tarefas req))
  (GET    "/tarefas/:id" req (handlers/buscar-tarefa req))
  (POST   "/tarefas"     req (handlers/criar-tarefa req))
  (DELETE "/tarefas/:id" req (handlers/deletar-tarefa req))
  (route/not-found {:status 404 :body {:erro "Rota não encontrada"}}))