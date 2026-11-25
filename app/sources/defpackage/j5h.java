package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class j5h {
    public static final Map a;
    public static final Map b;
    public static final LinkedHashMap c;

    static {
        rg1 rg1Var = rg1.FIELD;
        rg1 rg1Var2 = rg1.METHOD_RETURN_TYPE;
        rg1 rg1Var3 = rg1.VALUE_PARAMETER;
        List listJ = iz4.j(rg1Var, rg1Var2, rg1Var3, rg1.TYPE_PARAMETER_BOUNDS, rg1.TYPE_USE);
        List listC = a.c(rg1Var3);
        evd evdVar = cbh.a;
        uen uenVar = uen.NOT_NULL;
        List list = listJ;
        Map mapE = sjk.e(new Pair(evdVar, new i5h(new l730(uenVar, false), list, false, true, true)), new Pair(cbh.b, new i5h(new l730(uenVar, false), list, false, true, true)), new Pair(cbh.c, new i5h(new l730(uen.FORCE_FLEXIBILITY, false), list, 4)));
        a = mapE;
        List list2 = listC;
        Map mapE2 = sjk.e(new Pair(cbh.h, new i5h(new l730(uenVar, false), list2, 28)), new Pair(cbh.i, new i5h(new l730(uen.NULLABLE, false), list2, 28)));
        b = mapE2;
        c = sjk.h(mapE, mapE2);
    }

    public static final LinkedHashMap a() {
        return c;
    }

    public static final Map b() {
        return a;
    }
}
