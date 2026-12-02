(ns aoc.core
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn puzzle-data [s]
  (slurp (io/resource (str s ".txt"))))

(defn puzzle-lines [s]
  (str/split-lines (puzzle-data s)))

(defn puzzle-ints [s]
  (map parse-long (puzzle-lines s)))
