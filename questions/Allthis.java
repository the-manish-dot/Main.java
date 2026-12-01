class AllThis {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("hello world");
        sb.append(" newton");
        System.out.println("After append: " + sb);
        sb.insert(6, "Java ");
        System.out.println("After insert: " + sb);
        sb.delete(6, 11);
        System.out.println("After delete: " + sb);
        sb.reverse();
        System.out.println("After reverse: " + sb);
    }
}
