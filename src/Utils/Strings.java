package Utils;

public class Strings {
    private String[] data;
    private int size;

    public Strings() {
        data = new String[4];
        size = 0;
    }

    public void add(String value) {
        if (size == data.length) {
            expand();
        }
        data[size++] = value;
    }

    private void expand() {
        String[] newData = new String[data.length * 2];
        for (int i = 0; i < data.length; i++) {
            newData[i] = data[i];
        }
        data = newData;
    }

    public String get(int index) {
        return data[index];
    }

    public int size(){
        return size;
    }

    @Override
    public String toString(){
        StringBuilder strbld = new StringBuilder();
        for (int i = 0; i < size; i++){
            strbld.append(data[i]);
            if (i < size -1 ) {
                strbld.append(" ");
            }
        }
        return strbld.toString();
    }
}
