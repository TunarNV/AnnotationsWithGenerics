package user.serviceimpl;

import user.annotations.Ignore;
import user.service.IShowIgnoreCase;

import java.lang.reflect.Field;

public class ShowIgnoreCaseImpl implements IShowIgnoreCase {
    @Override
    public <T> T ShowIgnoreCase(T obj) throws IllegalAccessException {
        for (Field field : obj.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            Object value = field.get(obj);
            if (!field.isAnnotationPresent(Ignore.class)) {
                if (value == null) {
                    throw new RuntimeException(field.getName() + " cannot be null!");
                }
                if (field.getType() == String.class) {
                    String string = (String) value;
                    if (string != null) {
                        field.set(obj, string.toUpperCase());
                    }
                }
            }
        }
        return obj;
    }

    @Override
    public <T> void ShowIgnoreCase(T... objs) throws IllegalAccessException {
        for (T obj : objs) {
            ShowIgnoreCase(obj);
        }
    }
}
