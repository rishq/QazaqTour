package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dzh {
    public b96 b;
    public int c;
    public int d;
    public int f;
    public int g;
    public final /* synthetic */ fzh h;
    public zyh[] a = tb20.e;
    public int e = 1;

    public dzh(fzh fzhVar) {
        this.h = fzhVar;
    }

    public static void b(dzh dzhVar, nzh nzhVar, to6 to6Var, l4f l4fVar, int i, int i2) {
        dzhVar.h.getClass();
        long jI = nzhVar.i(0);
        dzhVar.a(nzhVar, to6Var, l4fVar, i, i2, (int) (!nzhVar.d() ? jI & 4294967295L : jI >> 32));
    }

    public final void a(nzh nzhVar, to6 to6Var, l4f l4fVar, int i, int i2, int i3) {
        zyh[] zyhVarArr;
        zyh[] zyhVarArr2 = this.a;
        int length = zyhVarArr2.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                this.f = i;
                this.g = i2;
                break;
            } else {
                zyh zyhVar = zyhVarArr2[i4];
                if (zyhVar != null && zyhVar.g) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        int iA = nzhVar.a();
        int length2 = this.a.length;
        while (true) {
            zyhVarArr = this.a;
            if (iA >= length2) {
                break;
            }
            zyh zyhVar2 = zyhVarArr[iA];
            if (zyhVar2 != null) {
                zyhVar2.h();
            }
            iA++;
        }
        if (zyhVarArr.length != nzhVar.a()) {
            this.a = (zyh[]) Arrays.copyOf(this.a, nzhVar.a());
        }
        this.b = new b96(nzhVar.c());
        this.c = i3;
        this.d = nzhVar.j();
        this.e = nzhVar.b();
        int iA2 = nzhVar.a();
        for (int i5 = 0; i5 < iA2; i5++) {
            Object objG = nzhVar.g(i5);
            oyh oyhVar = objG instanceof oyh ? (oyh) objG : null;
            zyh[] zyhVarArr3 = this.a;
            if (oyhVar == null) {
                zyh zyhVar3 = zyhVarArr3[i5];
                if (zyhVar3 != null) {
                    zyhVar3.h();
                }
                this.a[i5] = null;
            } else {
                zyh zyhVar4 = zyhVarArr3[i5];
                if (zyhVar4 == null) {
                    zyhVar4 = new zyh(to6Var, l4fVar, new rog(this.h, (byte) 9));
                    this.a[i5] = zyhVar4;
                }
                zyhVar4.d = oyhVar.p;
                zyhVar4.e = oyhVar.q;
                zyhVar4.f = oyhVar.r;
            }
        }
    }
}
