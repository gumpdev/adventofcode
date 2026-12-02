(ns day1
  (:require
   [clojure.string :as str]))

(->> (str/split (slurp "day1/input.txt") #"\n")
     frequencies
     (sort-by val >)
     (take 3)
     (mapv first)
     (mapv parse-long)
     (apply *))