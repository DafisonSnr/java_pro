public class Student  extends Person{
    String course = "Java fullstack";

    public String study() {
        String str = "My name is: " + name +  " and email is: " +email;

        return str.concat("; I am studying " + course );
    }

//    public void humanCanDo() {
//       walk();
//       talk();
//    }

}


