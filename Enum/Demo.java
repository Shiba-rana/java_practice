package Enum;
    enum Status {
        Running, Failed, Pending, Success;
    }
public class Demo {
    public static void main(String[] args) {
//        Status[] sts = Status.values();
//        for(Status s: sts) {
//            System.out.println(s);
//        }

        Status sts = Status.Success;
        // if-else
//        if(sts == Status.Running) {
//            System.out.println("Running");
//        } else if(sts == Status.Failed) {
//            System.out.println("Failed");
//        } else if(sts == Status.Pending) {
//            System.out.println("Pending");
//        } else {
//            System.out.println("Success!");
//        }

        // switch case
        switch (sts) {
            case Running:
                System.out.println("Running");
                break;
            case Failed:
                System.out.println("Failed");
                break;
            case Pending:
                System.out.println("Pending");
                break;
            default:
                System.out.println("Success!");
        }
    }
}
