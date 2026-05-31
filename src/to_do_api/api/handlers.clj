(ns to-do-api.api.handlers
  (:require [to-do-api.application.tarefa-service :as service]))

(defn- tratar-erro [e]
  (let [data (ex-data e)]
    (case (:erro data)
      :titulo-invalido  {:status 400 :body {:erro (ex-message e)}}
      :ja-concluida     {:status 400 :body {:erro (ex-message e)}}
      :nao-encontrada   {:status 404 :body {:erro (ex-message e)}}
      {:status 500 :body {:erro "Erro interno"}})))

(defn listar-tarefas [_]
  {:status 200
   :body   (service/listar)})

(defn buscar-tarefa [req]
  (try
    (let [id (Integer/parseInt (get-in req [:route-params :id]))]
      {:status 200 :body (service/buscar id)})
    (catch clojure.lang.ExceptionInfo e
      (tratar-erro e))))

(defn criar-tarefa [req]
  (try
    {:status 201 :body (service/criar! (:body req))}
    (catch clojure.lang.ExceptionInfo e
      (tratar-erro e))))

(defn concluir-tarefa [req]
  (try
    (let [id (Integer/parseInt (get-in req [:route-params :id]))]
      {:status 200 :body (service/concluir! id)})
    (catch clojure.lang.ExceptionInfo e
      (tratar-erro e))))

(defn deletar-tarefa [req]
  (try
    (let [id (Integer/parseInt (get-in req [:route-params :id]))]
      (service/deletar! id)
      {:status 204 :body nil})
    (catch clojure.lang.ExceptionInfo e
      (tratar-erro e))))