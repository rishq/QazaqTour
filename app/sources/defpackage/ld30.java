package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ld30 implements od30 {
    public final String a;
    public final qiw b;
    public final String c;
    public final String d;
    public final ArrayList e;

    public ld30(String str, qiw qiwVar, String str2, String str3, ArrayList arrayList) {
        str.getClass();
        this.a = str;
        this.b = qiwVar;
        this.c = str2;
        this.d = str3;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ld30)) {
            return false;
        }
        ld30 ld30Var = (ld30) obj;
        return Intrinsics.f(this.a, ld30Var.a) && this.b.equals(ld30Var.b) && Intrinsics.f(this.c, ld30Var.c) && Intrinsics.f(this.d, ld30Var.d) && this.e.equals(ld30Var.e);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return this.e.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String strQ = ghj.Q(this.a);
        StringBuilder sb = new StringBuilder("StampGrid(id=");
        sb.append(strQ);
        sb.append(", theme=");
        sb.append(this.b);
        sb.append(", eyebrow=");
        rr4.B(sb, this.c, ", headline=", this.d, ", stamps=");
        return jwo.k(")", sb, this.e);
    }
}
