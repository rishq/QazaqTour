package defpackage;

import java.io.FileNotFoundException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m8k implements pe5, ifw {
    public final /* synthetic */ byte b;
    public final /* synthetic */ t8k c;
    public final /* synthetic */ long d;

    public /* synthetic */ m8k(t8k t8kVar, long j, byte b) {
        this.b = b;
        this.c = t8kVar;
        this.d = j;
    }

    @Override // defpackage.ifw
    public void c(qew qewVar) {
        v78 v78Var = this.c.s;
        long j = this.d;
        a8k a8kVarU = v78Var.u(j);
        if (a8kVarU != null) {
            qewVar.b(a8kVarU);
        } else {
            qewVar.a(new FileNotFoundException(d6e.i(j, "could not find map photo of local id ")));
        }
    }

    @Override // defpackage.pe5
    public void d(ee5 ee5Var) {
        byte b = this.b;
        long j = this.d;
        t8k t8kVar = this.c;
        switch (b) {
            case 0:
                v78 v78Var = t8kVar.s;
                if (v78Var.l.p(j) != null) {
                    v78Var.l.j(j);
                }
                ee5Var.a();
                break;
            default:
                v78 v78Var2 = t8kVar.s;
                w8k w8kVarP = v78Var2.l.p(j);
                if (w8kVarP != null) {
                    if (w8kVarP.b == 0) {
                        v78Var2.l.j(j);
                    } else {
                        w8kVarP.o = true;
                        v78Var2.l.L(w8kVarP);
                    }
                }
                ee5Var.a();
                break;
        }
    }
}
