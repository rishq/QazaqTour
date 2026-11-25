package defpackage;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class eq30 {
    public final int a;
    public final Uri[] b;
    public final o040[] c;
    public final int[] d;
    public final long[] e;
    public final String[] f;

    static {
        int i = vi50.a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
    }

    public eq30(int i, int[] iArr, o040[] o040VarArr, long[] jArr, String[] strArr) {
        Uri uri;
        int length = iArr.length;
        int length2 = o040VarArr.length;
        int i2 = 0;
        i150.d(length == length2);
        this.a = i;
        this.d = iArr;
        this.c = o040VarArr;
        this.e = jArr;
        this.b = new Uri[length2];
        while (true) {
            Uri[] uriArr = this.b;
            if (i2 >= uriArr.length) {
                this.f = strArr;
                return;
            }
            o040 o040Var = o040VarArr[i2];
            if (o040Var == null) {
                uri = null;
            } else {
                vx30 vx30Var = o040Var.b;
                vx30Var.getClass();
                uri = vx30Var.a;
            }
            uriArr[i2] = uri;
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || eq30.class != obj.getClass()) {
            return false;
        }
        eq30 eq30Var = (eq30) obj;
        return this.a == eq30Var.a && Arrays.equals(this.c, eq30Var.c) && Arrays.equals(this.d, eq30Var.d) && Arrays.equals(this.e, eq30Var.e) && Arrays.equals(this.f, eq30Var.f);
    }

    public final int hashCode() {
        return (((Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + ((Arrays.hashCode(this.c) + (((this.a * 31) - 1) * 961)) * 31)) * 31)) * 29791) + Arrays.hashCode(this.f)) * 31;
    }
}
