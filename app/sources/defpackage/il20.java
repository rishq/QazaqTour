package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface il20 {
    default bl20 a(Class cls, fgl fglVar) {
        return c(cls);
    }

    default bl20 b(ceh cehVar, fgl fglVar) {
        cehVar.getClass();
        return a(vbh.E(cehVar), fglVar);
    }

    default bl20 c(Class cls) {
        baj.g0();
        throw null;
    }
}
