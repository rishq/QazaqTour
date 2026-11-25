package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ac3 implements Cloneable {
    public int c = 0;
    public int[] b = new int[1];

    public final void a(boolean z) {
        c(this.c + 1);
        if (z) {
            int[] iArr = this.b;
            int i = this.c;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.c++;
    }

    public final void b(int i, int i2) {
        if (i2 < 0 || i2 > 32) {
            k530.l("Num bits must be between 0 and 32");
            return;
        }
        c(this.c + i2);
        while (i2 > 0) {
            boolean z = true;
            if (((i >> (i2 - 1)) & 1) != 1) {
                z = false;
            }
            a(z);
            i2--;
        }
    }

    public final void c(int i) {
        int[] iArr = this.b;
        if (i > (iArr.length << 5)) {
            int[] iArr2 = new int[(i + 31) / 32];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.b = iArr2;
        }
    }

    public final Object clone() {
        int[] iArr = (int[]) this.b.clone();
        int i = this.c;
        ac3 ac3Var = new ac3();
        ac3Var.b = iArr;
        ac3Var.c = i;
        return ac3Var;
    }

    public final boolean d(int i) {
        return (this.b[i / 32] & (1 << (i & 31))) != 0;
    }

    public final int e() {
        return (this.c + 7) / 8;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ac3)) {
            return false;
        }
        ac3 ac3Var = (ac3) obj;
        return this.c == ac3Var.c && Arrays.equals(this.b, ac3Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (this.c * 31);
    }

    public final String toString() {
        int i = this.c;
        StringBuilder sb = new StringBuilder((i / 8) + i + 1);
        for (int i2 = 0; i2 < this.c; i2++) {
            if ((i2 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(d(i2) ? 'X' : CoreConstants.DOT);
        }
        return sb.toString();
    }
}
