package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cv {
    public final tfg a;
    public final qpy b;

    public cv(ppy ppyVar, int i) {
        this(isg.H(new oo[0]), (i & 2) != 0 ? new opy() : ppyVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cv)) {
            return false;
        }
        cv cvVar = (cv) obj;
        return Intrinsics.f(this.a, cvVar.a) && Intrinsics.f(this.b, cvVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "AdsViewState(requests=" + this.a + ", buttonText=" + this.b + ")";
    }

    public cv(tfg tfgVar, qpy qpyVar) {
        qpyVar.getClass();
        this.a = tfgVar;
        this.b = qpyVar;
    }
}
