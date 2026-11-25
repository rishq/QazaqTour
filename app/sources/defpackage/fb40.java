package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fb40 extends xv7 {
    public final /* synthetic */ gb40 a;

    public fb40(gb40 gb40Var) {
        this.a = gb40Var;
    }

    @Override // defpackage.xv7
    public final void e(int i, Bundle bundle) {
        if (((Boolean) qb40.d.c.a(xa40.u4)).booleanValue()) {
            gb40 gb40Var = this.a;
            if (gb40Var.e != null) {
                qp40.a.execute(new xw3((Object) gb40Var, i, (byte) 6));
            }
        }
    }
}
