package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fev implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ sig c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ put f;
    public final /* synthetic */ b4e g;

    public /* synthetic */ fev(sig sigVar, boolean z, boolean z2, put putVar, b4e b4eVar, byte b) {
        this.b = b;
        this.c = sigVar;
        this.d = z;
        this.e = z2;
        this.f = putVar;
        this.g = b4eVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        b4e b4eVar = this.g;
        sig sigVar = this.c;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        switch (b) {
            case 0:
                ((Number) obj3).intValue();
                wce wceVar = (wce) ((rk5) obj2);
                wceVar.F0(-1525724089);
                Object objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = u.d(wceVar);
                }
                lgl lglVar = (lgl) objO0;
                o7l o7lVarD = tig.a(l7lVar, lglVar, sigVar).d(new aev(this.d, lglVar, null, false, this.e, this.f, (Function0) b4eVar));
                wceVar.w(false);
                return o7lVarD;
            default:
                ((Number) obj3).intValue();
                wce wceVar2 = (wce) ((rk5) obj2);
                wceVar2.F0(-1525724089);
                Object objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = u.d(wceVar2);
                }
                lgl lglVar2 = (lgl) objO1;
                o7l o7lVarD2 = tig.a(l7lVar, lglVar2, sigVar).d(new xwy(this.d, lglVar2, null, false, this.e, this.f, (Function1) b4eVar));
                wceVar2.w(false);
                return o7lVarD2;
        }
    }
}
