package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzbud;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nd50 implements k250 {
    public final Context b;
    public final qo40 c;

    public nd50(Context context, qo40 qo40Var) {
        this.b = context;
        this.c = qo40Var;
    }

    @Override // defpackage.k250
    public final void T0(zp50 zp50Var) {
        if (TextUtils.isEmpty(((hp50) zp50Var.b.d).e)) {
            return;
        }
        qo40 qo40Var = this.c;
        Context context = this.b;
        qo40Var.getClass();
        if (((Boolean) qb40.d.c.a(xa40.r0)).booleanValue() && qo40Var.h(context) && qo40.j(context)) {
            synchronized (qo40Var.i) {
            }
        }
        this.c.n(this.b, "_aq", ((hp50) zp50Var.b.d).e, null);
    }

    @Override // defpackage.k250
    public final void q0(zzbud zzbudVar) {
    }
}
