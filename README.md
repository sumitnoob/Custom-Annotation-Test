CampusBoot - Java Reflection & Custom Annotations
Student ID: IT24045

Files
  Component.java, Value.java, Range.java, Route.java   (Part A - annotations)
  Container.java                                       (Part B - IoC + value injection)
  Validator.java                                       (Part C - @Range validator)
  Router.java                                          (Part D - @Route dispatcher)
  GradeController.java, ReportPrinter.java,
  Student.java, Main.java                              (starter code; only change: import java.util.*; in Main.java)
  answers.txt                                          (Part E - reflection answers)

How to compile and run (Java 11+, no external libraries)
  javac *.java
  java Main

Design note
  @Route declares both path() and value() (default ""). The spec calls for path(), but the starter
  code uses the shorthand @Route("/hello"), which only compiles if an element is named value.
  Router accepts either form.

Expected output
  [Container] Registered: gradeController (GradeController)
  [Container] Skipped: ReportPrinter (no @Component)
  [Container] Injected: app.name -> GradeController.appName
  [Container] Injected: app.passMark -> GradeController.passMark
  --- Validation ---
  VIOLATION: score - Score must be between 0 and 100 (actual: 120)
  OK
  VIOLATION: semester - Value out of range (actual: 15)
  --- Routing ---
  [Router] /hello -> Welcome to CampusBoot
  [Router] /status -> Pass mark is 40
  [Router] /unknown -> 404 Not Found: /unknown
