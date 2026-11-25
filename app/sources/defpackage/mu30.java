package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mu30 extends pu30 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final pu30[] f;

    public mu30(String str, boolean z, boolean z2, String[] strArr, pu30[] pu30VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = pu30VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mu30.class != obj.getClass()) {
            return false;
        }
        mu30 mu30Var = (mu30) obj;
        if (this.c != mu30Var.c || this.d != mu30Var.d) {
            return false;
        }
        String str = mu30Var.b;
        int i = vi50.a;
        return this.b.equals(str) && Arrays.equals(this.e, mu30Var.e) && Arrays.equals(this.f, mu30Var.f);
    }

    public final int hashCode() {
        return this.b.hashCode() + (((((this.c ? 1 : 0) + 527) * 31) + (this.d ? 1 : 0)) * 31);
    }
}
