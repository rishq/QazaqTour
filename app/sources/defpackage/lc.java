package defpackage;

import androidx.appcompat.widget.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lc extends xud {
    public final /* synthetic */ mc k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc(mc mcVar, mc mcVar2) {
        super(mcVar2);
        this.k = mcVar;
    }

    @Override // defpackage.xud
    public final caw c() {
        jc jcVar = this.k.e.u;
        if (jcVar == null) {
            return null;
        }
        return jcVar.b();
    }

    @Override // defpackage.xud
    public final boolean f() {
        this.k.e.n();
        return true;
    }

    @Override // defpackage.xud
    public final boolean g() {
        a aVar = this.k.e;
        if (aVar.w != null) {
            return false;
        }
        aVar.b();
        return true;
    }
}
