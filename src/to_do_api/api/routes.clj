(ns to-do-api.api.routes
  (:require [compojure.core :refer [defroutes GET POST PUT DELETE]]
            [compojure.route :as route]
            [to-do-api.api.handlers :as handlers]))

(defroutes app-routes
  (GET    "/tarefas"          req (handlers/listar-tarefas req))
  (GET    "/tarefas/:id"      req (handlers/buscar-tarefa req))
  (POST   "/tarefas"          req (handlers/criar-tarefa req))
  (PUT    "/tarefas/:id/concluir" req (handlers/concluir-tarefa req))
  (DELETE "/tarefas/:id"      req (handlers/deletar-tarefa req))
  (route/not-found {:status 404 :body {:erro "Rota não encontrada"}}))