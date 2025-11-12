package user.service;

public interface IShowIgnoreCase {
    <T> T ShowIgnoreCase(T obj)  throws IllegalAccessException;
    <T> void ShowIgnoreCase(T... objs) throws IllegalAccessException;
}
