package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hm40 {
    public final int a;
    public final ri40 b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        int i = vi50.a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    public hm40(ri40 ri40Var, boolean z, int[] iArr, boolean[] zArr) {
        int i = ri40Var.a;
        this.a = i;
        i150.d(i == iArr.length && i == zArr.length);
        this.b = ri40Var;
        this.c = z && i > 1;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hm40.class != obj.getClass()) {
            return false;
        }
        hm40 hm40Var = (hm40) obj;
        return this.c == hm40Var.c && this.b.equals(hm40Var.b) && Arrays.equals(this.d, hm40Var.d) && Arrays.equals(this.e, hm40Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
