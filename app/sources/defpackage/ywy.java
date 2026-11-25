package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ywy implements y3e {
    public final /* synthetic */ sig b;
    public final /* synthetic */ bxy c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ put e;
    public final /* synthetic */ Function0 f;

    public ywy(sig sigVar, bxy bxyVar, boolean z, put putVar, Function0 function0) {
        this.b = sigVar;
        this.c = bxyVar;
        this.d = z;
        this.e = putVar;
        this.f = function0;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj3).intValue();
        wce wceVar = (wce) ((rk5) obj2);
        wceVar.F0(-1525724089);
        Object objO0 = wceVar.o0();
        if (objO0 == qk5.a) {
            objO0 = u.d(wceVar);
        }
        lgl lglVar = (lgl) objO0;
        o7l o7lVarD = tig.a(l7l.b, lglVar, this.b).d(new wr00(this.c, lglVar, null, this.d, this.e, this.f));
        wceVar.w(false);
        return o7lVarD;
    }
}
