package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class fnl {
    public final vwl a;
    public final int b;
    public final String c;
    public final Map d;
    public final LinkedHashMap e;
    public final ArrayList f;
    public final LinkedHashMap g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public fnl(vwl vwlVar, ceh cehVar, Map map) {
        this(vwlVar, cehVar != null ? zfj.J(jq6.g0(cehVar)) : -1, cehVar != null ? zfj.L(jq6.g0(cehVar), map) : null);
        map.getClass();
        if (cehVar != null) {
            for (jkl jklVar : zfj.K(jq6.g0(cehVar), map)) {
                this.e.put(jklVar.d(), jklVar.c());
            }
        }
        this.d = map;
    }

    public enl a() {
        enl enlVarB = b();
        enlVarB.e = null;
        m050 m050Var = enlVarB.c;
        for (Map.Entry entry : this.e.entrySet()) {
            String str = (String) entry.getKey();
            mml mmlVar = (mml) entry.getValue();
            str.getClass();
            mmlVar.getClass();
            m050Var.a(str, mmlVar);
        }
        for (bnl bnlVar : this.f) {
            bnlVar.getClass();
            m050Var.b(bnlVar);
        }
        for (Map.Entry entry2 : this.g.entrySet()) {
            enlVarB.n(((Number) entry2.getKey()).intValue(), (kml) entry2.getValue());
        }
        String str2 = this.c;
        if (str2 != null) {
            m050Var.m(str2);
        }
        int i = this.b;
        if (i != -1) {
            m050Var.k(i);
        }
        return enlVarB;
    }

    public enl b() {
        return this.a.a();
    }

    public fnl(vwl vwlVar, int i, String str) {
        this.a = vwlVar;
        this.b = i;
        this.c = str;
        this.e = new LinkedHashMap();
        this.f = new ArrayList();
        this.g = new LinkedHashMap();
    }
}
