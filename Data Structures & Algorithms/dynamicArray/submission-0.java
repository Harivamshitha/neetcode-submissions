class DynamicArray {
int[] arr;
int capacity;
int n;
    public DynamicArray(int capacity) {
       this.capacity=capacity;
       arr=new int[capacity];
       n=0;
    }

    public int get(int i) {
        return arr[i];
    }

    public void set(int i, int n) {
        arr[i]=n;
    }

    public void pushback(int n) {
        if(this.n==capacity)
        {
            resize();
        }
        arr[this.n]=n;
        this.n++;
    }

    public int popback() {
        int value=arr[n-1];
        n--;
        return value;
    }

    private void resize() {
        int[] temp=new int[2*capacity];
        for(int i=0;i<arr.length;i++)
        {
            temp[i]=arr[i];
        }
        arr=temp;
        capacity=2*capacity;
    }

    public int getSize() {
        return n;
    }

    public int getCapacity() {
        return capacity;
    }
}
