package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface zej extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    default void close() {
        shutdown().b();
    }

    void e1(ri6 ri6Var, j1v j1vVar);

    default se5 forceFlush() {
        return se5.e;
    }

    default se5 shutdown() {
        return forceFlush();
    }
}
