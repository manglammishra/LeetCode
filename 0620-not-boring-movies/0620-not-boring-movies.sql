# Write your MySQL query statement below
-- SELECT movie,description,id,rating
-- FROM Cinema
-- WHERE id%2!=0 AND description!='boring' ORDER BY rating DESC;

SELECT id, movie, description, rating
FROM Cinema
WHERE id % 2 != 0
  AND description != 'boring'
ORDER BY rating DESC;