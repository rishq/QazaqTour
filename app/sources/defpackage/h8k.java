package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface h8k {
    public static final /* synthetic */ e3o e = e3o.j;

    static void g(lvw lvwVar, qyj qyjVar) {
        ofy ofyVar = lvwVar.a;
        eaz eazVar = lvwVar.b;
        ruw ruwVar = new ruw("processNonUploadedPhotos", lvwVar.c);
        lvw lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
        phd.r("processNonUploadedPhotos", ofyVar.o(), eazVar, ruwVar);
        try {
            qyjVar.invoke(lvwVar2);
            phd.k("processNonUploadedPhotos", ofyVar.o(), eazVar, ruwVar);
        } catch (Throwable th) {
            phd.k("processNonUploadedPhotos", ofyVar.o(), eazVar, lvwVar2.c);
            throw th;
        }
    }
}
