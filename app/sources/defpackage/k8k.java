package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface k8k {
    public static final /* synthetic */ ss4 f = ss4.n;

    static void f(lvw lvwVar, i8k i8kVar) {
        ofy ofyVar = lvwVar.a;
        eaz eazVar = lvwVar.b;
        ruw ruwVar = new ruw("processPhotosToDelete", lvwVar.c);
        lvw lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
        phd.r("processPhotosToDelete", ofyVar.o(), eazVar, ruwVar);
        try {
            i8kVar.invoke(lvwVar2);
            phd.k("processPhotosToDelete", ofyVar.o(), eazVar, ruwVar);
        } catch (Throwable th) {
            phd.k("processPhotosToDelete", ofyVar.o(), eazVar, lvwVar2.c);
            throw th;
        }
    }

    static void k(lvw lvwVar, i8k i8kVar) {
        ofy ofyVar = lvwVar.a;
        eaz eazVar = lvwVar.b;
        ruw ruwVar = new ruw("processPhotosToSync", lvwVar.c);
        lvw lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
        phd.r("processPhotosToSync", ofyVar.o(), eazVar, ruwVar);
        try {
            i8kVar.invoke(lvwVar2);
            phd.k("processPhotosToSync", ofyVar.o(), eazVar, ruwVar);
        } catch (Throwable th) {
            phd.k("processPhotosToSync", ofyVar.o(), eazVar, lvwVar2.c);
            throw th;
        }
    }
}
