import java.util.HashMap;

class SecondmostFreq {
    public static void main(String[] args) {
        int[] arr={1,2,2,3,3,3,4,4};
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int num:arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int maxFrequency=0;
        int secondFrequency=-1;
        int maxElement=-1;
        int secondMaxElement=-1;
        for(int key:map.keySet()){
            int frequency=map.get(key);
            if(frequency>maxFrequency){
                secondFrequency=maxFrequency;
                secondMaxElement=maxElement;
                maxFrequency=frequency;
                maxElement=key;
            }
            else if(frequency==maxFrequency){
                maxElement=Math.min(maxElement,key);
            }
            else if(frequency<maxFrequency&&frequency>secondFrequency){
                secondFrequency=frequency;
                secondMaxElement=key;
            }
            else if(frequency==secondFrequency){
                secondMaxElement=Math.min(secondMaxElement,key);
            
            }
        

        }
        System.out.println(secondMaxElement);


    }

    
}


