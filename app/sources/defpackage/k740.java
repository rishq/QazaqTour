package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class k740 {
    public static final k740 b = new k740(new eq30[0]);
    public static final eq30 c;
    public final eq30[] a;

    static {
        eq30 eq30Var = new eq30(-1, new int[0], new o040[0], new long[0], new String[0]);
        int[] iArr = eq30Var.d;
        int length = iArr.length;
        int iMax = Math.max(0, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        long[] jArr = eq30Var.e;
        int length2 = jArr.length;
        int iMax2 = Math.max(0, length2);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax2);
        Arrays.fill(jArrCopyOf, length2, iMax2, -9223372036854775807L);
        c = new eq30(0, iArrCopyOf, (o040[]) Arrays.copyOf(eq30Var.c, 0), jArrCopyOf, (String[]) Arrays.copyOf(eq30Var.f, 0));
        int i = vi50.a;
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    public k740(eq30[] eq30VarArr) {
        this.a = eq30VarArr;
    }

    public final eq30 a(int i) {
        return i < 0 ? c : this.a[i];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k740.class != obj.getClass()) {
            return false;
        }
        int i = vi50.a;
        return Arrays.equals(this.a, ((k740) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a) + 961;
    }

    public final String toString() {
        return "AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[])";
    }
}
