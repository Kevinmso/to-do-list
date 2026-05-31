(ns to-do-api.core
  (:require [ring.adapter.jetty :refer [run-jetty]]
            [ring.middleware.json :refer [wrap-json-body wrap-json-response]]
            [ring.middleware.params :refer [wrap-params]]
            [compojure.core :refer [defroutes GET POST DELETE]]
            [compojure.route :as route])
  (:gen-class))

(def tarefas  (atom {}))
(def contador (atom 0))

(defn listar-tarefas [_]
  {:status 200
   :body   (vals @tarefas)}
  )

(defn buscar-tarefa [req]
  (let [id (Integer/parseInt (get-in req [:route-params :id]))
        tarefa (get @tarefas id)]
    (if tarefa
      {:status 200 :body tarefa}
      {:status 404 :body {:erro "Tarefa não encontrada"}})
    ))

(defn criar-tarefa [req]
  (let [body (:body req)
        id (swap! contador inc)
        nova (assoc body :id id :feita false)]
    (swap! tarefas assoc id nova)
    {:status 201 :body nova}
    ))

(defn deletar-tarefa [req]
  (let [id     (Integer/parseInt (get-in req [:route-params :id]))
        tarefa (get @tarefas id)]
    (if tarefa
      (do
        (swap! tarefas dissoc id)
        {:status 204 :body nil})
      {:status 404 :body {:erro "Tarefa não encontrada"}})))

(defroutes app-routes
  (GET    "/tarefas"     req (listar-tarefas req))
  (GET    "/tarefas/:id" req (buscar-tarefa req))
  (POST   "/tarefas"     req (criar-tarefa req))
  (DELETE "/tarefas/:id" req (deletar-tarefa req))
  (route/not-found {:status 404 :body {:erro "Rota não encontrada"}}))

(def app
  (-> app-routes
      (wrap-json-body {:keywords? true})
      wrap-json-response
      wrap-params))

(defn -main [& _]
  (println "Servidor rodando em http://localhost:3000")
  (run-jetty app {:port 3000 :join? false}))
