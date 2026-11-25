package defpackage;

import io.ktor.sse.ServerSentEventKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rjf {
    public static final cs3 d;
    public static final cs3 e;
    public static final cs3 f;
    public static final cs3 g;
    public static final cs3 h;
    public static final cs3 i;
    public final cs3 a;
    public final cs3 b;
    public final int c;

    static {
        cs3 cs3Var = cs3.e;
        d = hct.s(ServerSentEventKt.COLON);
        e = hct.s(":status");
        f = hct.s(":method");
        g = hct.s(":path");
        h = hct.s(":scheme");
        i = hct.s(":authority");
    }

    public rjf(cs3 cs3Var, cs3 cs3Var2) {
        cs3Var.getClass();
        cs3Var2.getClass();
        this.a = cs3Var;
        this.b = cs3Var2;
        this.c = cs3Var2.d() + cs3Var.d() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rjf)) {
            return false;
        }
        rjf rjfVar = (rjf) obj;
        return Intrinsics.f(this.a, rjfVar.a) && Intrinsics.f(this.b, rjfVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return this.a.r() + ": " + this.b.r();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public rjf(String str, String str2) {
        this(hct.s(str), hct.s(str2));
        str.getClass();
        str2.getClass();
        cs3 cs3Var = cs3.e;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public rjf(cs3 cs3Var, String str) {
        this(cs3Var, hct.s(str));
        cs3Var.getClass();
        str.getClass();
        cs3 cs3Var2 = cs3.e;
    }
}
