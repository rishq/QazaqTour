package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class oz6 implements sl60 {
    public final /* synthetic */ byte a;
    public final iu40 b;
    public final su40 c;

    public /* synthetic */ oz6(iu40 iu40Var, su40 su40Var, byte b) {
        this.a = b;
        this.b = iu40Var;
        this.c = su40Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        su40 su40Var = this.c;
        iu40 iu40Var = this.b;
        switch (b) {
            case 0:
                return new pl40((Context) iu40Var.g(), (VersionInfoParcel) su40Var.g());
            case 1:
                return new fc50(iu40Var.a(), su40Var.a());
            default:
                Context contextA = iu40Var.a();
                qa40 qa40Var = xa40.a;
                return new tp50(contextA, qb40.d.a.a(), su40Var.a());
        }
    }
}
