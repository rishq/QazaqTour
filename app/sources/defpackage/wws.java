package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wws {
    public final s9 a;

    public wws(s9 s9Var) {
        s9Var.getClass();
        this.a = s9Var;
    }

    public final vws a(ArrayList arrayList, Map map, int i) {
        crt crtVarB0;
        uws uwsVar;
        map.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (Iterator it = arrayList.iterator(); it.hasNext(); it = it) {
            kfo kfoVar = (kfo) it.next();
            Long lQ0 = StringsKt.q0(kfoVar.e.a);
            long jLongValue = lQ0 != null ? lQ0.longValue() : 0L;
            ws10 ws10Var = this.a.a.k;
            ws10Var.getClass();
            boolean zR = ws10Var.r(jLongValue);
            lr10 lr10Var = (lr10) map.get(Long.valueOf(jLongValue));
            if (lr10Var == null || (crtVarB0 = szi.b0(lr10Var)) == null) {
                crtVarB0 = crt.Hidden;
            }
            if (zR || crtVarB0.shouldShowStatus()) {
                boolean z = lr10Var != null ? lr10Var.f : false;
                long j = kfoVar.f;
                jfo jfoVar = kfoVar.e;
                cpy cpyVarI = zfj.I(jfoVar.b, jfoVar.c);
                Integer num = kfoVar.b;
                Float fValueOf = num != null ? Float.valueOf(num.intValue()) : null;
                String string = kfoVar.c.toString();
                string.getClass();
                String str = kfoVar.a;
                woy woyVar = str != null ? new woy(str) : null;
                woy woyVar2 = woyVar;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, kfoVar.d));
                for (Iterator it2 = r3.iterator(); it2.hasNext(); it2 = it2) {
                    arrayList3.add(new p6y((String) it2.next()));
                }
                uwsVar = new uws(j, jLongValue, cpyVarI, fValueOf, string, woyVar2, null, isg.c0(arrayList3), zR, zR ? null : new sws(crtVarB0 == crt.Following, z));
            } else {
                uwsVar = null;
            }
            if (uwsVar != null) {
                arrayList2.add(uwsVar);
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        int iD = ixr.d(i, 2, 20);
        int size = arrayList2.size();
        rws owsVar = qws.a;
        if (size > 2) {
            if (i >= 20 || i >= arrayList2.size()) {
                owsVar = new nws();
            } else if (i < arrayList2.size()) {
                owsVar = new ows();
            }
        }
        return new vws(arrayList2, iD, false, owsVar, riy.Size300, true);
    }
}
