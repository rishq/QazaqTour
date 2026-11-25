package io.netty.util;

import io.netty.util.Constant;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface Constant<T extends Constant<T>> extends Comparable<T> {
    int id();

    String name();
}
