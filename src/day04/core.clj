(ns day04.core
  (:require [aoc.core :as aoc]
            [clojure.math.combinatorics :as combo]))

(def inp (aoc/puzzle-lines "day04"))
(def colors (seq "roygbv"))

;; Naive approach: brute force search of solution space

(defn solves? [problem instructions]
  (loop [prg (take (count problem) (cycle (seq instructions)))
         problem (seq problem)]
    (if (empty? problem) true
        (let [p (first problem) c (first prg)]
          (if (and (not (= p \?)) (not (= p c))) false
            (recur (rest prg) (rest problem)))))))

(defn solutions [len]
  (apply concat (map (partial combo/selections colors) (range 1 (inc len)))))

(defn shortest-solution [problem]
  (first (filter (partial solves? problem)
                 (solutions (count problem)))))

(defn part1-slow []
  (reduce + (map count (map shortest-solution inp))))

;; Smarter approach, for a solution of length n, all (offset + i * n)
;; characters should match (be equal or a '?')

(defn all-match? [s]
  (let [t (remove #{\?} s)]
    (or (empty? t) (apply = t))))

;; create the slices that need to match for solution of length len
(defn slices [problem len]
  (for [i (range len)] (take-nth len (drop i problem))))

(defn shortest-length [problem]
  (loop [i 1]
    (if (every? all-match? (slices problem i)) i
        (recur (inc i)))))

(defn part1 [] (reduce + (map shortest-length inp)))
(defn part2 [] (shortest-length (apply str inp)))
