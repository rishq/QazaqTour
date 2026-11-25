package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pm20 extends rm20 {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ pvv c;

    public pm20(pvv pvvVar) {
        this.c = pvvVar;
    }

    @Override // defpackage.rm20, defpackage.qm20
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        qm20 qm20Var = (qm20) this.c.e;
        if (qm20Var != null) {
            qm20Var.b();
        }
    }

    @Override // defpackage.qm20
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        pvv pvvVar = this.c;
        if (i == ((ArrayList) pvvVar.c).size()) {
            qm20 qm20Var = (qm20) pvvVar.e;
            if (qm20Var != null) {
                qm20Var.c();
            }
            this.b = 0;
            this.a = false;
            pvvVar.b = false;
        }
    }
}
