(ns to-do-api.application.tarefa-service
  (:require [to-do-api.domain.tarefa :as tarefa]
            [to-do-api.infrastructure.db :as db]))

(defn listar []
  (db/buscar-todos))

(defn buscar [id]
  (let [tarefa (db/buscar-por-id id)]
    (if tarefa
      tarefa
      (throw (ex-info "Tarefa não encontrada" {:erro :nao-encontrada})))))

(defn criar! [body]
  (let [nova (tarefa/nova (:titulo body))]
    (db/salvar! nova)))

(defn concluir! [id]
  (let [tarefa (buscar id)
        concluida (tarefa/concluir tarefa)]
    (db/atualizar! id concluida)))

(defn deletar! [id]
  (buscar id)
  (db/deletar! id))