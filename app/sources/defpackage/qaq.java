package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class qaq implements kol {
    public static final maq Companion = new maq();
    public static final xvh[] d = {null, null, myh.a(f2i.PUBLICATION, new ryp(8))};
    public final String a;
    public final paq b;
    public final am0 c;

    public /* synthetic */ qaq(int i, String str, paq paqVar, am0 am0Var) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, laq.a.getDescriptor());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = paqVar;
        }
        if ((i & 4) == 0) {
            this.c = am0.ForYou;
        } else {
            this.c = am0Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qaq)) {
            return false;
        }
        qaq qaqVar = (qaq) obj;
        return Intrinsics.f(this.a, qaqVar.a) && Intrinsics.f(this.b, qaqVar.b) && this.c == qaqVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        paq paqVar = this.b;
        return this.c.hashCode() + ((iHashCode + (paqVar == null ? 0 : paqVar.hashCode())) * 31);
    }

    public final String toString() {
        return "PhotoStoryKey(slug=" + this.a + ", placeholder=" + this.b + ", source=" + this.c + ")";
    }

    public qaq(String str, paq paqVar, am0 am0Var) {
        am0Var.getClass();
        this.a = str;
        this.b = paqVar;
        this.c = am0Var;
    }
}
