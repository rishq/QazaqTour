package defpackage;

import androidx.media3.common.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface jbz {
    void a(long j, int i, int i2, int i3, ibz ibzVar);

    void b(lop lopVar, int i, int i2);

    default int c(s88 s88Var, int i, boolean z) {
        return e(s88Var, i, z);
    }

    void d(a aVar);

    int e(s88 s88Var, int i, boolean z);

    default void g(int i, lop lopVar) {
        b(lopVar, i, 0);
    }

    default void f(long j) {
    }
}
