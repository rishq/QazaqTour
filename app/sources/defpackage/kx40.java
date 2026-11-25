package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kx40 implements sl60 {
    public final /* synthetic */ byte a;
    public final wl60 b;
    public final rl60 c;

    public /* synthetic */ kx40(rl60 rl60Var, rl60 rl60Var2, byte b) {
        this.a = b;
        this.c = rl60Var;
        this.b = rl60Var2;
    }

    public ji50 a() {
        return new ji50((aj50) this.c.g(), (o950) this.b.g());
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        wl60 wl60Var = this.b;
        rl60 rl60Var = this.c;
        switch (b) {
            case 0:
                return new jx40(((iu40) wl60Var).a(), (q540) rl60Var.g());
            case 1:
                return new sz40((vl8) wl60Var.g(), (fp40) rl60Var.g());
            case 2:
                return new v740((Context) wl60Var.g(), (do40) rl60Var.g());
            case 3:
                return new i450((m250) rl60Var.g(), (Executor) wl60Var.g());
            case 4:
                return new i450((m250) rl60Var.g(), (Executor) wl60Var.g());
            case 5:
                return new i450((m250) rl60Var.g(), (Executor) wl60Var.g());
            case 6:
                return new i450((m250) rl60Var.g(), (Executor) wl60Var.g());
            case 7:
                return new i450((m250) rl60Var.g(), (Executor) wl60Var.g());
            case 8:
                return new i450((m250) rl60Var.g(), (Executor) wl60Var.g());
            case 9:
                return new i450((m250) rl60Var.g(), (Executor) wl60Var.g());
            case 10:
                return new i450((m250) rl60Var.g(), (Executor) wl60Var.g());
            case 11:
                return a();
            default:
                lpi lpiVar = (lpi) rl60Var.g();
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                return new hk50(lpiVar, pp40Var, (ScheduledExecutorService) wl60Var.g(), (byte) 0);
        }
    }

    public /* synthetic */ kx40(wl60 wl60Var, rl60 rl60Var, byte b) {
        this.a = b;
        this.b = wl60Var;
        this.c = rl60Var;
    }
}
