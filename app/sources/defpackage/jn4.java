package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jn4 {
    public final evd a;
    public final evd b;
    public final boolean c;

    public jn4(evd evdVar, evd evdVar2, boolean z) {
        evdVar.getClass();
        evdVar2.getClass();
        this.a = evdVar;
        this.b = evdVar2;
        this.c = z;
        evdVar2.a.c();
    }

    public static final String c(evd evdVar) {
        String str = evdVar.a.a;
        return StringsKt.M(str, '/') ? fbu.d('`', "`", str) : str;
    }

    public final evd a() {
        evd evdVar = this.a;
        boolean zC = evdVar.a.c();
        evd evdVar2 = this.b;
        if (zC) {
            return evdVar2;
        }
        return new evd(evdVar.a.a + CoreConstants.DOT + evdVar2.a.a);
    }

    public final String b() {
        evd evdVar = this.a;
        boolean zC = evdVar.a.c();
        evd evdVar2 = this.b;
        if (zC) {
            return c(evdVar2);
        }
        return c.r(evdVar.a.a, CoreConstants.DOT, '/') + "/" + c(evdVar2);
    }

    public final jn4 d(ckl cklVar) {
        cklVar.getClass();
        return new jn4(this.a, this.b.a(cklVar), this.c);
    }

    public final jn4 e() {
        evd evdVarB = this.b.b();
        if (evdVarB.a.c()) {
            return null;
        }
        return new jn4(this.a, evdVarB, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jn4)) {
            return false;
        }
        jn4 jn4Var = (jn4) obj;
        return Intrinsics.f(this.a, jn4Var.a) && Intrinsics.f(this.b, jn4Var.b) && this.c == jn4Var.c;
    }

    public final ckl f() {
        return this.b.a.g();
    }

    public final boolean g() {
        return !this.b.b().a.c();
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        boolean zC = this.a.a.c();
        String strB = b();
        return zC ? "/".concat(strB) : strB;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public jn4(evd evdVar, ckl cklVar) {
        this(evdVar, ta20.Y(cklVar), false);
        evdVar.getClass();
        cklVar.getClass();
        evd evdVar2 = evd.c;
    }
}
