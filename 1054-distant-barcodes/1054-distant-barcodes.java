class Solution {
    public int[] rearrangeBarcodes(int[] barcodes) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(b[1],a[1])
        );

        Map<Integer,Integer> m = new HashMap<>();
        for(int i:barcodes){
            m.put(i,m.getOrDefault(i,0)+1);
        }

        for(Map.Entry<Integer,Integer> entry: m.entrySet()){
            pq.add(new int[]{entry.getKey(),entry.getValue()});
        }
        int index = 0;
        int[] barcode = new int[barcodes.length];
        while(pq.size()>=2){
            barcode[index++] = pq.peek()[0];
            int[] x = pq.poll();

            barcode[index++] = pq.peek()[0];
            int[] y = pq.poll();

            if(x[1]-1>0)
            pq.add(new int[]{x[0],x[1]-1});

           
            if(y[1]-1>0)
            pq.add(new int[]{y[0],y[1]-1});
        }
        if(!pq.isEmpty()) barcode[index] = pq.poll()[0];
        return barcode;
    }
}