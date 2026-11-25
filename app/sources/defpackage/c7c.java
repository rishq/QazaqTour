package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface c7c {
    int a(d7c d7cVar, s5d s5dVar);

    boolean b(d7c d7cVar);

    void c(long j, long j2);

    default List e() {
        ofg ofgVar = sfg.c;
        return cqs.f;
    }

    void f(e7c e7cVar);

    void release();

    default c7c d() {
        return this;
    }
}
