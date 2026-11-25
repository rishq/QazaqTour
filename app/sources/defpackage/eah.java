package defpackage;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class eah {
    public final short a;
    public final boolean b;
    public Object[] c = new Object[8];
    public int[] d;
    public int e;

    public eah(b9h b9hVar) {
        this.a = b9hVar.n;
        this.b = b9hVar.m;
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        this.d = iArr;
        this.e = -1;
    }

    public final String a() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.e + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = this.c[i2];
            if (obj instanceof emv) {
                emv emvVar = (emv) obj;
                boolean zF = Intrinsics.f(emvVar.b(), aex.v);
                int[] iArr = this.d;
                if (!zF) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(emvVar.f(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(this.d[i2]);
                    sb.append("]");
                }
            } else if (obj == evg.l) {
                sb.append("[<debug info disabled>]");
            } else if (obj != jy9.y) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    public final void b() {
        int i = this.e * 2;
        this.c = Arrays.copyOf(this.c, i);
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = -1;
        }
        t52.i(this.d, 0, 0, iArr, 14);
        this.d = iArr;
    }

    public final String toString() {
        return a();
    }
}
