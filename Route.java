import java.lang.annotation.*;

/**
 * Maps a URL path to a method.
 * The spec asks for path(), but the starter code uses the shorthand @Route("/hello"),
 * which Java only allows when the element is named value(). So both are declared;
 * @Route("/x") and @Route(path = "/x") are both valid.
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Route {
    String path() default "";
    String value() default "";
}
