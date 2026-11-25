package defpackage;

import com.google.android.gms.internal.wearable.zzbn;
import com.google.android.gms.internal.wearable.zzcp;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ul50 {
    public static final ul50 f = new ul50(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public ul50(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public final int a() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 == 0) {
                iA = n830.a(i4 << 3, qh40.p(((Long) this.c[i2]).longValue()), iA);
            } else if (i5 == 1) {
                ((Long) this.c[i2]).getClass();
                iA = n830.a(i4 << 3, 8, iA);
            } else if (i5 == 2) {
                re40 re40Var = (re40) this.c[i2];
                Logger logger = qh40.e;
                int iK = re40Var.k();
                iA = n830.a(i4 << 3, qh40.o(iK) + iK, iA);
            } else if (i5 == 3) {
                int i6 = i4 << 3;
                Logger logger2 = qh40.e;
                int iA2 = ((ul50) this.c[i2]).a();
                int iO = qh40.o(i6);
                iA = iO + iO + iA2 + iA;
            } else {
                if (i5 != 5) {
                    bwm.r(new zzcp("Protocol message tag had invalid wire type."));
                    return 0;
                }
                ((Integer) this.c[i2]).getClass();
                iA = n830.a(i4 << 3, 4, iA);
            }
        }
        this.d = iA;
        return iA;
    }

    public final void b(w030 w030Var) throws zzbn {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    ((qh40) w030Var.c).k(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    ((qh40) w030Var.c).f(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    ((qh40) w030Var.c).c(i4, (re40) obj);
                } else if (i3 == 3) {
                    ((qh40) w030Var.c).i(i4, 3);
                    ((ul50) obj).b(w030Var);
                    ((qh40) w030Var.c).i(i4, 4);
                } else {
                    if (i3 != 5) {
                        i1f.q(new zzcp("Protocol message tag had invalid wire type."));
                        return;
                    }
                    ((qh40) w030Var.c).d(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof ul50)) {
            ul50 ul50Var = (ul50) obj;
            int i = this.a;
            if (i == ul50Var.a) {
                int[] iArr = this.b;
                int[] iArr2 = ul50Var.b;
                for (int i2 = 0; i2 < i; i2++) {
                    if (iArr[i2] == iArr2[i2]) {
                    }
                }
                Object[] objArr = this.c;
                Object[] objArr2 = ul50Var.c;
                int i3 = this.a;
                for (int i4 = 0; i4 < i3; i4++) {
                    if (objArr[i4].equals(objArr2[i4])) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = i + 527;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 * 31) + i3;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return (i5 * 31) + iHashCode;
    }
}
