(ns to-do-api.domain.tarefa
  (:require [clojure.string :as str]))

(defn nova [titulo]
  (if (str/blank? titulo)
    (throw (ex-info "Título não pode ser vazio" {:erro :titulo-invalido}))
    {:titulo titulo :feita false}))

(defn concluir [tarefa]
  (if (:feita tarefa)
    (throw (ex-info "Tarefa já concluída" {:erro :ja-concluida}))
    (assoc tarefa :feita true)))