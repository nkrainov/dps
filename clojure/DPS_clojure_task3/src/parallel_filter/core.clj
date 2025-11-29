(ns parallel-filter.core
  (:require [clojure.test :refer [deftest is testing]]))

(defn pfilter
  ([pred coll] (pfilter pred coll 1000))
  ([pred coll chunk-size]
   (let [parts (partition-all chunk-size coll)]
     (->> parts
          (map (fn [part] (future (doall (filter pred part)))))
          (mapcat (fn [f] @f))))))

(deftest test-pfilter
  (testing "finite"
    (is (= [0 2 4 6 8]
           (vec (take 5 (pfilter even? (range))))))

    (is (= [1 3 5 7 9]
           (vec (take 5 (pfilter odd? (range))))))

    (is (= []
           (pfilter (constantly false) (range 10)))))

  (testing "infinite"
    (is (= [0 3 6 9 12]
           (vec (take 5 (pfilter #(zero? (mod % 3)) (range))))))

    (is (= [5 10 15 20 25]
           (vec (take 5 (pfilter #(zero? (mod % 5)) (iterate inc 1))))))))

(defn heavy-predicate [x]
  (Thread/sleep 1)
  (even? x))


(println(take 5 (pfilter #(zero? (mod % 3)) (range))))