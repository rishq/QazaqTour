package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class a3n<T> {
    public static final z2n Companion = new z2n();
    public static final xvh[] f = {null, myh.a(f2i.PUBLICATION, new m4m((byte) 29)), null, null, null};
    public static final qjq g;
    public final String a;
    public final i3n b;
    public final Object c;
    public final g2n d;
    public final f3n e;

    static {
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.nigel.model.NigelStatusApiModel", null, 5);
        qjqVar.k("task_id", false);
        qjqVar.k("state", false);
        qjqVar.k("result", true);
        qjqVar.k("failure", true);
        qjqVar.k("progress", true);
        g = qjqVar;
    }

    public /* synthetic */ a3n(int i, String str, i3n i3nVar, Object obj, g2n g2nVar, f3n f3nVar) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, g);
            throw null;
        }
        this.a = str;
        this.b = i3nVar;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = obj;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = g2nVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = f3nVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a3n)) {
            return false;
        }
        a3n a3nVar = (a3n) obj;
        return Intrinsics.f(this.a, a3nVar.a) && this.b == a3nVar.b && Intrinsics.f(this.c, a3nVar.c) && Intrinsics.f(this.d, a3nVar.d) && Intrinsics.f(this.e, a3nVar.e);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Object obj = this.c;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        g2n g2nVar = this.d;
        int iHashCode3 = (iHashCode2 + (g2nVar == null ? 0 : g2nVar.hashCode())) * 31;
        f3n f3nVar = this.e;
        return iHashCode3 + (f3nVar != null ? f3nVar.hashCode() : 0);
    }

    public final String toString() {
        return "NigelStatusApiModel(taskId=" + this.a + ", state=" + this.b + ", result=" + this.c + ", failure=" + this.d + ", progress=" + this.e + ")";
    }
}
