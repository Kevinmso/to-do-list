(ns to-do-api.handlers
  (:require [to-do-api.db :as db]))

(defn listar-tarefas [_]
  {:status 200
   :body   (vals @db/tarefas)})

(defn buscar-tarefa [req]
  (let [id     (Integer/parseInt (get-in req [:route-params :id]))
        tarefa (get @db/tarefas id)]
    (if tarefa
      {:status 200 :body tarefa}
      {:status 404 :body {:erro "Tarefa não encontrada"}})))

(defn criar-tarefa [req]
  (let [body  (:body req)
        id    (swap! db/contador inc)
        nova  (assoc body :id id :feita false)]
    (swap! db/tarefas assoc id nova)
    {:status 201 :body nova}))

(defn deletar-tarefa [req]
  (let [id     (Integer/parseInt (get-in req [:route-params :id]))
        tarefa (get @db/tarefas id)]
    (if tarefa
      (do
        (swap! db/tarefas dissoc id)
        {:status 204 :body nil})
      {:status 404 :body {:erro "Tarefa não encontrada"}})))