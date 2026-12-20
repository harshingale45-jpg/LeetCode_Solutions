class Solution {
    public List<String> fizzBuzz(int n) {
     List<String> harsh=new ArrayList<>();

       for (int i = 1; i <= n; i++) {
        if(i%3==0 && i%5==0){
            harsh.add("FizzBuzz");
        }
        else if(i%3==0){
            harsh.add("Fizz");
        }
        
        else if(i%5==0){
            harsh.add("Buzz");
        }
        else{
            harsh.add(String.valueOf(i));
        }

     }   
     return harsh;
    }
}