package defpackage;

import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rwh {
    public final int a;
    public final qwh[] b;
    public final anc c;
    public final List d;
    public final int e;
    public final int f;
    public final int g;

    public rwh(int i, qwh[] qwhVarArr, anc ancVar, List list, int i2) {
        this.a = i;
        this.b = qwhVarArr;
        this.c = ancVar;
        this.d = list;
        this.e = i2;
        int iMax = 0;
        for (qwh qwhVar : qwhVarArr) {
            iMax = Math.max(iMax, qwhVar.n);
        }
        this.f = iMax;
        int i3 = iMax + this.e;
        this.g = i3 >= 0 ? i3 : 0;
    }

    public final qwh[] a(int i, int i2, int i3) {
        qwh[] qwhVarArr = this.b;
        int length = qwhVarArr.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < length) {
            qwh qwhVar = qwhVarArr[i4];
            int i7 = i5 + 1;
            int i8 = (int) ((d5f) this.d.get(i5)).a;
            int i9 = i;
            qwhVar.l(i9, ((int[]) this.c.d)[i6], i2, i3, this.a, i6);
            Unit unit = Unit.a;
            i6 += i8;
            i4++;
            i = i9;
            i5 = i7;
        }
        return qwhVarArr;
    }
}
