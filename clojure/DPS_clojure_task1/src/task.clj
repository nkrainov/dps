(ns task)

(def inputN 2)
(def inputList (list "a", "b", "c"))

(defn generateInputForReduce
  "generate input for reduce"
  [list n]
  (repeat n list)
  )

(defn generateNextList
  [word list]
  (map #(str word %) list)
  )

(defn filterLastLetter
  "filter elements with last letter equal second arg"
  [list letter]
  (filter #(not (= (last letter) (last %))) list)
  )

(defn reduceFunc
  "reduce func"
  [acc x]
  (mapcat #(generateNextList % (filterLastLetter x %)) acc) ;на каждое слово в аккумуляторе накидываем новый список и конкатим их
  )

(println (reduce reduceFunc (generateInputForReduce inputList inputN)))