(ns day01.core
  (:require [aoc.core :as aoc]))

(def n (aoc/puzzle-ints "day01"))

(defn filter-three [n cmp]
  (->> n
       frequencies
       (sort-by val cmp)
       (take 3)
       (map key)
       (reduce *)))

(defn part1 [] (filter-three n >))
(defn part2 [] (filter-three n <))
