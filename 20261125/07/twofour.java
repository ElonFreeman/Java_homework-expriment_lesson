public class twofour {
    public static class filenotfound extends ioerror {
        filenotfound(String msg) {
            super(msg);
        }
    }
    public static class ioerror extends Exception {
        ioerror(String msg) {
            super(msg);
        }
    }

    public static void readfile(String path) throws filenotfound,ioerror {
        if(path.length() > 10 && path.length() < 20) {
            throw new filenotfound("file not found");
        } else if(path.length() > 20) {
            throw new ioerror("io error");
        } else {
            System.out.println("everything goes well");
        }
    }

    public static void main() {
        try {
            readfile("qqqqq");
        } catch (filenotfound e) {
            System.out.println(e.getMessage());
        } catch (ioerror e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("beginning");
        }

        try {
            readfile("qqqqqwwwwwwwwwwwwwwwwqqqqqwwwwwwww");
        } catch (filenotfound e) {
            System.out.println(e.getMessage());
        } catch (ioerror e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("beginning");
        }

        try {
            readfile("qqqwwwwwwqq");
        } catch (filenotfound e) {
            System.out.println(e.getMessage());
        } catch (ioerror e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("beginning");
        }
    }
}
