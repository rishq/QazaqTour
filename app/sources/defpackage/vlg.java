package defpackage;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vlg implements qlg {
    public final s0o a;
    public final hz0 b;
    public final ene c;
    public final to6 d;
    public final io6 e;
    public final plg f;

    public vlg(s0o s0oVar, hz0 hz0Var, ene eneVar, to6 to6Var, io6 io6Var) {
        s0oVar.getClass();
        hz0Var.getClass();
        eneVar.getClass();
        to6Var.getClass();
        io6Var.getClass();
        this.a = s0oVar;
        this.b = hz0Var;
        this.c = eneVar;
        this.d = to6Var;
        this.e = io6Var;
        this.f = plg.AfterAnalytics;
    }

    @Override // defpackage.qlg
    public final plg a() {
        return this.f;
    }

    @Override // defpackage.qlg
    public final Object b(lvw lvwVar, Context context, Continuation continuation) {
        io6 io6Var = this.e;
        to6 to6Var = this.d;
        ofy ofyVar = lvwVar.a;
        eaz eazVar = lvwVar.b;
        ruw ruwVar = new ruw("initializeNetworkStateAnalytics", lvwVar.c);
        lvw lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
        ofy ofyVar2 = lvwVar.a;
        phd.r("initializeNetworkStateAnalytics", ofyVar2.o(), eazVar, ruwVar);
        try {
            Continuation continuation2 = null;
            ln1.f0(to6Var, io6Var, null, new ulg(this, continuation2, (byte) 0), 2);
            ln1.f0(to6Var, io6Var, null, new ulg(this, continuation2, (byte) 1), 2);
            phd.k("initializeNetworkStateAnalytics", ofyVar2.o(), eazVar, ruwVar);
            return Unit.a;
        } catch (Throwable th) {
            phd.k("initializeNetworkStateAnalytics", ofyVar2.o(), eazVar, lvwVar2.c);
            throw th;
        }
    }
}
