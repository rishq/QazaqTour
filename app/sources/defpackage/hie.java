package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hie {
    public static final hie g = new hie(4201, 4096, 1);
    public static final hie h = new hie(1033, 1024, 1);
    public static final hie i = new hie(67, 64, 1);
    public static final hie j = new hie(19, 16, 1);
    public static final hie k = new hie(285, 256, 0);
    public static final hie l = new hie(301, 256, 1);
    public final int[] a;
    public final int[] b;
    public final iie c;
    public final short d;
    public final short e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public hie(int i2, int i3, int i4) {
        this.e = i2;
        this.d = i3;
        this.f = i4;
        this.a = new int[i3];
        this.b = new int[i3];
        int i5 = 1;
        for (int i6 = 0; i6 < i3; i6++) {
            this.a[i6] = i5;
            i5 <<= 1;
            if (i5 >= i3) {
                i5 = (i5 ^ i2 ? 1 : 0) & (i3 - 1);
            }
        }
        for (int i7 = 0; i7 < i3 - 1; i7++) {
            this.b[this.a[i7]] = i7;
        }
        this.c = new iie(this, new int[]{0});
    }

    public final int a(int i2, int i3) {
        if (i2 == 0 || i3 == 0) {
            return 0;
        }
        int[] iArr = this.b;
        return this.a[(iArr[i2] + iArr[i3]) % (this.d - 1)];
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GF(0x");
        sb.append(Integer.toHexString(this.e));
        sb.append(',');
        return rr4.p(sb, this.d, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
