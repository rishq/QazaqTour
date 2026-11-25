package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bcc {
    public final cpy a;
    public final cpy b;
    public final qdc c;
    public final boolean d;

    public bcc(cpy cpyVar, cpy cpyVar2, qdc qdcVar, boolean z) {
        cpyVar.getClass();
        cpyVar2.getClass();
        this.a = cpyVar;
        this.b = cpyVar2;
        this.c = qdcVar;
        this.d = z;
    }

    public static bcc a(bcc bccVar, boolean z) {
        cpy cpyVar = bccVar.a;
        cpy cpyVar2 = bccVar.b;
        qdc qdcVar = bccVar.c;
        bccVar.getClass();
        cpyVar.getClass();
        cpyVar2.getClass();
        qdcVar.getClass();
        return new bcc(cpyVar, cpyVar2, qdcVar, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bcc)) {
            return false;
        }
        bcc bccVar = (bcc) obj;
        return Intrinsics.f(this.a, bccVar.a) && Intrinsics.f(this.b, bccVar.b) && Intrinsics.f(this.c, bccVar.c) && this.d == bccVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + rr4.b(this.b, this.a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "FeatureBenefitsCta(text=" + this.a + ", clickLabel=" + this.b + ", action=" + this.c + ", isLoading=" + this.d + ")";
    }
}
