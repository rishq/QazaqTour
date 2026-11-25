package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yr50 implements c450, e150, e450 {
    public final hs50 b;
    public final ds50 c;

    public yr50(Context context, hs50 hs50Var) {
        this.b = hs50Var;
        this.c = cs50.a(13, context);
    }

    @Override // defpackage.c450
    public final void T() {
        if (((Boolean) xb40.d.e()).booleanValue()) {
            this.c.e();
        }
    }

    @Override // defpackage.e150
    public final void l(zze zzeVar) {
        if (((Boolean) xb40.d.e()).booleanValue()) {
            String string = zzeVar.Z().toString();
            ds50 ds50Var = this.c;
            ds50Var.t(string);
            ds50Var.d(false);
            this.b.a(ds50Var);
        }
    }

    @Override // defpackage.e450
    public final void n() {
        if (((Boolean) xb40.d.e()).booleanValue()) {
            ds50 ds50Var = this.c;
            ds50Var.d(true);
            this.b.a(ds50Var);
        }
    }

    @Override // defpackage.c450
    public final void a() {
    }

    @Override // defpackage.e450
    public final void i() {
    }
}
