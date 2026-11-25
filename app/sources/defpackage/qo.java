package defpackage;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qo {
    public final int a;
    public final Uri[] b;
    public final hqk[] c;
    public final int[] d;
    public final long[] e;
    public final String[] f;
    public final ro[] g;

    static {
        cy3.p(0, 1, 2, 3, 4);
        cy3.p(5, 6, 7, 8, 9);
        va20.L(10);
        va20.L(11);
    }

    public qo(int i, int[] iArr, hqk[] hqkVarArr, long[] jArr, String[] strArr, ro[] roVarArr) {
        Uri uri;
        int i2 = 0;
        ln1.w(iArr.length == hqkVarArr.length);
        ln1.w(iArr.length == roVarArr.length);
        this.a = i;
        this.d = iArr;
        this.c = hqkVarArr;
        this.e = jArr;
        this.b = new Uri[hqkVarArr.length];
        while (true) {
            Uri[] uriArr = this.b;
            if (i2 >= uriArr.length) {
                this.f = strArr;
                this.g = roVarArr;
                return;
            }
            hqk hqkVar = hqkVarArr[i2];
            if (hqkVar == null) {
                uri = null;
            } else {
                eqk eqkVar = hqkVar.b;
                eqkVar.getClass();
                uri = eqkVar.a;
            }
            uriArr[i2] = uri;
            i2++;
        }
    }

    public final int a(int i) {
        int i2;
        int i3 = i + 1;
        while (true) {
            int[] iArr = this.d;
            if (i3 >= iArr.length || (i2 = iArr[i3]) == 0 || i2 == 1) {
                break;
            }
            i3++;
        }
        return i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qo.class != obj.getClass()) {
            return false;
        }
        qo qoVar = (qo) obj;
        return this.a == qoVar.a && Arrays.equals(this.c, qoVar.c) && Arrays.equals(this.d, qoVar.d) && Arrays.equals(this.e, qoVar.e) && Arrays.equals(this.f, qoVar.f) && Arrays.equals(this.g, qoVar.g);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.g) + ((((Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + ((Arrays.hashCode(this.c) + (((this.a * 31) - 1) * 961)) * 31)) * 31)) * 29791) + Arrays.hashCode(this.f)) * 31)) * 31;
    }
}
