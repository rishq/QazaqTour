package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x1g {
    public final j1s c;
    public int f;
    public int g;
    public int a = 4096;
    public final ArrayList b = new ArrayList();
    public rjf[] d = new rjf[8];
    public int e = 7;

    public x1g(x3g x3gVar) {
        this.c = new j1s(x3gVar);
    }

    public final int a(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = this.d.length;
            while (true) {
                length--;
                i2 = this.e;
                if (length < i2 || i <= 0) {
                    break;
                }
                rjf rjfVar = this.d[length];
                rjfVar.getClass();
                int i4 = rjfVar.c;
                i -= i4;
                this.g -= i4;
                this.f--;
                i3++;
            }
            rjf[] rjfVarArr = this.d;
            int i5 = i2 + 1;
            System.arraycopy(rjfVarArr, i5, rjfVarArr, i5 + i3, this.f);
            this.e += i3;
        }
        return i3;
    }

    public final cs3 b(int i) throws IOException {
        if (i >= 0) {
            rjf[] rjfVarArr = z1g.a;
            if (i <= rjfVarArr.length - 1) {
                return rjfVarArr[i].a;
            }
        }
        int length = this.e + 1 + (i - z1g.a.length);
        if (length >= 0) {
            rjf[] rjfVarArr2 = this.d;
            if (length < rjfVarArr2.length) {
                rjf rjfVar = rjfVarArr2[length];
                rjfVar.getClass();
                return rjfVar.a;
            }
        }
        i1f.f(i + 1, "Header index too large ");
        return null;
    }

    public final void c(rjf rjfVar) {
        this.b.add(rjfVar);
        int i = rjfVar.c;
        int i2 = this.a;
        if (i > i2) {
            rjf[] rjfVarArr = this.d;
            t52.l(0, rjfVarArr.length, null, rjfVarArr);
            this.e = this.d.length - 1;
            this.f = 0;
            this.g = 0;
            return;
        }
        a((this.g + i) - i2);
        int i3 = this.f + 1;
        rjf[] rjfVarArr2 = this.d;
        if (i3 > rjfVarArr2.length) {
            rjf[] rjfVarArr3 = new rjf[rjfVarArr2.length * 2];
            System.arraycopy(rjfVarArr2, 0, rjfVarArr3, rjfVarArr2.length, rjfVarArr2.length);
            this.e = this.d.length - 1;
            this.d = rjfVarArr3;
            rjfVarArr2 = rjfVarArr3;
        }
        int i4 = this.e;
        this.e = i4 - 1;
        rjfVarArr2[i4] = rjfVar;
        this.f++;
        this.g += i;
    }

    public final cs3 d() {
        j1s j1sVar = this.c;
        byte b = j1sVar.readByte();
        byte[] bArr = ua20.a;
        int i = b & 255;
        int i2 = 0;
        boolean z = (b & 128) == 128;
        long jE = e(i, ModuleDescriptor.MODULE_VERSION);
        if (!z) {
            return j1sVar.o0(jE);
        }
        fm3 fm3Var = new fm3();
        cb3 cb3Var = w5g.c;
        cb3 cb3Var2 = cb3Var;
        int i3 = 0;
        for (long j = 0; j < jE; j++) {
            byte b2 = j1sVar.readByte();
            byte[] bArr2 = ua20.a;
            i2 = (i2 << 8) | (b2 & 255);
            i3 += 8;
            while (i3 >= 8) {
                cb3[] cb3VarArr = (cb3[]) cb3Var2.d;
                cb3VarArr.getClass();
                cb3Var2 = cb3VarArr[(i2 >>> (i3 - 8)) & 255];
                cb3Var2.getClass();
                if (((cb3[]) cb3Var2.d) == null) {
                    fm3Var.H(cb3Var2.b);
                    i3 -= cb3Var2.c;
                    cb3Var2 = cb3Var;
                } else {
                    i3 -= 8;
                }
            }
        }
        while (i3 > 0) {
            cb3[] cb3VarArr2 = (cb3[]) cb3Var2.d;
            cb3VarArr2.getClass();
            cb3 cb3Var3 = cb3VarArr2[(i2 << (8 - i3)) & 255];
            cb3Var3.getClass();
            int i4 = cb3Var3.c;
            if (((cb3[]) cb3Var3.d) != null || i4 > i3) {
                break;
            }
            fm3Var.H(cb3Var3.b);
            i3 -= i4;
            cb3Var2 = cb3Var;
        }
        return fm3Var.o0(fm3Var.c);
    }

    public final int e(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            byte b = this.c.readByte();
            byte[] bArr = ua20.a;
            int i5 = b & 255;
            if ((b & 128) == 0) {
                return i2 + (i5 << i4);
            }
            i2 += (b & 127) << i4;
            i4 += 7;
        }
    }
}
