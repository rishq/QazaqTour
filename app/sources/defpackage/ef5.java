package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ef5 {
    public final Object a;
    public final m64 b;
    public final y3e c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ ef5(Object obj, m64 m64Var, y3e y3eVar, Throwable th, int i) {
        this(obj, (i & 2) != 0 ? null : m64Var, (i & 4) != 0 ? null : y3eVar, (Object) null, (i & 16) != 0 ? null : th);
    }

    public static ef5 a(ef5 ef5Var, m64 m64Var, Throwable th, int i) {
        Object obj = ef5Var.a;
        if ((i & 2) != 0) {
            m64Var = ef5Var.b;
        }
        m64 m64Var2 = m64Var;
        y3e y3eVar = ef5Var.c;
        Object obj2 = ef5Var.d;
        if ((i & 16) != 0) {
            th = ef5Var.e;
        }
        return new ef5(obj, m64Var2, y3eVar, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ef5)) {
            return false;
        }
        ef5 ef5Var = (ef5) obj;
        return Intrinsics.f(this.a, ef5Var.a) && Intrinsics.f(this.b, ef5Var.b) && Intrinsics.f(this.c, ef5Var.c) && Intrinsics.f(this.d, ef5Var.d) && Intrinsics.f(this.e, ef5Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        m64 m64Var = this.b;
        int iHashCode2 = (iHashCode + (m64Var == null ? 0 : m64Var.hashCode())) * 31;
        y3e y3eVar = this.c;
        int iHashCode3 = (iHashCode2 + (y3eVar == null ? 0 : y3eVar.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public ef5(Object obj, m64 m64Var, y3e y3eVar, Object obj2, Throwable th) {
        this.a = obj;
        this.b = m64Var;
        this.c = y3eVar;
        this.d = obj2;
        this.e = th;
    }
}
