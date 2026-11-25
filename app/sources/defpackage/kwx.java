package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class kwx {
    public static final bgl a;

    static {
        oua ouaVar = oua.a;
        baa baaVar = new baa(oua.b, k2x.f);
        ln4 ln4Var = ln4.INTERFACE;
        ckl cklVarG = k2x.g.a.g();
        vbj vbjVar = fcj.e;
        bgl bglVar = new bgl(baaVar, ln4Var, cklVarG, vbjVar);
        i6l i6lVar = i6l.ABSTRACT;
        if (i6lVar == null) {
            bgl.p0(6);
            throw null;
        }
        bglVar.i = i6lVar;
        z69 z69Var = a79.e;
        if (z69Var == null) {
            bgl.p0(9);
            throw null;
        }
        bglVar.j = z69Var;
        List listC = a.c(u310.u0(bglVar, sc20.IN_VARIANCE, ckl.e("T"), 0, vbjVar));
        if (listC == null) {
            bgl.p0(14);
            throw null;
        }
        if (bglVar.l != null) {
            bwm.w(bglVar.getName(), "Type parameters are already set for ");
            return;
        }
        ArrayList arrayList = new ArrayList(listC);
        bglVar.l = arrayList;
        bglVar.k = new sn4(bglVar, arrayList, bglVar.m, bglVar.n);
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            bgl.p0(13);
            throw null;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((zm4) ((q4e) it.next())).i = bglVar.H();
        }
        a = bglVar;
    }
}
