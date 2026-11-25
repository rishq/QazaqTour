package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lu30 extends pu30 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final pu30[] g;

    public lu30(String str, int i, int i2, long j, long j2, pu30[] pu30VarArr) {
        super("CHAP");
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.g = pu30VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lu30.class != obj.getClass()) {
            return false;
        }
        lu30 lu30Var = (lu30) obj;
        if (this.c != lu30Var.c || this.d != lu30Var.d || this.e != lu30Var.e || this.f != lu30Var.f) {
            return false;
        }
        String str = lu30Var.b;
        int i = vi50.a;
        return this.b.equals(str) && Arrays.equals(this.g, lu30Var.g);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((((((this.c + 527) * 31) + this.d) * 31) + ((int) this.e)) * 31) + ((int) this.f)) * 31);
    }
}
