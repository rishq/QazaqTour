package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dqm implements m9k {
    public static final Set g = w52.a0(new c9k[]{c9k.TrailRoutePin, c9k.TrailHeadPin, c9k.CustomRoutePin});
    public final n7m b;
    public final n7m c;
    public final n7m d;
    public final n7m e;
    public final j7m f;

    public dqm(n7m n7mVar, n7m n7mVar2, n7m n7mVar3, n7m n7mVar4, j7m j7mVar) {
        this.b = n7mVar;
        this.c = n7mVar2;
        this.d = n7mVar3;
        this.e = n7mVar4;
        this.f = j7mVar;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0031  */
    @Override // defpackage.m9k
    public final boolean F(k9k k9kVar) {
        Object next;
        yev wevVar;
        Object next2;
        boolean zBooleanValue = ((Boolean) this.c.invoke()).booleanValue();
        tum tumVar = (tum) this.d.invoke();
        ArrayList arrayList = ((jtq) this.e.invoke()).k;
        tfg tfgVar = tumVar.e;
        arrayList.getClass();
        tfgVar.getClass();
        x8k x8kVar = k9kVar.d;
        vie vieVar = k9kVar.a;
        dcy dcyVar = null;
        if (k9kVar.c != l9k.LongPress || k9kVar.e || k9kVar.f) {
            wevVar = null;
        } else if (x8kVar == null) {
            wevVar = new uev(vieVar);
        } else if (x8kVar.g() == c9k.PoiPin) {
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (((ilq) next2).a != x8kVar.c());
            ilq ilqVar = (ilq) next2;
            if (ilqVar != null) {
                wevVar = new vev(ilqVar);
            } else {
                wevVar = null;
            }
        } else if (!g.contains(x8kVar.g())) {
            wevVar = null;
        } else if (zBooleanValue) {
            Iterator it2 = tfgVar.b.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!n9g.a(((gf00) next).c(), x8kVar.c()));
            gf00 gf00Var = (gf00) next;
            if (gf00Var != null) {
                wevVar = new wev(gf00Var);
            } else {
                wevVar = null;
            }
        } else {
            wevVar = new uev(vieVar);
        }
        if (wevVar != null) {
            if (x8kVar == null) {
                this.b.invoke();
            }
            dcyVar = new dcy(wevVar, k9kVar.b, new a6b(1, null, (byte) 4));
        }
        if (dcyVar == null) {
            return false;
        }
        this.f.invoke(dcyVar);
        return true;
    }
}
