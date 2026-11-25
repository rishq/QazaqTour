package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class mtk extends mgl {
    public final hgu l;

    public mtk(Object obj) {
        super(obj);
        this.l = new hgu();
    }

    @Override // defpackage.xqi
    public void g() {
        Iterator it = this.l.iterator();
        while (true) {
            dgu dguVar = (dgu) it;
            if (!dguVar.hasNext()) {
                return;
            }
            ltk ltkVar = (ltk) ((Map.Entry) dguVar.next()).getValue();
            ltkVar.b.f(ltkVar);
        }
    }

    @Override // defpackage.xqi
    public void h() {
        Iterator it = this.l.iterator();
        while (true) {
            dgu dguVar = (dgu) it;
            if (!dguVar.hasNext()) {
                return;
            } else {
                ((ltk) ((Map.Entry) dguVar.next()).getValue()).b();
            }
        }
    }

    public void l(xqi xqiVar, nzn nznVar) {
        Object obj;
        if (xqiVar == null) {
            k530.j("source cannot be null");
            return;
        }
        ltk ltkVar = new ltk(xqiVar, nznVar);
        hgu hguVar = this.l;
        egu eguVarD = hguVar.d(xqiVar);
        if (eguVarD != null) {
            obj = eguVarD.c;
        } else {
            egu eguVar = new egu(xqiVar, ltkVar);
            hguVar.e++;
            egu eguVar2 = hguVar.c;
            if (eguVar2 == null) {
                hguVar.b = eguVar;
                hguVar.c = eguVar;
            } else {
                eguVar2.d = eguVar;
                eguVar.e = eguVar2;
                hguVar.c = eguVar;
            }
            obj = null;
        }
        ltk ltkVar2 = (ltk) obj;
        if (ltkVar2 != null && ltkVar2.c != nznVar) {
            k530.l("This source was already added with the different observer");
        } else if (ltkVar2 == null && this.c > 0) {
            xqiVar.f(ltkVar);
        }
    }

    public mtk() {
        this.l = new hgu();
    }
}
