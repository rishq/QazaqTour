package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ioa {
    public final tfw a;
    public final Executor b;

    public ioa(tfw tfwVar, Executor executor) {
        this.a = tfwVar;
        this.b = executor;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ioa) && this.a == ((ioa) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
