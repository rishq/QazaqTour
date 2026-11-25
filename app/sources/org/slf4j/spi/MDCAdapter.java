package org.slf4j.spi;

import java.util.Deque;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface MDCAdapter {
    void clear();

    void clearDequeByKey(String str);

    String get(String str);

    Map<String, String> getCopyOfContextMap();

    Deque<String> getCopyOfDequeByKey(String str);

    String popByKey(String str);

    void pushByKey(String str, String str2);

    void put(String str, String str2);

    void remove(String str);

    void setContextMap(Map<String, String> map);
}
