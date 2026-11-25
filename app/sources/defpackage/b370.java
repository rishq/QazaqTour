package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class b370 extends sy30 {
    public final boolean d;
    public final boolean e;
    public final /* synthetic */ wr60 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b370(wr60 wr60Var, boolean z, boolean z2) {
        super("log");
        this.f = wr60Var;
        this.d = z;
        this.e = z2;
    }

    @Override // defpackage.sy30
    public final b140 a(gi40 gi40Var, List list) {
        y450.k(1, "log", list);
        int size = list.size();
        g540 g540Var = b140.p1;
        wr60 wr60Var = this.f;
        if (size == 1) {
            ((ym60) wr60Var.e).c(i170.zzc, ((g620) gi40Var.d).p(gi40Var, (b140) list.get(0)).d(), Collections.EMPTY_LIST, this.d, this.e);
            return g540Var;
        }
        b140 b140Var = (b140) list.get(0);
        g620 g620Var = (g620) gi40Var.d;
        g620 g620Var2 = (g620) gi40Var.d;
        i170 i170VarZza = i170.zza(y450.j(g620Var.p(gi40Var, b140Var).c().doubleValue()));
        String strD = g620Var2.p(gi40Var, (b140) list.get(1)).d();
        if (list.size() == 2) {
            ((ym60) wr60Var.e).c(i170VarZza, strD, Collections.EMPTY_LIST, this.d, this.e);
            return g540Var;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 2; i < Math.min(list.size(), 5); i++) {
            arrayList.add(g620Var2.p(gi40Var, (b140) list.get(i)).d());
        }
        ((ym60) wr60Var.e).c(i170VarZza, strD, arrayList, this.d, this.e);
        return g540Var;
    }
}
