package defpackage;

import java.util.Collection;
import java.util.List;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class a0f extends luk {
    public static final /* synthetic */ dgh[] d = {new lkr(a0f.class, "allDescriptors", "getAllDescriptors()Ljava/util/List;", 0)};
    public final l1 b;
    public final bcj c;

    public a0f(fcj fcjVar, l1 l1Var) {
        fcjVar.getClass();
        this.b = l1Var;
        this.c = new bcj(fcjVar, new e6(this, (byte) 26));
    }

    @Override // defpackage.luk, defpackage.kuk
    public final Collection b(ckl cklVar, y3n y3nVar) {
        Collection collection;
        cklVar.getClass();
        y3nVar.getClass();
        List list = (List) bb20.V(this.c, d[0]);
        if (list.isEmpty()) {
            collection = y9a.b;
        } else {
            ymw ymwVar = new ymw();
            for (Object obj : list) {
                if ((obj instanceof gcw) && Intrinsics.f(((gcw) obj).getName(), cklVar)) {
                    ymwVar.add(obj);
                }
            }
            collection = ymwVar;
        }
        return collection;
    }

    @Override // defpackage.luk, defpackage.kuk
    public final Collection d(ckl cklVar, y3n y3nVar) {
        Collection collection;
        cklVar.getClass();
        y3nVar.getClass();
        List list = (List) bb20.V(this.c, d[0]);
        if (list.isEmpty()) {
            collection = y9a.b;
        } else {
            ymw ymwVar = new ymw();
            for (Object obj : list) {
                if ((obj instanceof ekr) && Intrinsics.f(((ekr) obj).getName(), cklVar)) {
                    ymwVar.add(obj);
                }
            }
            collection = ymwVar;
        }
        return collection;
    }

    @Override // defpackage.luk, defpackage.kuk
    public final Collection e(g69 g69Var, Function1 function1) {
        g69Var.getClass();
        if (!g69Var.a(g69.n.b)) {
            return y9a.b;
        }
        return (List) bb20.V(this.c, d[0]);
    }

    public List h() {
        ckl cklVar = kr4.e;
        ew3 ew3Var = ew3.DECLARATION;
        pk5 pk5Var = ysw.P0;
        l1 l1Var = this.b;
        gcw gcwVarB0 = gcw.B0(l1Var, cklVar, ew3Var, pk5Var);
        e3s e3sVarF0 = l1Var.f0();
        y9a y9aVar = y9a.b;
        gcwVarB0.v0(null, e3sVarF0, y9aVar, y9aVar, y9aVar, y69.i(l1Var).d().e(), i6l.OPEN, a79.c);
        return a.c(gcwVarB0);
    }
}
