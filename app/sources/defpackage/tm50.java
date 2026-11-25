package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tm50 implements nm50 {
    public final int a;
    public final int b;

    public tm50(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.nm50
    public final void c(Object obj) {
        int i;
        Bundle bundle = ((k050) obj).a;
        int i2 = this.a;
        if (i2 == -1 || (i = this.b) == -1) {
            return;
        }
        bundle.putInt("sessions_without_flags", i2);
        bundle.putInt("crashes_without_flags", i);
        ua40 ua40Var = ua40.f;
        if (qb40.d.c.j) {
            bundle.putBoolean("did_reset", true);
        }
    }

    @Override // defpackage.nm50
    public final /* synthetic */ void a(Object obj) {
    }
}
