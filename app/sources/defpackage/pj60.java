package defpackage;

import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pj60 extends rh40 {
    public final d0f b;
    public final bh40 c;

    public pj60(d0f d0fVar, bh40 bh40Var) {
        this.b = d0fVar;
        this.c = bh40Var;
    }

    @Override // defpackage.di40
    public final void c3(zze zzeVar) {
        d0f d0fVar = this.b;
        if (d0fVar != null) {
            d0fVar.N0(zzeVar.e0());
        }
    }

    @Override // defpackage.di40
    public final void p() {
        bh40 bh40Var;
        d0f d0fVar = this.b;
        if (d0fVar == null || (bh40Var = this.c) == null) {
            return;
        }
        d0fVar.O0(bh40Var);
    }
}
