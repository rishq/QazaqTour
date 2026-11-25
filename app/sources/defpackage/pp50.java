package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pp50 implements to1 {
    public final /* synthetic */ fe20 a;

    public pp50(fe20 fe20Var) {
        this.a = fe20Var;
    }

    @Override // defpackage.lq60
    public final void a(long j, Bundle bundle, String str, String str2) {
        if (str == null || u740.a.contains(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str2);
        bundle2.putLong("timestampInMillis", j);
        bundle2.putBundle("params", bundle);
        ((s39) this.a.c).H(3, bundle2);
    }
}
