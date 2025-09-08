package hw;

import java.time.LocalDate;

public class HelloWorld {

  public String getMessage() {

      return "hello world";
  }

  public int getYear() {

      return LocalDate.now().getYear();
  }
}
