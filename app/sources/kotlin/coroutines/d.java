package kotlin.coroutines;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static CoroutineContext.Element a(e eVar, g gVar) {
        CoroutineContext.Element element;
        gVar.getClass();
        if (gVar instanceof b) {
            b bVar = (b) gVar;
            g key = eVar.getKey();
            key.getClass();
            if ((key == bVar || bVar.c == key) && (element = (CoroutineContext.Element) bVar.b.invoke(eVar)) != null) {
                return element;
            }
        } else if (e.m1 == gVar) {
            return eVar;
        }
        return null;
    }

    public static CoroutineContext b(e eVar, g gVar) {
        gVar.getClass();
        if (!(gVar instanceof b)) {
            return e.m1 == gVar ? h.b : eVar;
        }
        b bVar = (b) gVar;
        g key = eVar.getKey();
        key.getClass();
        return ((key == bVar || bVar.c == key) && ((CoroutineContext.Element) bVar.b.invoke(eVar)) != null) ? h.b : eVar;
    }
}
