package eni.encheres.exception;

import java.util.ArrayList;
import java.util.List;

public class BusinessException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private List<String> keys = new ArrayList<>();

    public BusinessException() {
        super();
    }

    public BusinessException(String message) {
        super(message);
    }

    public void addKey(String key) {
        keys.add(key);
    }

    public List<String> getKeys() {
        return keys;
    }
}
