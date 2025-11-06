package com.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.poi.openxml4j.exceptions.InvalidOperationException;
import org.jetbrains.annotations.NotNull;

@SuppressWarnings ({ "unchecked" })
public class ObjectUtil {
    public static Object get(Object obj, String key) {
        return getOrDefault(obj, key, null);
    }

    public static Object getOrDefault(Object obj, String key, Object defaultValue) {
        return getOrDefault(obj, getKeyAsList(key), defaultValue);
    }

    public static Object getOrDefault(Object obj, List<Object> keys, Object defaultValue) {
        return getOrDefault(obj, keys.toArray(), defaultValue);
    }

    public static Object getOrDefault(Object obj, Object[] keys, Object defaultValue) {
        Object innerObj = obj;
        for (Object key : keys) {
            if (innerObj instanceof Map) {
                if (!((Map<Object, Object>) innerObj).containsKey(key)) {
                    return defaultValue;
                }
                innerObj = ((Map<Object, Object>) innerObj).get(key);
            } else if (innerObj instanceof List) {
                if (!(key instanceof Integer) && !(key instanceof String && NumberUtils.isDigits((String) key))) {
                    throw new InvalidOperationException(
                            String.format("%s needs to be an integer since it's corresponding object is a List/Array", key));
                }
                int index = key instanceof Integer ? (Integer) key : NumberUtils.createInteger((String) key);
                if (index >= ((List<Object>) innerObj).size()) {
                    throw new IndexOutOfBoundsException();
                }
                innerObj = ((List<Object>) innerObj).get(index);
            } else {
                return defaultValue;
            }
        }
        return innerObj;
    }

    public static void put(Object obj, String key, Object value) {
        put(obj, getKeyAsList(key), value);
    }

    public static void put(Object obj, List<Object> keys, Object value) {
        Object innerObj = obj;
        for (int i = 0; i < keys.size() - 1; ++i) {
            Object key = keys.get(i);
            if (innerObj instanceof Map) {
                Map<Object, Object> innerMap = (Map<Object, Object>) innerObj;
                if (!innerMap.containsKey(key)) {
                    if (keys.get(i + 1) instanceof Integer || (keys.get(i + 1) instanceof String && NumberUtils.isDigits((String) keys.get(i + 1)))) {
                        innerMap.put(key, new ArrayList<>());
                    } else {
                        innerMap.put(key, new HashMap<>());
                    }
                }
                innerObj = innerMap.get(key);
            } else if (innerObj instanceof List) {
                if (!(key instanceof Integer) && !(key instanceof String && NumberUtils.isDigits((String) key))) {
                    throw new InvalidOperationException(
                            String.format("%s needs to be an integer since it's corresponding object is a List/Array", key));
                }
                int index = key instanceof Integer ? (Integer) key : NumberUtils.createInteger((String) key);
                if (index >= ((List<Object>) innerObj).size()) {
                    throw new IndexOutOfBoundsException();
                }
                innerObj = ((List<Object>) innerObj).get(index);
            } else {
                throw new InvalidOperationException("Unhandled type of object found " + innerObj.getClass().getName());
            }
        }

        Object lastKey = keys.get(keys.size() - 1);
        if (innerObj instanceof Map) {
            ((Map<Object, Object>) innerObj).put(lastKey, value);
        } else if (innerObj instanceof List) {
            int index = lastKey instanceof Integer ? (Integer) lastKey : NumberUtils.createInteger((String) lastKey);
            List<Object> innerList = ((List<Object>) innerObj);
            if (index >= innerList.size()) {
                throw new IndexOutOfBoundsException();
            }
            innerList.set(index, value);
        } else {
            throw new InvalidOperationException("Object doesn't exist");
        }
    }

    @NotNull
    private static List<Object> getKeyAsList(String key) {
        Pattern arrayPattern = Pattern.compile("^(.*?)\\[(\\d+)\\]$");
        return Arrays.stream(key.split("\\.")).flatMap(k -> {
            Matcher matcher = arrayPattern.matcher(k);
            return matcher.matches() ? Stream.of(matcher.group(1), matcher.group(2)) : Stream.of(k);
        }).collect(Collectors.toList());
    }
}
