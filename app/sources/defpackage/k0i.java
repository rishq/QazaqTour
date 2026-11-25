package defpackage;

import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class k0i implements vyh {
    public final e1i a;

    public k0i(e1i e1iVar) {
        this.a = e1iVar;
    }

    @Override // defpackage.vyh
    public final int a() {
        return this.a.h().n;
    }

    @Override // defpackage.vyh
    public final int b() {
        int i;
        e1i e1iVar = this.a;
        if (e1iVar.h().k.isEmpty()) {
            return 0;
        }
        int I = oy2.I(e1iVar.h());
        int I2 = nn1.I(e1iVar.h());
        if (I2 != 0 && (i = I / I2) >= 1) {
            return i;
        }
        return 1;
    }

    @Override // defpackage.vyh
    public final boolean c() {
        return !this.a.h().k.isEmpty();
    }

    @Override // defpackage.vyh
    public final int d() {
        return Math.max(0, this.a.e.d());
    }

    @Override // defpackage.vyh
    public final int e() {
        return Math.min(a() - 1, ((t0i) CollectionsKt.d0(this.a.h().k)).a);
    }
}
