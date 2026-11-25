package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class su30 extends pu30 {
    public final int b;
    public final int c;
    public final int d;
    public final int[] e;
    public final int[] f;

    public su30(int[] iArr, int i, int i2, int[] iArr2, int i3) {
        super("MLLT");
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = iArr;
        this.f = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || su30.class != obj.getClass()) {
            return false;
        }
        su30 su30Var = (su30) obj;
        return this.b == su30Var.b && this.c == su30Var.c && this.d == su30Var.d && Arrays.equals(this.e, su30Var.e) && Arrays.equals(this.f, su30Var.f);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f) + ((Arrays.hashCode(this.e) + ((((((this.b + 527) * 31) + this.c) * 31) + this.d) * 31)) * 31);
    }
}
