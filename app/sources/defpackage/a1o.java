package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a1o {
    public static final a1o c = new a1o(false, null);
    public static final a1o d = new a1o(true, null);
    public final boolean a;
    public final z0o b;

    static {
        isg.H(new z4x[0]);
        isg.H(new ua4[0]);
        isg.H(new ua4[0]);
        isg.H(new ua4[0]);
        isg.H(new String[0]);
        isg.H(new String[0]);
        isg.H(new String[0]);
        isg.H(new String[0]);
    }

    public a1o(boolean z, z0o z0oVar) {
        this.a = z;
        this.b = z0oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1o)) {
            return false;
        }
        a1o a1oVar = (a1o) obj;
        return this.a == a1oVar.a && Intrinsics.f(this.b, a1oVar.b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        z0o z0oVar = this.b;
        return iHashCode + (z0oVar == null ? 0 : z0oVar.hashCode());
    }

    public final String toString() {
        return "OfflineMapDataViewState(isLoading=" + this.a + ", snapshot=" + this.b + ")";
    }
}
