package defpackage;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xlg implements qlg {
    public static final xlg a = new xlg();
    public static final plg b = plg.Init;

    @Override // defpackage.qlg
    public final plg a() {
        return b;
    }

    @Override // defpackage.qlg
    public final Object b(lvw lvwVar, Context context, Continuation continuation) {
        ofy ofyVar = lvwVar.a;
        eaz eazVar = lvwVar.b;
        ruw ruwVar = new ruw("initializeStrictMode", lvwVar.c);
        lvw lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
        ofy ofyVar2 = lvwVar.a;
        phd.r("initializeStrictMode", ofyVar2.o(), eazVar, ruwVar);
        try {
            Unit unit = Unit.a;
            phd.k("initializeStrictMode", ofyVar2.o(), eazVar, ruwVar);
            return Unit.a;
        } catch (Throwable th) {
            phd.k("initializeStrictMode", ofyVar2.o(), eazVar, lvwVar2.c);
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof xlg);
    }

    public final int hashCode() {
        return -190799029;
    }

    public final String toString() {
        return "InitializerStrictMode";
    }
}
