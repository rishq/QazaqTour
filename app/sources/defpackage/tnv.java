package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface tnv {
    public static final /* synthetic */ ss4 O0 = ss4.u;

    static Object b(lvw lvwVar, l63 l63Var) {
        ofy ofyVar = lvwVar.a;
        eaz eazVar = lvwVar.b;
        ruw ruwVar = new ruw("performRetrieves", lvwVar.c);
        lvw lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
        phd.r("performRetrieves", ofyVar.o(), eazVar, ruwVar);
        try {
            Object objInvoke = l63Var.invoke(lvwVar2);
            phd.k("performRetrieves", ofyVar.o(), eazVar, ruwVar);
            return objInvoke;
        } catch (Throwable th) {
            phd.k("performRetrieves", ofyVar.o(), eazVar, lvwVar2.c);
            throw th;
        }
    }

    static void e(lvw lvwVar, x32 x32Var) {
        ofy ofyVar = lvwVar.a;
        eaz eazVar = lvwVar.b;
        ruw ruwVar = new ruw("serverToDeviceSync", lvwVar.c);
        lvw lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
        phd.r("serverToDeviceSync", ofyVar.o(), eazVar, ruwVar);
        try {
            x32Var.invoke(lvwVar2);
            phd.k("serverToDeviceSync", ofyVar.o(), eazVar, ruwVar);
        } catch (Throwable th) {
            phd.k("serverToDeviceSync", ofyVar.o(), eazVar, lvwVar2.c);
            throw th;
        }
    }

    static Object h(lvw lvwVar, l63 l63Var) {
        ofy ofyVar = lvwVar.a;
        eaz eazVar = lvwVar.b;
        ruw ruwVar = new ruw("performDeletes", lvwVar.c);
        lvw lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
        phd.r("performDeletes", ofyVar.o(), eazVar, ruwVar);
        try {
            Object objInvoke = l63Var.invoke(lvwVar2);
            phd.k("performDeletes", ofyVar.o(), eazVar, ruwVar);
            return objInvoke;
        } catch (Throwable th) {
            phd.k("performDeletes", ofyVar.o(), eazVar, lvwVar2.c);
            throw th;
        }
    }
}
