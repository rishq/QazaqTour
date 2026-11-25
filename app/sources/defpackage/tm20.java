package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class tm20 {
    public static final nu2 c;
    public static final Logger d;
    public final HashMap a = new HashMap();
    public final ArrayList b;

    static {
        fj20 fj20VarA = rv2.a();
        c = new nu2(new tt2(), new rv2(fj20VarA.a, fj20VarA.b, fj20VarA.c), 2000, i4n.INSTANCE);
        d = Logger.getLogger(tm20.class.getName());
    }

    public tm20(ArrayList arrayList) {
        ltg[] ltgVarArrValues = ltg.values();
        if (ltgVarArrValues.length <= 0) {
            this.b = arrayList;
        } else {
            ltg ltgVar = ltgVarArrValues[0];
            rv2.a();
            throw null;
        }
    }
}
