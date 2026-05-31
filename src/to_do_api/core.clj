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
   :body   (vals @tarefas)})

(defn -main
  "I don't do a whole lot ... yet."
  [& args]
  (println "Hello, World!"))
