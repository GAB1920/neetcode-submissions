static class Singleton {
    private static Singleton instance = null;
    private String value;

    private Singleton() {
        this.value = null;

    }

    public static Singleton getInstance() {
        if(instance == null){
            instance = new Singleton();
        }
        return instance;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value ;

    }
    
}
