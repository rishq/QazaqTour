package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qvo implements svo {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final tfg d;
    public final u8v e;

    public qvo(String str, boolean z, boolean z2, tfg tfgVar, u8v u8vVar) {
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = tfgVar;
        this.e = u8vVar;
    }

    @Override // defpackage.svo
    public final u8v b() {
        return this.e;
    }

    @Override // defpackage.svo
    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qvo)) {
            return false;
        }
        qvo qvoVar = (qvo) obj;
        return this.a.equals(qvoVar.a) && this.b == qvoVar.b && this.c == qvoVar.c && this.d.equals(qvoVar.d) && Intrinsics.f(this.e, qvoVar.e);
    }

    public final int hashCode() {
        int iB = fbu.b(jg3.b(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d.b);
        u8v u8vVar = this.e;
        return iB + (u8vVar == null ? 0 : u8vVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbR = sh5.r(this.b, "TrailList(sectionId=", a9v.a(this.a), ", ranked=", ", showMap=");
        sbR.append(this.c);
        sbR.append(", trails=");
        sbR.append(this.d);
        sbR.append(", eventProperties=");
        sbR.append(this.e);
        sbR.append(")");
        return sbR.toString();
    }
}
