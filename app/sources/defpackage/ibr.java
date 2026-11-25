package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ibr {
    public final kbr a;
    public final fr10 b;

    public ibr(kbr kbrVar, fr10 fr10Var) {
        fr10Var.getClass();
        this.a = kbrVar;
        this.b = fr10Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ibr)) {
            return false;
        }
        ibr ibrVar = (ibr) obj;
        return this.a.equals(ibrVar.a) && Intrinsics.f(this.b, ibrVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LoginInfo(user=" + this.a + ", userAuth=" + this.b + ")";
    }
}
