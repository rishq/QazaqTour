package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kfz {
    public final int a;
    public final gbz b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        va20.L(0);
        va20.L(1);
        va20.L(3);
        va20.L(4);
    }

    public kfz(gbz gbzVar, boolean z, int[] iArr, boolean[] zArr) {
        int i = gbzVar.a;
        this.a = i;
        boolean z2 = false;
        ln1.w(i == iArr.length && i == zArr.length);
        this.b = gbzVar;
        if (z && i > 1) {
            z2 = true;
        }
        this.c = z2;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kfz.class != obj.getClass()) {
            return false;
        }
        kfz kfzVar = (kfz) obj;
        return this.c == kfzVar.c && this.b.equals(kfzVar.b) && Arrays.equals(this.d, kfzVar.d) && Arrays.equals(this.e, kfzVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
