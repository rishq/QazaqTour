package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u7z implements Function1 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ lb10 c;
    public final /* synthetic */ a8z d;

    public /* synthetic */ u7z(a8z a8zVar, lb10 lb10Var) {
        this.d = a8zVar;
        this.c = lb10Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object fctVar;
        byte b = this.b;
        p7z p7zVar = p7z.a;
        a8z a8zVar = this.d;
        lb10 lb10Var = this.c;
        switch (b) {
            case 0:
                le00 le00Var = (le00) obj;
                try {
                    ect ectVar = gct.c;
                    g800 g800VarM = s9j.M(le00Var, lb10Var, a8zVar.c.k());
                    fctVar = new r7z(g800VarM, d3j.T(le00Var, a8zVar.a, a8zVar.d, g800VarM), null);
                    break;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                Throwable thB = gct.b(fctVar);
                if (thB == null) {
                    return (r7z) fctVar;
                }
                y.b("TourCacheUseCase", "Error mapping route tour data", thB);
                return p7zVar;
            default:
                e6x e6xVar = a8zVar.l;
                le00 le00Var2 = (le00) obj;
                try {
                    g800 g800VarM2 = s9j.M(le00Var2, lb10Var, a8zVar.c.k());
                    r7z r7zVar = new r7z(g800VarM2, d3j.T(le00Var2, a8zVar.a, a8zVar.d, g800VarM2), a8zVar.j);
                    e6xVar.getClass();
                    e6xVar.m(null, r7zVar);
                    break;
                } catch (Exception e) {
                    y.b("TourCacheUseCase", "Error mapping tour data", e);
                    e6xVar.getClass();
                    e6xVar.m(null, p7zVar);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ u7z(lb10 lb10Var, a8z a8zVar) {
        this.c = lb10Var;
        this.d = a8zVar;
    }
}
