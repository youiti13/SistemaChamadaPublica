package model;

/**
 * Interface simples para predicados (substitui java.util.function.Predicate)
 */
public interface Matcher<T> {
    boolean match(T dado);
}
