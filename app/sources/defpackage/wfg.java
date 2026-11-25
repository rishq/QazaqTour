package defpackage;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wfg implements Serializable {
    public final Object[] b;
    public final Object[] c;

    public wfg(xfg xfgVar) {
        int i = ((hqs) xfgVar).g;
        Object[] objArr = new Object[i];
        Object[] objArr2 = new Object[i];
        oc10 it = xfgVar.entrySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            objArr[i2] = entry.getKey();
            objArr2[i2] = entry.getValue();
            i2++;
        }
        this.b = objArr;
        this.c = objArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object readResolve() {
        Object[] objArr = this.b;
        boolean z = objArr instanceof cgg;
        Object[] objArr2 = this.c;
        if (!z) {
            pl1 pl1Var = new pl1(objArr.length);
            for (int i = 0; i < objArr.length; i++) {
                pl1Var.g(objArr[i], objArr2[i]);
            }
            return pl1Var.d(true);
        }
        cgg cggVar = (cgg) objArr;
        pl1 pl1Var2 = new pl1(cggVar.size());
        oc10 it = cggVar.iterator();
        oc10 it2 = ((jfg) objArr2).iterator();
        while (it.hasNext()) {
            pl1Var2.g(it.next(), it2.next());
        }
        return pl1Var2.d(true);
    }
}
