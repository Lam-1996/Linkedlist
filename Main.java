//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MyList ml=new MyList();
        ml.add(1);
        ml.add(2);
        ml.add(3);
        ml.add(4);
        ml.traverse();;
        ml.deleteFirst();
        System.out.println("Danh sách sau khi xóa phần tử đầu");
        ml.traverse();
        ml.deleteLast();
        System.out.println("Danh sách sau khi xóa phần tử cuối");
        ml.traverse();
    }
}



