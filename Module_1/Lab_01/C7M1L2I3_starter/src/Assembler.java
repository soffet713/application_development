public class Assembler {
    /* declare these private instance variables: cpu, ram, storage and graphicsCard.*/
    private String cpu;
    private String ram;
    private String storage;
    private String graphicsCard;

    /* Add a constructor method for this class by using the Generate option from the menu that pops up on right-click.*/
    /* similarly, add getters for all instance variables.*/

    Assembler(Builder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.graphicsCard = builder.graphicsCard;
    }

    public String getCpu() {
        return cpu;
    }

    public String getRam() {
        return ram;
    }

    public String getStorage() {
        return storage;
    }

    public String getGraphicsCard() {
        return graphicsCard;
    }

    public static class Builder {
        private String cpu;
        /* declare the same private instance variables: cpu, ram, storage and graphicsCard.*/
        private String ram;
        private String storage;
        private String graphicsCard;
        /* Define setter methods for these instance variables.The setCpu() method is given below.
           Follow the same to add setRam(), setStorage() and setGraphicsCard() methods*/
        public Builder setCpu(String cpu) {
            this.cpu = cpu;
            return this;
        }

        public Builder setRam(String ram) {
            this.ram = ram;
            return this;
        }

        public Builder setStorage(String storage) {
            this.storage = storage;
            return this;
        }

        public Builder setGraphicsCard(String graphicsCard) {
            this.graphicsCard = graphicsCard;
            return this;
        }
        /* Define build() method that returns an object of Assembler class*/
        public Assembler build() {
            return new Assembler(this);
        }
    }

}



