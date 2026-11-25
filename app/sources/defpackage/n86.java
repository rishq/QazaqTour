package defpackage;

import android.os.Handler;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n86 implements txs {
    public final x76 b;
    public Handler c;
    public final vqw d = new vqw(new m86(this, 0));
    public boolean e = true;
    public final m86 f = new m86(this, 1);
    public final ArrayList g = new ArrayList();

    public n86(x76 x76Var) {
        this.b = x76Var;
    }

    @Override // defpackage.txs
    public final void d() {
        this.d.e();
    }

    @Override // defpackage.txs
    public final void k() {
        vqw vqwVar = this.d;
        o6s o6sVar = vqwVar.h;
        if (o6sVar != null) {
            o6sVar.d();
        }
        vqwVar.a();
    }

    @Override // defpackage.txs
    public final void i() {
    }
}
