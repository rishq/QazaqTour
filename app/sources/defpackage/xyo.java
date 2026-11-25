package defpackage;

import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xyo implements vyh {
    public final h0p a;
    public final int b;

    public xyo(h0p h0pVar, int i) {
        this.a = h0pVar;
        this.b = i;
    }

    @Override // defpackage.vyh
    public final int a() {
        return this.a.m();
    }

    @Override // defpackage.vyh
    public final int b() {
        int i;
        h0p h0pVar = this.a;
        if (h0pVar.k().a.size() == 0) {
            return 0;
        }
        int iA = aij.A(h0pVar.k());
        int i2 = h0pVar.k().b + h0pVar.k().c;
        if (i2 != 0 && (i = iA / i2) >= 1) {
            return i;
        }
        return 1;
    }

    @Override // defpackage.vyh
    public final boolean c() {
        return !this.a.k().a.isEmpty();
    }

    @Override // defpackage.vyh
    public final int d() {
        return Math.max(0, this.a.e - this.b);
    }

    @Override // defpackage.vyh
    public final int e() {
        h0p h0pVar = this.a;
        return Math.min(h0pVar.m() - 1, ((qok) CollectionsKt.d0(h0pVar.k().a)).a + this.b);
    }
}
