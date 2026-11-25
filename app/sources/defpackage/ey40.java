package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ey40 implements q150 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ VersionInfoParcel d;
    public final /* synthetic */ fp50 e;
    public final /* synthetic */ dq50 f;

    public /* synthetic */ ey40(Context context, VersionInfoParcel versionInfoParcel, fp50 fp50Var, dq50 dq50Var, byte b) {
        this.b = b;
        this.c = context;
        this.d = versionInfoParcel;
        this.e = fp50Var;
        this.f = dq50Var;
    }

    @Override // defpackage.q150
    public final void D0() {
        byte b = this.b;
        VersionInfoParcel versionInfoParcel = this.d;
        fp50 fp50Var = this.e;
        dq50 dq50Var = this.f;
        Context context = this.c;
        switch (b) {
            case 0:
                g470.A.m.i(context, versionInfoParcel.b, fp50Var.C.toString(), dq50Var.f);
                break;
            default:
                g470.A.m.i(context, versionInfoParcel.b, fp50Var.C.toString(), dq50Var.f);
                break;
        }
    }
}
