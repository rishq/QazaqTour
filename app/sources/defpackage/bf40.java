package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class bf40 implements jf40 {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;

    public bf40(n550 n550Var, View view) {
        this.b = (byte) 1;
        this.c = new WeakReference(n550Var);
        if (((Boolean) qb40.d.c.a(xa40.wc)).booleanValue()) {
            this.d = new WeakReference(view);
        } else {
            this.d = new WeakReference(null);
        }
    }

    @Override // defpackage.jf40
    public final void f(Object obj, Map map) {
        switch (this.b) {
            case 0:
                gt40 gt40Var = (gt40) obj;
                if40.b(map, (o450) this.c);
                String str = (String) map.get("u");
                if (str == null) {
                    zvz.W("URL missing from click GMSG.");
                    return;
                }
                yw40 yw40Var = (yw40) this.d;
                a660 a660VarR = a660.r(if40.a(gt40Var, str));
                byte b = 0;
                cf40 cf40Var = new cf40(yw40Var, str, b);
                pp40 pp40Var = qp40.a;
                y460 y460VarH = ha50.h(a660VarR, cf40Var, pp40Var);
                y460VarH.k(new d660(y460VarH, new hf40(gt40Var), b), pp40Var);
                return;
            case 1:
                n550 n550Var = (n550) ((WeakReference) this.c).get();
                if (n550Var == null) {
                    return;
                }
                n550Var.g.i();
                qa40 qa40Var = xa40.wc;
                qb40 qb40Var = qb40.d;
                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                    View view = (View) ((WeakReference) this.d).get();
                    fp50 fp50Var = n550Var.j;
                    p650 p650Var = n550Var.D;
                    p650Var.getClass();
                    if (!((Boolean) qb40Var.c.a(qa40Var)).booleanValue() || view == null) {
                        return;
                    }
                    String str2 = true != r2j.Z(view) ? "0" : "1";
                    f000 f000VarA = p650Var.a.a();
                    f000VarA.B("action", "hcp");
                    f000VarA.B("hcp", str2);
                    f000VarA.H(fp50Var);
                    f000VarA.Q();
                    return;
                }
                return;
            case 2:
                r650 r650Var = (r650) this.c;
                try {
                    r650Var.g = Long.valueOf(Long.parseLong((String) map.get("timestamp")));
                } catch (NumberFormatException unused) {
                    zvz.T("Failed to call parse unconfirmedClickTimestamp.");
                }
                je40 je40Var = (je40) this.d;
                r650Var.f = (String) map.get("id");
                String str3 = (String) map.get("asset_id");
                if (je40Var == null) {
                    zvz.R("Received unconfirmed click but UnconfirmedClickListener is null.");
                    return;
                }
                try {
                    Parcel parcelL0 = je40Var.l0();
                    parcelL0.writeString(str3);
                    je40Var.E1(1, parcelL0);
                    return;
                } catch (RemoteException e) {
                    zvz.Y("#007 Could not call remote method.", e);
                    return;
                }
                break;
            case 3:
                h950 h950Var = (h950) this.c;
                gt40 gt40Var2 = (gt40) this.d;
                mx40 mx40Var = h950Var.i;
                synchronized (mx40Var) {
                    mx40Var.d.add(gt40Var2);
                    ix40 ix40Var = mx40Var.b;
                    gt40Var2.c1("/updateActiveView", ix40Var.e);
                    gt40Var2.c1("/untrackActiveViewUnit", ix40Var.f);
                }
                return;
            default:
                gt40 gt40Var3 = (gt40) obj;
                String str4 = (String) map.get("u");
                if (str4 == null) {
                    zvz.W("URL missing from httpTrack GMSG.");
                    return;
                }
                fp50 fp50VarV = gt40Var3.V();
                if (fp50VarV != null && !fp50VarV.i0) {
                    ((it50) this.c).a(str4, fp50VarV.x0, null);
                    return;
                }
                hp50 hp50VarN0 = gt40Var3.n0();
                if (hp50VarN0 == null) {
                    g470.A.g.h("BufferingGmsgHandlers.getBufferingHttpTrackGmsgHandler", new IllegalArgumentException("Common configuration cannot be null"));
                    return;
                }
                cf50 cf50Var = (cf50) this.d;
                g470.A.getClass();
                w040 w040Var = new w040(System.currentTimeMillis(), hp50VarN0.b, str4, 2);
                cf50Var.getClass();
                cf50Var.b(new f000((Object) cf50Var, (Object) w040Var, (byte) 21));
                return;
        }
    }

    public /* synthetic */ bf40(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
