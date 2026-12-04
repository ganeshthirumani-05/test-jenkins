def call(Map multi){
  echo "Name=> ${multi.name}"
  echo "Age=> ${multi.Age}"
  echo "sex=> ${multi.sex}"

  sh """
     time
     """
}
