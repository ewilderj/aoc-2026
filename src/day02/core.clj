(ns day02.core
  (:require [aoc.core :as aoc]
            [clojure.string :as str]))

(def prg (str/trim (aoc/puzzle-data "day02")))

(def places (zipmap "roygbv" (range)))

;; naive computation of distance
(defn distance [cur nxt]
  (let [d (- (places nxt) (places cur))]
    (if (< d 1)
      (+ 6 d) d)))

;; concise computation
(defn distance2 [cur nxt]
  (inc (mod (dec (- (places nxt) (places cur))) 6)))

;; naive approach to summing distance
(defn dists [prg]
  (loop [prg prg acc 0 cur \r]
    (if (empty? prg) acc
        (recur (rest prg) (+ acc (distance2 cur (first prg))) (first prg)))))

;; alternative listy way to sum distances
(defn dists2 [prg]
  (->> (str "r" prg)
       (partition 2 1)
       (transduce (map (partial apply distance2)) +)))

;; use an instruction from the inventory
(defn use-up [inventory c]
  (let [n (inventory c)]
    (conj (dissoc inventory c)
          (if (> n 1) {c (dec n)} nil))))

;; find the next best instruction to choose
(defn max-choice [inventory cur]
  (->> [k (distance2 cur k)]
       (for [k (keys inventory)])
       vec
       (into {})
       (apply max-key val)))

;; repeatedly consume the next instruction, summing distance
(defn compute-max [prg]
  (loop [inventory (frequencies prg) acc 0 cur \r]
    (if (empty? inventory) acc
        (let [[k v] (max-choice inventory cur)]
          (recur (use-up inventory k) (+ acc v) k)))))

(defn part1 [] (dists2 prg))
(defn part2 [] (compute-max prg))
