(ns to-do-api.core
  (:require [ring.adapter.jetty :refer [run-jetty]]
            [ring.middleware.json :refer [wrap-json-body wrap-json-response]]
            [ring.middleware.params :refer [wrap-params]]
            [to-do-api.api.routes :refer [app-routes]])
  (:gen-class))

(def app
  (-> app-routes
      (wrap-json-body {:keywords? true})
      wrap-json-response
      wrap-params))

(defn -main [& _]
  (println "Servidor rodando em http://localhost:3000")
  (run-jetty app {:port 3000 :join? false}))