(ns day01.core
  (:require [aoc.core :as aoc]))

(def n (aoc/puzzle-ints "day01"))

(defn part1 []
  (->> n
       frequencies
       (sort-by val)
       reverse
       (take 3)
       (map first)
       (reduce *)))

(defn part2 []
  (->> n
       frequencies
       (sort-by val)
       (take 3)
       (map first)
       (reduce *)))
