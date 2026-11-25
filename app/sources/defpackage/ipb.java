package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ipb {
    public static final fnb a(pqb pqbVar) {
        pqbVar.getClass();
        return new fnb(Double.valueOf(pqbVar.a), Double.valueOf(pqbVar.b));
    }

    public static final grb.a b(nqb nqbVar) {
        nqbVar.getClass();
        int i = hpb.a[nqbVar.ordinal()];
        if (i == 1) {
            return grb.a.City;
        }
        if (i == 2) {
            return grb.a.State;
        }
        if (i == 3) {
            return grb.a.Country;
        }
        if (i == 4) {
            return grb.a.Area;
        }
        if (i == 5) {
            return grb.a.Poi;
        }
        k530.a();
        return null;
    }

    public static final ArrayList c(tqb tqbVar) {
        ArrayList arrayList = new ArrayList(jz4.q(10, tqbVar));
        Iterator it = tqbVar.iterator();
        while (it.hasNext()) {
            arrayList.add(a((pqb) it.next()));
        }
        return arrayList;
    }
}
