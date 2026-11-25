package com.mapbox.bindgen;

import java.util.HashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class HashMapKeyValueExtractor {
    private final Object[] keys;
    private final Object[] values;

    public HashMapKeyValueExtractor(HashMap<Object, Object> map) {
        Set<Object> setKeySet = map.keySet();
        int size = setKeySet.size();
        this.keys = new Object[size];
        this.values = new Object[size];
        int i = 0;
        for (Object obj : setKeySet) {
            this.keys[i] = obj;
            this.values[i] = map.get(obj);
            i++;
        }
    }

    public Object[] getKeys() {
        return this.keys;
    }

    public Object[] getValues() {
        return this.values;
    }
}
