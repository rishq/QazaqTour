package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uu40 implements sl60 {
    public final iu40 a;
    public final rl60 b;

    public uu40(iu40 iu40Var, rl60 rl60Var) {
        this.a = iu40Var;
        this.b = rl60Var;
    }

    @Override // defpackage.wl60
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final f2w g() {
        Context contextA = this.a.a();
        is50 is50Var = (is50) this.b.g();
        g470.a().E(contextA, VersionInfoParcel.Z(), is50Var);
        Charset charset = ei40.a;
        fi40 fi40VarE = g470.a().E(contextA, VersionInfoParcel.Z(), is50Var);
        xpu xpuVar = ei40.b;
        return new f2w(contextA, fi40VarE.a("google.afma.sdkConstants.getSdkConstants", xpuVar, xpuVar), VersionInfoParcel.Z());
    }
}
