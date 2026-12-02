(ns day2
  (:require
   [clojure.string :as str]))

(defn- distance
  [pattern from to]
  (let [from-index (str/index-of pattern from)
        to-index (str/index-of pattern to)]
    (if (> to-index from-index)
      (- to-index from-index)
      (+ (- 6 from-index) to-index))))

(defn- first-distance
  [pattern to]
  (distance pattern (first pattern) to))

(defn run
  [pattern program]
  (let [first-waypoint (get program 0)
        program-length (count program)]
    (loop [curr 1
           total-distance (first-distance pattern first-waypoint)]
      (if (>= curr program-length)
        total-distance
        (let [waypoint-a (get program (dec curr))
              waypoint-b (get program curr)
              waypoint-distance (distance pattern waypoint-a waypoint-b)]
          (recur (inc curr)
                 (+ total-distance waypoint-distance)))))))

(def input (str/split (slurp "day2/input.txt") #""))

;; Part 1
(run "roygbv" input) ; 3397