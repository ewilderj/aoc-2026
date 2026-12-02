(ns day01.core
  (:require [aoc.core :as aoc]))

(def n (aoc/puzzle-ints "day01"))

(defn part1 []
  (reduce * (map first (take 3 (reverse (sort-by last (frequencies n)))))))

(defn part2 []
  (reduce * (map first (take 3 (sort-by last (frequencies n))))))
