package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u4l extends r9g {
    public final int b;
    public final int c;
    public final int d;
    public final int[] e;
    public final int[] f;

    public u4l(int[] iArr, int i, int i2, int[] iArr2, int i3) {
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
        if (obj == null || u4l.class != obj.getClass()) {
            return false;
        }
        u4l u4lVar = (u4l) obj;
        return this.b == u4lVar.b && this.c == u4lVar.c && this.d == u4lVar.d && Arrays.equals(this.e, u4lVar.e) && Arrays.equals(this.f, u4lVar.f);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f) + ((Arrays.hashCode(this.e) + ((((((527 + this.b) * 31) + this.c) * 31) + this.d) * 31)) * 31);
    }
}
