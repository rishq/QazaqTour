package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pl5 implements y2y {
    public final List b;

    public pl5(y9a y9aVar) {
        y9aVar.getClass();
        this.b = y9aVar;
    }

    public final void a(x9l x9lVar, ArrayList arrayList, opv opvVar) {
        x9lVar.getClass();
        opvVar.getClass();
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((pl5) ((y2y) it.next())).a(x9lVar, arrayList, opvVar);
        }
    }

    public final void b(x9l x9lVar, ckl cklVar, ArrayList arrayList, opv opvVar) {
        x9lVar.getClass();
        opvVar.getClass();
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((pl5) ((y2y) it.next())).b(x9lVar, cklVar, arrayList, opvVar);
        }
    }

    public final void c(x9l x9lVar, ckl cklVar, vei veiVar, opv opvVar) {
        x9lVar.getClass();
        opvVar.getClass();
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((pl5) ((y2y) it.next())).c(x9lVar, cklVar, veiVar, opvVar);
        }
    }

    public final void d(x9l x9lVar, ckl cklVar, ArrayList arrayList, opv opvVar) {
        x9lVar.getClass();
        opvVar.getClass();
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((pl5) ((y2y) it.next())).d(x9lVar, cklVar, arrayList, opvVar);
        }
    }

    public final ArrayList e(x9l x9lVar, opv opvVar) {
        x9lVar.getClass();
        opvVar.getClass();
        List list = this.b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList, ((pl5) ((y2y) it.next())).e(x9lVar, opvVar));
        }
        return arrayList;
    }

    public final ArrayList f(x9l x9lVar, opv opvVar) {
        x9lVar.getClass();
        opvVar.getClass();
        List list = this.b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList, ((pl5) ((y2y) it.next())).f(x9lVar, opvVar));
        }
        return arrayList;
    }

    public final ArrayList g(x9l x9lVar, opv opvVar) {
        x9lVar.getClass();
        opvVar.getClass();
        List list = this.b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList, ((pl5) ((y2y) it.next())).g(x9lVar, opvVar));
        }
        return arrayList;
    }

    public final fkr h(x9l x9lVar, fkr fkrVar, opv opvVar) {
        fkrVar.getClass();
        opvVar.getClass();
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            fkrVar = ((pl5) ((y2y) it.next())).h(x9lVar, fkrVar, opvVar);
        }
        return fkrVar;
    }
}
