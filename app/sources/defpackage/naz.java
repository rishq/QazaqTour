package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class naz implements maz {
    public final tq2 a;

    public naz(tq2 tq2Var) {
        tq2Var.getClass();
        this.a = tq2Var;
    }

    @Override // defpackage.maz
    public final Map a() {
        List list = this.a.a;
        int i = o0s.d;
        Map o0sVar = list.isEmpty() ? Collections.EMPTY_MAP : new o0s(list);
        o0sVar.getClass();
        return o0sVar;
    }
}
