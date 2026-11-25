package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class x2n {
    public static final w2n Companion = new w2n();
    public final String a;
    public final String b;

    public /* synthetic */ x2n(int i, String str, String str2) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, v2n.a.getDescriptor());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x2n)) {
            return false;
        }
        x2n x2nVar = (x2n) obj;
        return Intrinsics.f(this.a, x2nVar.a) && Intrinsics.f(this.b, x2nVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return u.k("NigelStartTaskApiModel(taskId=", this.a, ", runId=", this.b, ")");
    }
}
