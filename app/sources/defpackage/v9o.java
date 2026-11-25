package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v9o extends oao {
    public static final v9o d = new v9o(1, 0, 2);

    @Override // defpackage.oao
    public final void a(m13 m13Var, dr1 dr1Var, ekw ekwVar, i60 i60Var, pao paoVar) {
        int[] iArr;
        rce rceVar;
        int iC;
        int iC2 = m13Var.c(0);
        if (ekwVar.n != 0) {
            wk5.a("Cannot move a group while inserting");
        }
        if (iC2 < 0) {
            wk5.a("Parameter offset is out of bounds");
        }
        if (iC2 == 0) {
            return;
        }
        int i = ekwVar.t;
        int i2 = ekwVar.v;
        int i3 = ekwVar.u;
        int i4 = i;
        while (true) {
            iArr = ekwVar.b;
            if (iC2 <= 0) {
                break;
            }
            i4 += iArr[(ekwVar.u(i4) * 5) + 3];
            if (i4 > i3) {
                wk5.a("Parameter offset is out of bounds");
            }
            iC2--;
        }
        int i5 = iArr[(ekwVar.u(i4) * 5) + 3];
        int iF = ekwVar.f(ekwVar.u(ekwVar.t), ekwVar.b);
        int iF2 = ekwVar.f(ekwVar.u(i4), ekwVar.b);
        int i6 = i4 + i5;
        int iF3 = ekwVar.f(ekwVar.u(i6), ekwVar.b);
        int i7 = iF3 - iF2;
        ekwVar.B(i7, Math.max(ekwVar.t - 1, 0));
        ekwVar.A(i5);
        int[] iArr2 = ekwVar.b;
        int iU = ekwVar.u(i6) * 5;
        t52.f(iArr2, ekwVar.u(i) * 5, iU, iArr2, (i5 * 5) + iU);
        if (i7 > 0) {
            Object[] objArr = ekwVar.c;
            int iG = ekwVar.g(iF2 + i7);
            System.arraycopy(objArr, iG, objArr, iF, ekwVar.g(iF3 + i7) - iG);
        }
        int i8 = iF2 + i7;
        int i9 = i8 - iF;
        int i10 = ekwVar.k;
        int i11 = ekwVar.l;
        int length = ekwVar.c.length;
        int i12 = ekwVar.m;
        int i13 = i + i5;
        int i14 = i;
        while (i14 < i13) {
            int iU2 = ekwVar.u(i14);
            int i15 = i9;
            int[] iArr3 = iArr2;
            iArr3[(iU2 * 5) + 4] = ekw.h(ekw.h(ekwVar.f(iU2, iArr2) - i15, i12 < iU2 ? 0 : i10, i11, length), ekwVar.k, ekwVar.l, ekwVar.c.length);
            i14++;
            i9 = i15;
            iArr2 = iArr3;
            i10 = i10;
        }
        int i16 = i6 + i5;
        int iS = ekwVar.s();
        int iB = dkw.b(ekwVar.d, i6, iS);
        ArrayList arrayList = new ArrayList();
        if (iB >= 0) {
            while (iB < ekwVar.d.size() && (iC = ekwVar.c((rceVar = (rce) ekwVar.d.get(iB)))) >= i6 && iC < i16) {
                arrayList.add(rceVar);
            }
        }
        int i17 = i - i6;
        int size = arrayList.size();
        for (int i18 = 0; i18 < size; i18++) {
            rce rceVar2 = (rce) arrayList.get(i18);
            int iC3 = ekwVar.c(rceVar2) + i17;
            if (iC3 >= ekwVar.g) {
                rceVar2.a = -(iS - iC3);
            } else {
                rceVar2.a = iC3;
            }
            ekwVar.d.add(dkw.b(ekwVar.d, iC3, iS), rceVar2);
        }
        if (ekwVar.P(i6, i5)) {
            wk5.a("Unexpectedly removed anchors");
        }
        ekwVar.l(i2, ekwVar.u, i);
        if (i7 > 0) {
            ekwVar.Q(i8, i7, i6 - 1);
        }
    }
}
