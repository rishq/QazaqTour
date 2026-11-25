package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yvw implements Cloneable {
    public /* synthetic */ boolean b;
    public /* synthetic */ int[] c;
    public /* synthetic */ Object[] d;
    public /* synthetic */ int e;

    public yvw(int i) {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.c = new int[i5];
        this.d = new Object[i5];
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final yvw clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        yvw yvwVar = (yvw) objClone;
        yvwVar.c = (int[]) this.c.clone();
        yvwVar.d = (Object[]) this.d.clone();
        return yvwVar;
    }

    public final int b(int i) {
        if (this.b) {
            ut3.q0(this);
        }
        return this.c[i];
    }

    public final void c(int i, Object obj) {
        int iM = ln1.m(this.e, i, this.c);
        if (iM >= 0) {
            this.d[iM] = obj;
            return;
        }
        int i2 = ~iM;
        int i3 = this.e;
        if (i2 < i3) {
            Object[] objArr = this.d;
            if (objArr[i2] == ut3.b) {
                this.c[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.b && i3 >= this.c.length) {
            ut3.q0(this);
            i2 = ~ln1.m(this.e, i, this.c);
        }
        int i4 = this.e;
        if (i4 >= this.c.length) {
            int i5 = (i4 + 1) * 4;
            for (int i6 = 4; i6 < 32; i6++) {
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
            }
            int i8 = i5 / 4;
            this.c = Arrays.copyOf(this.c, i8);
            this.d = Arrays.copyOf(this.d, i8);
        }
        int i9 = this.e;
        if (i9 - i2 != 0) {
            int[] iArr = this.c;
            int i10 = i2 + 1;
            t52.f(iArr, i10, i2, iArr, i9);
            Object[] objArr2 = this.d;
            t52.d(i10, i2, this.e, objArr2, objArr2);
        }
        this.c[i2] = i;
        this.d[i2] = obj;
        this.e++;
    }

    public final int d() {
        if (this.b) {
            ut3.q0(this);
        }
        return this.e;
    }

    public final Object e(int i) {
        if (this.b) {
            ut3.q0(this);
        }
        Object[] objArr = this.d;
        if (i < objArr.length) {
            return objArr[i];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final String toString() {
        if (d() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.e * 28);
        sb.append(CoreConstants.CURLY_LEFT);
        int i = this.e;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(b(i2));
            sb.append('=');
            Object objE = e(i2);
            if (objE != this) {
                sb.append(objE);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append(CoreConstants.CURLY_RIGHT);
        return sb.toString();
    }
}
