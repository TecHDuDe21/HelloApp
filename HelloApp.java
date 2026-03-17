public class HelloApp{
 public static void main(String[] args){
    StringBuilder s = new StringBuilder("Hello ");
    if(args.length >0){int i;
    for(i=0;args.length>i;i++){
        s.append(args[i]);
        if (i<args.length-1){
            s.append(",");
        }
    }
}
    else{
        s.append("World");
    }
    String name = s.toString();
    System.out.println(name+"!");
}
}