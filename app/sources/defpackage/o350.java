package defpackage;

import android.os.Bundle;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o350 implements to1 {
    public final /* synthetic */ m330 a;

    public o350(m330 m330Var) {
        this.a = m330Var;
    }

    @Override // defpackage.lq60
    public final void a(long j, Bundle bundle, String str, String str2) {
        m330 m330Var = this.a;
        if (((HashSet) m330Var.c).contains(str2)) {
            Bundle bundle2 = new Bundle();
            cgg cggVar = u740.a;
            String strV = si3.V(str2);
            if (strV != null) {
                str2 = strV;
            }
            bundle2.putString("events", str2);
            ((s39) m330Var.d).H(2, bundle2);
        }
    }
}
