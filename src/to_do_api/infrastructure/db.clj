(ns to-do-api.infrastructure.db)

(def tarefas  (atom {}))
(def contador (atom 0))

(defn salvar! [tarefa]
  (let [id (swap! contador inc)
        com-id (assoc tarefa :id id)]
    (swap! tarefas assoc id com-id)
    com-id))

(defn buscar-todos []
  (vals @tarefas))

(defn buscar-por-id [id]
  (get @tarefas id))

(defn atualizar! [id tarefa]
  (swap! tarefas assoc id tarefa)
  tarefa)

(defn deletar! [id]
  (swap! tarefas dissoc id))