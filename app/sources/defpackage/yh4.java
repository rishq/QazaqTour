package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yh4 extends r9g {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final r9g[] f;

    public yh4(String str, boolean z, boolean z2, String[] strArr, r9g[] r9gVarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = r9gVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yh4.class != obj.getClass()) {
            return false;
        }
        yh4 yh4Var = (yh4) obj;
        return this.c == yh4Var.c && this.d == yh4Var.d && this.b.equals(yh4Var.b) && Arrays.equals(this.e, yh4Var.e) && Arrays.equals(this.f, yh4Var.f);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((527 + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31);
    }
}
