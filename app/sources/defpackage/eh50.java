package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class eh50 implements sl60 {
    public final /* synthetic */ byte a;
    public final rl60 b;
    public final wl60 c;
    public final tl60 d;

    public /* synthetic */ eh50(rl60 rl60Var, tl60 tl60Var, wl60 wl60Var, byte b) {
        this.a = b;
        this.b = rl60Var;
        this.d = tl60Var;
        this.c = wl60Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        tl60 tl60Var = this.d;
        wl60 wl60Var = this.c;
        rl60 rl60Var = this.b;
        switch (b) {
            case 0:
                return new wg50((Context) rl60Var.g(), (py40) tl60Var.a, (Executor) wl60Var.g(), (byte) 1);
            case 1:
                Context context = (Context) rl60Var.g();
                VersionInfoParcel versionInfoParcelA = ((su40) wl60Var).a();
                iv40 iv40Var = (iv40) tl60Var.a;
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                return new gh50(context, versionInfoParcelA, iv40Var, pp40Var);
            case 2:
                return new wg50((Context) rl60Var.g(), (vu40) tl60Var.a, (Executor) wl60Var.g(), (byte) 2);
            case 3:
                return new gh50((Context) rl60Var.g(), (vu40) tl60Var.a, ((su40) wl60Var).a());
            case 4:
                return new gi50((Context) rl60Var.g(), (Executor) wl60Var.g(), (mv40) tl60Var.a, (byte) 0);
            default:
                return new gi50((Context) rl60Var.g(), (Executor) wl60Var.g(), (mv40) tl60Var.a, (byte) 1);
        }
    }

    public /* synthetic */ eh50(rl60 rl60Var, wl60 wl60Var, tl60 tl60Var, byte b) {
        this.a = b;
        this.b = rl60Var;
        this.c = wl60Var;
        this.d = tl60Var;
    }
}
