package Lt23_24_25Collection;



public class Students implements Comparable<Students>{
    public  int age ;
    public String name;
    public int weight;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public Students(int age, String name, int weight) {
        this.age = age;
        this.name = name;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "Students{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", weight=" + weight +
                '}';
    }

    @Override
    public int compareTo(Students that) {
        // this method is called for the current object.
        //we will define our sorting logic here
        //soring on the basis of age
        if (this.age == that.age){
            return this.name.compareTo(that.name);
        }
        return this.age - that.age;
    }


}
