package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ry10 {
    public static final caz c;
    public final s9 a;
    public final ofy b;

    static {
        daz dazVar = eaz.V0;
        nfy[] nfyVarArr = {fb20.r};
        dazVar.getClass();
        c = new caz("UserListDetailsViewModel", nfyVarArr);
    }

    public ry10(s9 s9Var, ofy ofyVar) {
        s9Var.getClass();
        ofyVar.getClass();
        this.a = s9Var;
        this.b = ofyVar;
    }

    public static String a(sji sjiVar) {
        l220 l220Var = sjiVar.e;
        String strValueOf = l220Var != null ? String.valueOf(l220Var.a) : null;
        return strValueOf == null ? "" : strValueOf;
    }

    public static kk0 b(gz10 gz10Var) {
        int i = qy10.a[gz10Var.ordinal()];
        if (i == 1) {
            return kk0.RecentlyAdded;
        }
        if (i == 2) {
            return kk0.Name;
        }
        if (i == 3) {
            return kk0.DownloadedItemsFirst;
        }
        k530.a();
        return null;
    }

    public static ak0 c(sji sjiVar) {
        l220 l220Var = sjiVar.e;
        return l220Var == null ? false : l220.b(l220Var.a, 1000L) ? ak0.Favorites : ak0.Custom;
    }

    public static long f(e020 e020Var) {
        ArrayList arrayListG = g(e020Var);
        int i = 0;
        if (!arrayListG.isEmpty()) {
            Iterator it = arrayListG.iterator();
            while (it.hasNext()) {
                if ((((b220) it.next()).f instanceof lf5) && (i = i + 1) < 0) {
                    iz4.o();
                    throw null;
                }
            }
        }
        return i;
    }

    public static ArrayList g(e020 e020Var) {
        List list = e020Var.e;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof b220) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean d(sji sjiVar) {
        h0t h0tVar = sjiVar.c;
        s9 s9Var = this.a;
        if (h0tVar != null) {
            ws10 ws10Var = s9Var.a.k;
            ws10Var.getClass();
            return ws10Var.r(h0tVar.a);
        }
        if (sjiVar.b == null) {
            return sjiVar.a;
        }
        ws10 ws10Var2 = s9Var.a.k;
        ws10Var2.getClass();
        return ws10Var2.r(ws10Var2.p());
    }

    public final String e(sji sjiVar) {
        h0t h0tVar = sjiVar.c;
        l220 l220Var = sjiVar.e;
        boolean zB = l220Var == null ? false : l220.b(l220Var.a, 1000L);
        s9 s9Var = this.a;
        if (zB) {
            return String.valueOf(((Number) s9Var.a(new pu10((byte) 2))).longValue());
        }
        if (h0tVar != null) {
            return String.valueOf(h0tVar.a);
        }
        Long l = sjiVar.b;
        return l != null ? String.valueOf(l) : String.valueOf(((Number) s9Var.a(new pu10((byte) 3))).longValue());
    }
}
