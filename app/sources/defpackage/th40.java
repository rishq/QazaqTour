package defpackage;

import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class th40 implements jf40 {
    public final /* synthetic */ byte b = 1;
    public final Object c;
    public final Object d;
    public final Object e;

    public th40(h650 h650Var, b650 b650Var, t850 t850Var, pl60 pl60Var) {
        this.c = (ce40) h650Var.g.get(b650Var.a());
        this.d = t850Var;
        this.e = pl60Var;
    }

    @Override // defpackage.jf40
    public final void f(Object obj, Map map) {
        switch (this.b) {
            case 0:
                zvz.N("loadJavascriptEngine > /requestReload handler: Trying to acquire lock");
                synchronized (((wh40) this.e).a) {
                    try {
                        zvz.N("loadJavascriptEngine > /requestReload handler: Lock acquired");
                        zvz.V("JS Engine is requesting an update");
                        if (((wh40) this.e).g == 0) {
                            zvz.V("Starting reload.");
                            wh40 wh40Var = (wh40) this.e;
                            wh40Var.g = (byte) 2;
                            wh40Var.b();
                        }
                        ((hh40) this.c).i("/requestReload", (th40) ((ug10) this.d).c);
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                zvz.N("loadJavascriptEngine > /requestReload handler: Lock released");
                return;
            default:
                String str = (String) map.get("asset");
                try {
                    ((ce40) this.c).Z0((vd40) ((pl60) this.e).g(), str);
                    return;
                } catch (RemoteException e) {
                    zvz.X("Failed to call onCustomClick for asset " + str + ".", e);
                    return;
                }
        }
    }

    public th40(wh40 wh40Var, hh40 hh40Var, ug10 ug10Var) {
        this.c = hh40Var;
        this.d = ug10Var;
        this.e = wh40Var;
    }
}
