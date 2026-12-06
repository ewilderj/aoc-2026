(ns day03.core
  (:require [aoc.core :as aoc]
            [clojure.string :as str]))

(def trees (aoc/puzzle-data "day03"))

;; turns puzzle input into a sorted set of tree-populated points, and
;; returns the grid dimensions along with that ([mx my] points)
(defn snarfle-grid [s]
  (let [ll (str/split-lines s)]
    (list [(count ll) (count (first ll))]
          (apply sorted-set (into [] cat (filter not-empty
                                                 (for [[y l] (map-indexed vector ll)]
                                                   (for [[x c] (map-indexed vector l) :when (= c \#)] [x y])
                                                   )))))))

;; APPROACH -- for any tree at a point, count how many of the possible
;; squares exist. Doesn't waste time searching out of bounds.

(defn square-exists? [grid [x y] l]
  (some? (and (grid [x (+ y l)])
              (grid [(+ x l) y])
              (grid [(+ x l) (+ y l)]))))

(defn max-viable-size [[mx my] [x y]]
  (min (- mx x) (- my y)))

;; for each point scan all the viable squares
(defn scan-for-squares [extent grid]
  (count (filter true? (flatten
                        (for [p grid]
                          (for [l (range 1 (+ 1 (max-viable-size extent p)))]
                            (square-exists? grid p l)))))))

(defn part1 [] (apply scan-for-squares (snarfle-grid trees)))

;; APPROACH 2: pair-wise scanning through ordered point list
;; this is less efficient but sets us up better for part2

;; find squares with x1 y1 as top-left vertex, where grid
;; is the succeeding possible vertices
(defn find-squares [[x1 y1] grid]
  (count (filter some?
                 (for [[x2 y2] (filter (fn [[x y]] (= y1 y)) grid)]
                   (and (grid [x1 (+ y1 (- x2 x1))])
                        (grid [x2 (+ y1 (- x2 x1))]))))))

;; use vector from (x1, y1) -> (x2, y2) to check for other 2 vertices
(defn find-rotated-squares [[x1 y1] grid]
  (count (filter some?
                 (for [[x2 y2] grid]
                   (let [a (- x2 x1) b (- y2 y1)]
                     (and (grid [(- x1 b) (+ y1 a)])
                          (grid [(- x2 b) (+ y2 a)])))))))

(defn pairwise-scan [grid find-squares-fn]
  (loop [points grid
         tally 0]
    ;; note: can't use 'rest' with sorted-set so we use 'disj <first>'
    (let [p (first points) r (disj points p)]
      (if (empty? points) tally
          (recur r (+ tally (find-squares-fn p r)))))))

(defn part1-alt [] (pairwise-scan (second (snarfle-grid trees)) find-squares))
(defn part2 [] (pairwise-scan (second (snarfle-grid trees)) find-rotated-squares))
