package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wh4 extends r9g implements vh4 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final r9g[] g;

    public wh4(String str, int i, int i2, long j, long j2, r9g[] r9gVarArr) {
        String str2;
        super("CHAP");
        ln1.w(i <= i2);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = r9gVarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                str2 = null;
                break;
            }
            r9g r9gVar = r9gVarArr[i3];
            if (r9gVar instanceof zly) {
                zly zlyVar = (zly) r9gVar;
                sfg sfgVar = zlyVar.c;
                if (zlyVar.a.equals("TIT2") && !sfgVar.isEmpty()) {
                    str2 = (String) sfgVar.get(0);
                    break;
                }
            }
            i3++;
        }
        if (str2 != null) {
            new pnh(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = r9gVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wh4.class != obj.getClass()) {
            return false;
        }
        wh4 wh4Var = (wh4) obj;
        return this.c == wh4Var.c && this.d == wh4Var.d && this.e == wh4Var.e && this.f == wh4Var.f && this.b.equals(wh4Var.b) && Arrays.equals(this.g, wh4Var.g);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((((((527 + this.c) * 31) + this.d) * 31) + ((int) this.e)) * 31) + ((int) this.f)) * 31);
    }
}
