package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class at00 implements ja6, p33 {
    public final boolean a;
    public final ArrayList b = new ArrayList();
    public final sxv c;
    public final ecd d;
    public final ecd e;
    public final ecd f;

    public at00(v33 v33Var, djs djsVar) {
        this.a = djsVar.c;
        this.c = (sxv) djsVar.d;
        ecd ecdVarA0 = djsVar.b.a0();
        this.d = ecdVarA0;
        ecd ecdVarA1 = ((jb1) djsVar.e).a0();
        this.e = ecdVarA1;
        ecd ecdVarA2 = ((jb1) djsVar.f).a0();
        this.f = ecdVarA2;
        v33Var.f(ecdVarA0);
        v33Var.f(ecdVarA1);
        v33Var.f(ecdVarA2);
        ecdVarA0.a(this);
        ecdVarA1.a(this);
        ecdVarA2.a(this);
    }

    @Override // defpackage.p33
    public final void a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            ((p33) arrayList.get(i)).a();
            i++;
        }
    }

    public final void c(p33 p33Var) {
        this.b.add(p33Var);
    }

    @Override // defpackage.ja6
    public final void b(List list, List list2) {
    }
}
