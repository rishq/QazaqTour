package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y1g {
    public final fm3 a;
    public boolean c;
    public int g;
    public int h;
    public int b = Integer.MAX_VALUE;
    public int d = 4096;
    public rjf[] e = new rjf[8];
    public int f = 7;

    public y1g(fm3 fm3Var) {
        this.a = fm3Var;
    }

    public final void a(int i) {
        int i2;
        if (i > 0) {
            int length = this.e.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.f;
                if (length < i2 || i <= 0) {
                    break;
                }
                rjf rjfVar = this.e[length];
                rjfVar.getClass();
                i -= rjfVar.c;
                int i4 = this.h;
                rjf rjfVar2 = this.e[length];
                rjfVar2.getClass();
                this.h = i4 - rjfVar2.c;
                this.g--;
                i3++;
                length--;
            }
            rjf[] rjfVarArr = this.e;
            int i5 = i2 + 1;
            System.arraycopy(rjfVarArr, i5, rjfVarArr, i5 + i3, this.g);
            rjf[] rjfVarArr2 = this.e;
            int i6 = this.f + 1;
            Arrays.fill(rjfVarArr2, i6, i6 + i3, (Object) null);
            this.f += i3;
        }
    }

    public final void b(rjf rjfVar) {
        int i = rjfVar.c;
        int i2 = this.d;
        if (i > i2) {
            rjf[] rjfVarArr = this.e;
            t52.l(0, rjfVarArr.length, null, rjfVarArr);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
            return;
        }
        a((this.h + i) - i2);
        int i3 = this.g + 1;
        rjf[] rjfVarArr2 = this.e;
        if (i3 > rjfVarArr2.length) {
            rjf[] rjfVarArr3 = new rjf[rjfVarArr2.length * 2];
            System.arraycopy(rjfVarArr2, 0, rjfVarArr3, rjfVarArr2.length, rjfVarArr2.length);
            this.f = this.e.length - 1;
            this.e = rjfVarArr3;
            rjfVarArr2 = rjfVarArr3;
        }
        int i4 = this.f;
        this.f = i4 - 1;
        rjfVarArr2[i4] = rjfVar;
        this.g++;
        this.h += i;
    }

    public final void c(cs3 cs3Var) throws EOFException {
        cs3Var.getClass();
        int[] iArr = w5g.a;
        int iD = cs3Var.d();
        long j = 0;
        long j2 = 0;
        for (int i = 0; i < iD; i++) {
            byte bI = cs3Var.i(i);
            byte[] bArr = ua20.a;
            j2 += (long) w5g.b[bI & 255];
        }
        int i2 = (int) ((j2 + 7) >> 3);
        int iD2 = cs3Var.d();
        fm3 fm3Var = this.a;
        if (i2 >= iD2) {
            e(cs3Var.d(), ModuleDescriptor.MODULE_VERSION, 0);
            fm3Var.G(cs3Var);
            return;
        }
        fm3 fm3Var2 = new fm3();
        int[] iArr2 = w5g.a;
        int iD3 = cs3Var.d();
        int i3 = 0;
        for (int i4 = 0; i4 < iD3; i4++) {
            byte bI2 = cs3Var.i(i4);
            byte[] bArr2 = ua20.a;
            int i5 = bI2 & 255;
            int i6 = w5g.a[i5];
            byte b = w5g.b[i5];
            j = (j << b) | ((long) i6);
            i3 += b;
            while (i3 >= 8) {
                i3 -= 8;
                fm3Var2.H((int) (j >> i3));
            }
        }
        if (i3 > 0) {
            fm3Var2.H((int) ((j << (8 - i3)) | (255 >>> i3)));
        }
        cs3 cs3VarO0 = fm3Var2.o0(fm3Var2.c);
        e(cs3VarO0.d(), ModuleDescriptor.MODULE_VERSION, 128);
        fm3Var.G(cs3VarO0);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    public final void d(ArrayList arrayList) throws EOFException {
        int length;
        int length2;
        if (this.c) {
            int i = this.b;
            if (i < this.d) {
                e(i, 31, 32);
            }
            this.c = false;
            this.b = Integer.MAX_VALUE;
            e(this.d, 31, 32);
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            rjf rjfVar = (rjf) arrayList.get(i2);
            cs3 cs3VarP = rjfVar.a.p();
            cs3 cs3Var = rjfVar.b;
            Integer num = (Integer) z1g.b.get(cs3VarP);
            if (num != null) {
                int iIntValue = num.intValue();
                length2 = iIntValue + 1;
                if (2 > length2 || length2 >= 8) {
                    length = length2;
                    length2 = -1;
                } else {
                    rjf[] rjfVarArr = z1g.a;
                    if (Intrinsics.f(rjfVarArr[iIntValue].b, cs3Var)) {
                        length = length2;
                    } else if (Intrinsics.f(rjfVarArr[length2].b, cs3Var)) {
                        length2 = iIntValue + 2;
                        length = length2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                }
            } else {
                length = -1;
                length2 = -1;
            }
            if (length2 == -1) {
                int length3 = this.e.length;
                for (int i3 = this.f + 1; i3 < length3; i3++) {
                    rjf rjfVar2 = this.e[i3];
                    rjfVar2.getClass();
                    if (Intrinsics.f(rjfVar2.a, cs3VarP)) {
                        rjf rjfVar3 = this.e[i3];
                        rjfVar3.getClass();
                        if (Intrinsics.f(rjfVar3.b, cs3Var)) {
                            length2 = z1g.a.length + (i3 - this.f);
                            break;
                        } else if (length == -1) {
                            length = (i3 - this.f) + z1g.a.length;
                        }
                    }
                }
            }
            if (length2 != -1) {
                e(length2, ModuleDescriptor.MODULE_VERSION, 128);
            } else if (length == -1) {
                this.a.H(64);
                c(cs3VarP);
                c(cs3Var);
                b(rjfVar);
            } else {
                cs3 cs3Var2 = rjf.d;
                cs3VarP.getClass();
                cs3Var2.getClass();
                if (!cs3VarP.m(0, cs3Var2, cs3Var2.d()) || Intrinsics.f(rjf.i, cs3VarP)) {
                    e(length, 63, 64);
                    c(cs3Var);
                    b(rjfVar);
                } else {
                    e(length, 15, 0);
                    c(cs3Var);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        fm3 fm3Var = this.a;
        if (i < i2) {
            fm3Var.H(i | i3);
            return;
        }
        fm3Var.H(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            fm3Var.H(128 | (i4 & ModuleDescriptor.MODULE_VERSION));
            i4 >>>= 7;
        }
        fm3Var.H(i4);
    }
}
