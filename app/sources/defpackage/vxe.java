package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vxe {
    public final n030 a;
    public final o220 b;
    public final s9 c;
    public final voe d;
    public final xyb e;
    public final sx5 f;
    public final slw g;
    public final tfj h;
    public final io6 i;

    public vxe(n030 n030Var, o220 o220Var, s9 s9Var, voe voeVar, xyb xybVar, sx5 sx5Var, hw5 hw5Var, slw slwVar, tfj tfjVar, io6 io6Var) {
        o220Var.getClass();
        s9Var.getClass();
        slwVar.getClass();
        tfjVar.getClass();
        io6Var.getClass();
        this.a = n030Var;
        this.b = o220Var;
        this.c = s9Var;
        this.d = voeVar;
        this.e = xybVar;
        this.f = sx5Var;
        this.g = slwVar;
        this.h = tfjVar;
        this.i = io6Var;
    }

    public static ycd a(vxe vxeVar, List list, e60 e60Var, l22 l22Var, boolean z, int i) {
        w6v w6vVar = w6v.NARROW;
        e60 e60Var2 = (i & 4) != 0 ? null : e60Var;
        l22 l22Var2 = (i & 8) != 0 ? null : l22Var;
        vxeVar.getClass();
        list.getClass();
        w6vVar.getClass();
        ws10 ws10Var = vxeVar.c.a.k;
        ws10Var.getClass();
        long jP = ws10Var.p();
        xyb xybVar = vxeVar.e;
        List list2 = list;
        int iA = rjk.a(jz4.q(10, list2));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            y60 y60Var = ((t60) it.next()).f;
            linkedHashMap.put(new v30(y60Var.b), new r30(y60Var.d));
        }
        ucb ucbVarH = xybVar.h(linkedHashMap);
        ucb ucbVar = new ucb(ucbVarH, vxeVar, (byte) 19);
        int i2 = ued.a;
        return p45.G(ut3.f0(((p320) vxeVar.b).d(jP), ucbVarH, new w8b(ucbVar, (byte) 2), ((cmw) vxeVar.g).b(), new uxe(vxeVar, list, e60Var2, l22Var2, w6vVar, z, null)), vxeVar.i);
    }
}
