package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nxs implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ e1i c;
    public final /* synthetic */ int d;

    public /* synthetic */ nxs(e1i e1iVar, int i, byte b) {
        this.b = b;
        this.c = e1iVar;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        int iE = this.d;
        e1i e1iVar = this.c;
        switch (b) {
            case 0:
                s0i s0iVarH = e1iVar.h();
                xs3 xs3Var = e1iVar.e;
                if (!s0iVarH.k.isEmpty() && xs3Var.d() == 0) {
                    iE = xs3Var.e();
                }
                return Integer.valueOf(iE);
            default:
                e1iVar.getClass();
                List listZ = si3.z(e1iVar);
                ArrayList arrayList = new ArrayList(jz4.q(10, listZ));
                Iterator it = listZ.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((t0i) it.next()).a));
                }
                boolean z = false;
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        if (((Number) it2.next()).intValue() == iE) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
        }
    }
}
