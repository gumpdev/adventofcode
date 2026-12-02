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

(defn solve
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

(defn- order-for-max-distance
  [pattern]
  (-> (str/split pattern #"")
      reverse
      drop-last
      (conj (str (first pattern)))
      vec))

(defn- sort-by-max-distance
  [pattern program]
  (let [order (order-for-max-distance pattern)]
    (->> (sort-by (fn [x] (.indexOf order x)) < program)
         (apply str))))

(def input (str/split (slurp "day2/input.txt") #""))

;; Part 1
(solve "roygbv" input) ; 3397

;; Part 2
(solve "roygbv" (sort-by-max-distance "roygbv" input)) ; 5515