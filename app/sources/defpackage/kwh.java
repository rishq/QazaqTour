package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kwh extends x0 {
    public final hwh d;
    public final mzh e;
    public final int f;
    public final /* synthetic */ mzh g;
    public final /* synthetic */ ywh h;
    public final /* synthetic */ int i;
    public final /* synthetic */ int j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kwh(hwh hwhVar, mzh mzhVar, int i, ywh ywhVar, int i2, int i3, long j) {
        super((byte) 10);
        this.g = mzhVar;
        this.h = ywhVar;
        this.i = i2;
        this.j = i3;
        this.k = j;
        this.d = hwhVar;
        this.e = mzhVar;
        this.f = i;
    }

    public final qwh V1(int i, int i2, int i3, long j, int i4) {
        int i5;
        hwh hwhVar = this.d;
        Object objE = hwhVar.e(i);
        Object objA = hwhVar.b.a(i);
        List listO1 = o1(this.e, i, j);
        if (b96.f(j)) {
            i5 = b96.j(j);
        } else {
            if (!b96.e(j)) {
                jmg.a("does not have fixed height");
            }
            i5 = b96.i(j);
        }
        huh layoutDirection = this.g.c.getLayoutDirection();
        fzh fzhVar = this.h.m;
        return new qwh(i, objE, i5, i4, layoutDirection, this.i, this.j, listO1, this.k, objA, fzhVar, j, i2, i3);
    }

    @Override // defpackage.x0
    public final nzh l1(int i, long j, int i2, int i3) {
        return V1(i, i2, i3, j, this.f);
    }
}
