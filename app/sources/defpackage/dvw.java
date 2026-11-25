package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface dvw extends Closeable {
    void V0(ri6 ri6Var, l1v l1vVar);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    default void close() {
        shutdown().b();
    }

    default se5 forceFlush() {
        return se5.e;
    }

    void g0(l1v l1vVar);

    boolean l();

    default se5 shutdown() {
        return forceFlush();
    }

    boolean x();
}
