package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vl00 {
    public final List a;
    public final pl00 b;
    public final tl00 c;
    public final String d;

    public vl00(List list, pl00 pl00Var, tl00 tl00Var, String str) {
        list.getClass();
        str.getClass();
        this.a = list;
        this.b = pl00Var;
        this.c = tl00Var;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vl00)) {
            return false;
        }
        vl00 vl00Var = (vl00) obj;
        return Intrinsics.f(this.a, vl00Var.a) && this.b.equals(vl00Var.b) && this.c.equals(vl00Var.c) && Intrinsics.f(this.d, vl00Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TrailVisitations(busyLabels=" + this.a + ", daily=" + this.b + ", monthly=" + this.c + ", footer=" + this.d + ")";
    }
}
