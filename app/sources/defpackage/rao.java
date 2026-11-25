package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rao extends x2j {
    public int c;
    public int e;
    public int g;
    public oao[] b = new oao[16];
    public int[] d = new int[16];
    public Object[] f = new Object[16];

    public final void t0() {
        this.c = 0;
        this.e = 0;
        Arrays.fill(this.f, 0, this.g, (Object) null);
        this.g = 0;
    }

    public final void u0(dr1 dr1Var, ekw ekwVar, i60 i60Var, pao paoVar) {
        if (this.c != 0) {
            m13 m13Var = new m13();
            m13Var.d = this;
            rao raoVar = (rao) m13Var.d;
            while (true) {
                oao oaoVar = raoVar.b[m13Var.a];
                rce rceVarB = oaoVar.b(m13Var);
                dr1 dr1Var2 = dr1Var;
                ekw ekwVar2 = ekwVar;
                i60 i60Var2 = i60Var;
                pao paoVar2 = paoVar;
                try {
                    oaoVar.a(m13Var, dr1Var2, ekwVar2, i60Var2, paoVar2);
                    int i = m13Var.a;
                    int i2 = raoVar.c;
                    if (i < i2) {
                        oao oaoVar2 = raoVar.b[i];
                        m13Var.b += oaoVar2.b;
                        m13Var.c += oaoVar2.c;
                        int i3 = i + 1;
                        m13Var.a = i3;
                        if (i3 >= i2) {
                            break;
                        }
                        dr1Var = dr1Var2;
                        ekwVar = ekwVar2;
                        i60Var = i60Var2;
                        paoVar = paoVar2;
                    } else {
                        break;
                    }
                } catch (Throwable th) {
                    if (paoVar2 == null) {
                        throw th;
                    }
                    si3.Q(new ijd(rceVarB, ekwVar2, paoVar2, (byte) 18), th);
                    throw th;
                }
            }
        }
        t0();
    }

    public final boolean v0() {
        return this.c == 0;
    }

    public final void w0(oao oaoVar) {
        int i = this.c;
        oao[] oaoVarArr = this.b;
        if (i == oaoVarArr.length) {
            oao[] oaoVarArr2 = new oao[(i > 1024 ? 1024 : i) + i];
            System.arraycopy(oaoVarArr, 0, oaoVarArr2, 0, i);
            this.b = oaoVarArr2;
        }
        int i2 = this.e;
        int i3 = oaoVar.b;
        int i4 = oaoVar.c;
        int i5 = i2 + i3;
        int[] iArr = this.d;
        int length = iArr.length;
        if (i5 > length) {
            int i6 = (length > 1024 ? 1024 : length) + length;
            if (i6 >= i5) {
                i5 = i6;
            }
            int[] iArr2 = new int[i5];
            t52.f(iArr, 0, 0, iArr2, length);
            this.d = iArr2;
        }
        int i7 = this.g + i4;
        Object[] objArr = this.f;
        int length2 = objArr.length;
        if (i7 > length2) {
            int i8 = (length2 <= 1024 ? length2 : 1024) + length2;
            if (i8 >= i7) {
                i7 = i8;
            }
            Object[] objArr2 = new Object[i7];
            System.arraycopy(objArr, 0, objArr2, 0, length2);
            this.f = objArr2;
        }
        oao[] oaoVarArr3 = this.b;
        int i9 = this.c;
        this.c = i9 + 1;
        oaoVarArr3[i9] = oaoVar;
        this.e += oaoVar.b;
        this.g += i4;
    }
}
