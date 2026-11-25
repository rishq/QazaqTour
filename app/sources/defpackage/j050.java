package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j050 implements q150, l150 {
    public final fp50 b;

    public j050(fp50 fp50Var) {
        this.b = fp50Var;
    }

    @Override // defpackage.q150
    public final void D0() {
        kl40 kl40Var = this.b.d0;
        if (kl40Var == null || !kl40Var.c) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (((String) kl40Var.b).isEmpty()) {
            return;
        }
        arrayList.add((String) kl40Var.b);
    }

    @Override // defpackage.l150
    public final void C(Context context) {
    }

    @Override // defpackage.l150
    public final void s(Context context) {
    }

    @Override // defpackage.l150
    public final void t(Context context) {
    }
}
