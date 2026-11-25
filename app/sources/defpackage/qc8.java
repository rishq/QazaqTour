package defpackage;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qc8 implements uc8 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;

    public qc8(long j, String str, String str2, String str3) {
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    @Override // defpackage.uc8
    public final void a(ed8 ed8Var) {
        xd xdVar;
        ed8Var.g(this.d);
        LinkedHashMap linkedHashMap = ed8Var.m;
        String strValueOf = String.valueOf(ed8Var.j.incrementAndGet());
        String str = null;
        String str2 = this.b;
        if (str2 != null && (xdVar = (xd) linkedHashMap.get(str2)) != null) {
            str = xdVar.a;
        }
        linkedHashMap.put(this.a, new xd(this.d, strValueOf, str, this.c));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qc8)) {
            return false;
        }
        qc8 qc8Var = (qc8) obj;
        return this.a.equals(qc8Var.a) && Intrinsics.f(this.b, qc8Var.b) && Intrinsics.f(this.c, qc8Var.c) && this.d == qc8Var.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return Long.hashCode(this.d) + fbu.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("MarkSpanStart(key=", this.a, ", parentKey=", this.b, ", name=");
        sh5.t(this.d, this.c, ", timestamp=", sbW);
        sbW.append(")");
        return sbW.toString();
    }
}
