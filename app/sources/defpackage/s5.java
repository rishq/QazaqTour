package defpackage;

import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s5 implements kuk {
    @Override // defpackage.kuk
    public final Set a() {
        return i().a();
    }

    @Override // defpackage.kuk
    public Collection b(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        return i().b(cklVar, y3nVar);
    }

    @Override // defpackage.kuk
    public final do4 c(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        return i().c(cklVar, y3nVar);
    }

    @Override // defpackage.kuk
    public Collection d(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        return i().d(cklVar, y3nVar);
    }

    @Override // defpackage.kuk
    public Collection e(g69 g69Var, Function1 function1) {
        g69Var.getClass();
        return i().e(g69Var, function1);
    }

    @Override // defpackage.kuk
    public final Set f() {
        return i().f();
    }

    @Override // defpackage.kuk
    public final Set g() {
        return i().g();
    }

    public final kuk h() {
        if (!(i() instanceof s5)) {
            return i();
        }
        kuk kukVarI = i();
        kukVarI.getClass();
        return ((s5) kukVarI).h();
    }

    public abstract kuk i();
}
