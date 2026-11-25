package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class uos {
    public ceh b(Class cls) {
        return new qn4(cls);
    }

    public afh c(Class cls) {
        return new sro(cls);
    }

    public fgh d(fgh fghVar) {
        g410 g410Var = (g410) fghVar;
        return new g410(fghVar.o(), fghVar.getArguments(), g410Var.s(), g410Var.n() | 2);
    }

    public String j(j4e j4eVar) {
        String string = j4eVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String k(unh unhVar) {
        return j(unhVar);
    }

    public void l(igh ighVar, List list) {
        ((y310) ighVar).o(list);
    }

    public fgh m(peh pehVar, List list, boolean z) {
        return new g410(pehVar, list, z);
    }

    public igh n(ceh cehVar, rgh rghVar) {
        return new y310(cehVar, rghVar);
    }

    public dfh a(u4e u4eVar) {
        return u4eVar;
    }

    public lfh e(hhl hhlVar) {
        return hhlVar;
    }

    public nfh f(jhl jhlVar) {
        return jhlVar;
    }

    public zfh g(ikr ikrVar) {
        return ikrVar;
    }

    public bgh h(kkr kkrVar) {
        return kkrVar;
    }

    public cgh i(mkr mkrVar) {
        return mkrVar;
    }
}
