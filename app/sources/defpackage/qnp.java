package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qnp implements snp {
    public final String b;
    public final String c;
    public final tfg d;

    public qnp(tfg tfgVar, String str, String str2) {
        str.getClass();
        str2.getClass();
        tfgVar.getClass();
        this.b = str;
        this.c = str2;
        this.d = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qnp)) {
            return false;
        }
        qnp qnpVar = (qnp) obj;
        return Intrinsics.f(this.b, qnpVar.b) && Intrinsics.f(this.c, qnpVar.c) && Intrinsics.f(this.d, qnpVar.d);
    }

    @Override // defpackage.snp
    public final String getUid() {
        return this.b;
    }

    public final int hashCode() {
        return this.d.b.hashCode() + fbu.a(this.b.hashCode() * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("LotSize(uid=", this.b, ", name=", this.c, ", icons=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
