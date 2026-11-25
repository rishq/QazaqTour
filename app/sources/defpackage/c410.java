package defpackage;

import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c410 implements s210 {
    public sc20 a() {
        return sc20.OUT_VARIANCE;
    }

    public abstract vmh b();

    public boolean c() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c410)) {
            return false;
        }
        c410 c410Var = (c410) obj;
        return c() == c410Var.c() && a() == c410Var.a() && b().equals(c410Var.b());
    }

    public final int hashCode() {
        int iHashCode = a().hashCode();
        if (t410.m(b())) {
            return (iHashCode * 31) + 19;
        }
        return (iHashCode * 31) + (c() ? 17 : b().hashCode());
    }

    public final String toString() {
        if (c()) {
            return "*";
        }
        if (a() == sc20.INVARIANT) {
            return b().toString();
        }
        return a() + ServerSentEventKt.SPACE + b();
    }

    public c410 d(bnh bnhVar) {
        return this;
    }
}
