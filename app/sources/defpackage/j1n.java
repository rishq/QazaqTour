package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j1n extends hsi {
    public final long b;
    public final String c;
    public final w9w d;

    /* JADX WARN: Illegal instructions before constructor call */
    public j1n(long j, String str, w9w w9wVar) {
        ir0 ir0Var;
        ed0 ed0VarB = zi3.B(str);
        int i = q1n.a[w9wVar.ordinal()];
        if (i == 1) {
            ir0Var = ir0.Full;
        } else if (i == 2) {
            ir0Var = ir0.Unknown;
        } else if (i == 3) {
            ir0Var = ir0.Limited;
        } else {
            if (i != 4) {
                k530.a();
                throw null;
            }
            ir0Var = ir0.Denied;
        }
        super(new yit(ed0VarB, ir0Var, j));
        this.b = j;
        this.c = str;
        this.d = w9wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1n)) {
            return false;
        }
        j1n j1nVar = (j1n) obj;
        return this.b == j1nVar.b && Intrinsics.f(this.c, j1nVar.c) && this.d == j1nVar.d;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.b) * 31;
        String str = this.c;
        return this.d.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.b, "ReviewFlowPhotoAccessGranted(trailId=", ", activityUid=", this.c);
        sbS.append(", permissionStatus=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
