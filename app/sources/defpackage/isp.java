package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class isp extends x3b {
    public final v2y h;

    public isp(String str, ptp ptpVar, n5b n5bVar, x5b x5bVar, int i) {
        x5b x5bVar2;
        if ((i & 16) != 0) {
            mn3 mn3Var = nn3.Companion;
            x5bVar2 = new x5b(new LinkedHashMap());
        } else {
            x5bVar2 = x5bVar;
        }
        ptpVar.getClass();
        super(str, ptpVar, x5bVar2, n5bVar, null, 64);
        this.h = myh.b(new qyn(this, (byte) 14));
    }

    @Override // defpackage.x3b
    public final /* synthetic */ List b() {
        return (List) this.h.getValue();
    }

    public final ptp c(String str, fsp fspVar) {
        str.getClass();
        fspVar.getClass();
        ptp ptpVarF = f(str);
        return ptpVarF == null ? d(str, fspVar) : ptpVarF;
    }

    public ptp d(String str, fsp fspVar) {
        x43 x43Var = (x43) fspVar;
        str.getClass();
        x43Var.getClass();
        return new z43(str, x43Var);
    }

    public egh e() {
        return u43.j;
    }

    public final ptp f(String str) {
        Object next;
        str.getClass();
        Iterator it = g().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.f(((ptp) next).getKey(), str)) {
                return (ptp) next;
            }
        }
        next = null;
        return (ptp) next;
    }

    public List g() {
        return u43.k;
    }
}
