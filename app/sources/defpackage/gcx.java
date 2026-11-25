package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gcx implements cqv {
    public final /* synthetic */ hcx a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ mq10 d;
    public final /* synthetic */ ev2 e;
    public final /* synthetic */ ev2 f;

    public /* synthetic */ gcx(hcx hcxVar, String str, String str2, mq10 mq10Var, ev2 ev2Var, ev2 ev2Var2) {
        this.a = hcxVar;
        this.b = str;
        this.c = str2;
        this.d = mq10Var;
        this.e = ev2Var;
        this.f = ev2Var2;
    }

    @Override // defpackage.cqv
    public final void a(gqv gqvVar, dqv dqvVar) {
        hcx hcxVar = this.a;
        if (hcxVar.c() == null) {
            return;
        }
        hcxVar.C();
        hcxVar.B(hcxVar.D(this.b, this.c, this.d, this.e, this.f));
        hcxVar.p();
        no20 no20Var = hcxVar.r;
        no20Var.getClass();
        egj.R();
        Iterator it = no20Var.b.iterator();
        while (it.hasNext()) {
            no20Var.c((iq10) it.next());
        }
    }
}
