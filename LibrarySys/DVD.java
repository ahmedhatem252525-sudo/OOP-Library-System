package LibrarySys;

public  class DVD extends LibraryItem{
    private int runtimeMinuts;

    public int getRuntimeMinuts() {
        return runtimeMinuts;
    }

    public void setRuntimeMinuts(int runtimeMinuts) {
        this.runtimeMinuts = runtimeMinuts;
    }
    public DVD(String title , int runtimeMinuts) {
        super(title);
        if (runtimeMinuts <= 0) {
            throw new IllegalArgumentException("runtimeMinuts must be greater than 0");
        }
        this.runtimeMinuts = runtimeMinuts;
    }

    @Override
    public String getType() {
        return "DVD";
    }@Override
    public int getLoanPeriodDays(){
        return 3;
    }
}
