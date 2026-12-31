package JAVA.O6CollectionFrameWork.Iterator;

import java.util.Iterator;

public class CustomIterator {
    static void main(String[] args) {
    String[] names = {"Aditya", "Rohit", "Rohan", "Monu"};
    NameContainer container = new NameContainer(names);

    /*Iterator<String> iterator = container.iterator();
    while (iterator.hasNext()){
        System.out.print(iterator.next()+", ");
    }*/

        for (String name : container){
            System.out.println(name+", ");
        }
    }
}

class NameContainer implements Iterable<String>{
    private String[] names;
    private int size;

    public NameContainer(String[] names) {
        this.names = names;
        this.size = this.names.length;
    }

    @Override
    public Iterator<String> iterator() {

//        return new NameContainerIterator();

        return new Iterator<String>() {
            private int position = 0;

            @Override
            public boolean hasNext() {
                return position < size;
            }

            @Override
            public String next() {
                return names[position++];
            }
        };
    }

    /*private class NameContainerIterator implements Iterator<String>{

        private int position = 0;

        @Override
        public boolean hasNext() {
            return position<size;
        }

        @Override
        public String next() {
            return names[position++];
        }
    }*/
}