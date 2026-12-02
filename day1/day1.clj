(ns day1
  (:require
   [clojure.string :as str]))

(defn find-top-3
  [ids comparator]
  (->> ids
       frequencies
       (sort-by val comparator)
       (take 3)
       (mapv first)
       (mapv parse-long)
       (apply *)))

(def input (str/split (slurp "day1/input.txt") #"\n"))

;; Part 1 - Three most frequent IDs
(find-top-3 input >) ; 39288496

;; Part 2 - Three least frequent IDs
(find-top-3 input <) ; 102181716