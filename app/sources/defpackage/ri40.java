package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ri40 {
    public final int a;
    public final String b;
    public final int c;
    public final r670[] d;
    public int e;

    static {
        int i = vi50.a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public ri40(String str, r670... r670VarArr) {
        int length = r670VarArr.length;
        int i = 1;
        i150.d(length > 0);
        this.b = str;
        this.d = r670VarArr;
        this.a = length;
        int iB = x540.b(r670VarArr[0].m);
        this.c = iB == -1 ? x540.b(r670VarArr[0].l) : iB;
        String str2 = r670VarArr[0].d;
        str2 = (str2 == null || str2.equals("und")) ? "" : str2;
        int i2 = r670VarArr[0].f | 16384;
        while (true) {
            r670[] r670VarArr2 = this.d;
            if (i >= r670VarArr2.length) {
                return;
            }
            String str3 = r670VarArr2[i].d;
            boolean zEquals = str2.equals((str3 == null || str3.equals("und")) ? "" : str3);
            r670[] r670VarArr3 = this.d;
            if (!zEquals) {
                a("languages", i, r670VarArr3[0].d, r670VarArr3[i].d);
                return;
            } else {
                if (i2 != (r670VarArr3[i].f | 16384)) {
                    a("role flags", i, Integer.toBinaryString(r670VarArr3[0].f), Integer.toBinaryString(this.d[i].f));
                    return;
                }
                i++;
            }
        }
    }

    public static void a(String str, int i, String str2, String str3) {
        StringBuilder sbW = rr4.w("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        sbW.append(str3);
        sbW.append("' (track ");
        sbW.append(i);
        sbW.append(")");
        uwm.R("TrackGroup", "", new IllegalStateException(sbW.toString()));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ri40.class == obj.getClass()) {
            ri40 ri40Var = (ri40) obj;
            if (this.b.equals(ri40Var.b) && Arrays.equals(this.d, ri40Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.d) + ((this.b.hashCode() + 527) * 31);
        this.e = iHashCode;
        return iHashCode;
    }
}
