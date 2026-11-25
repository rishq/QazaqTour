package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cw8 {
    public final File a;
    public final aw8 b;
    public final String c;

    public cw8(File file, aw8 aw8Var) {
        this.a = file;
        this.b = aw8Var;
        nhy nhyVar = aw8Var.a;
        nhyVar.getClass();
        String strW = chj.W(nhyVar.a);
        String strW2 = chj.W(nhyVar.b);
        nhy nhyVar2 = aw8Var.b;
        nhyVar2.getClass();
        this.c = u.q(rr4.w("12/", strW, "/", strW2, "__\"12/"), chj.W(nhyVar2.a), "/", chj.W(nhyVar2.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cw8)) {
            return false;
        }
        cw8 cw8Var = (cw8) obj;
        return this.a.equals(cw8Var.a) && this.b.equals(cw8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DemModel(file=" + this.a + ", coordinates=" + this.b + ")";
    }
}
