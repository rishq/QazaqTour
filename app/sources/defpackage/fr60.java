package defpackage;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzae;
import com.google.android.gms.measurement.internal.zzon;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class fr60 implements Runnable {
    public final /* synthetic */ byte b = 0;
    public /* synthetic */ Bundle c;
    public /* synthetic */ uq60 d;

    public fr60(uq60 uq60Var, Bundle bundle) {
        this.c = bundle;
        this.d = uq60Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        switch (this.b) {
            case 0:
                uq60 uq60Var = this.d;
                Bundle bundle2 = this.c;
                vp40 vp40Var = uq60Var.x;
                ln60 ln60Var = (ln60) uq60Var.c;
                if (bundle2.isEmpty()) {
                    bundle = bundle2;
                } else {
                    Bundle bundleD = uq60Var.K1().B.d();
                    wu30 wu30Var = ln60Var.h;
                    bundle = wu30Var.e2(null, se40.g1) ? new Bundle(bundleD) : bundleD;
                    for (String str : bundle2.keySet()) {
                        Object obj = bundle2.get(str);
                        if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                            uq60Var.Q1();
                            if (qy60.F2(obj)) {
                                uq60Var.Q1();
                                qy60.y2(vp40Var, null, 27, null, null, 0);
                            }
                            uq60Var.j().m.c("Invalid default event parameter type. Name, value", str, obj);
                        } else if (qy60.a3(str)) {
                            uq60Var.j().m.a(str, "Invalid default event parameter name. Name");
                        } else if (obj == null) {
                            bundle.remove(str);
                        } else {
                            qy60 qy60VarQ1 = uq60Var.Q1();
                            wu30Var.getClass();
                            if (qy60VarQ1.H2("param", str, 500, obj)) {
                                uq60Var.Q1().o2(bundle, str, obj);
                            }
                        }
                    }
                    uq60Var.Q1();
                    int i = wu30Var.Q1().M2(201500000) ? 100 : 25;
                    if (bundle.size() > i) {
                        int i2 = 0;
                        for (String str2 : new TreeSet(bundle.keySet())) {
                            i2++;
                            if (i2 > i) {
                                bundle.remove(str2);
                            }
                        }
                        uq60Var.Q1();
                        qy60.y2(vp40Var, null, 26, null, null, 0);
                        uq60Var.j().m.b("Too many default event parameters set. Discarding beyond event parameter limit");
                    }
                }
                uq60Var.K1().B.n(bundle);
                if (!bundle2.isEmpty() || ln60Var.h.e2(null, se40.e1)) {
                    ou60 ou60VarQ = ln60Var.q();
                    ou60VarQ.S1();
                    ou60VarQ.Y1();
                    ou60VarQ.c2(new cv60(ou60VarQ, ou60VarQ.n2(false), bundle));
                }
                break;
            default:
                uq60 uq60Var2 = this.d;
                Bundle bundle3 = this.c;
                uq60Var2.S1();
                uq60Var2.Y1();
                String string = bundle3.getString("name");
                cn1.u(string);
                ln60 ln60Var2 = (ln60) uq60Var2.c;
                if (!ln60Var2.f()) {
                    uq60Var2.j().p.b("Conditional property not cleared since app measurement is disabled");
                } else {
                    zzon zzonVar = new zzon(0L, null, string, "");
                    try {
                        qy60 qy60VarQ2 = uq60Var2.Q1();
                        bundle3.getString("app_id");
                        ln60Var2.q().b2(new zzae(bundle3.getString("app_id"), "", zzonVar, bundle3.getLong("creation_timestamp"), bundle3.getBoolean("active"), bundle3.getString("trigger_event_name"), null, bundle3.getLong("trigger_timeout"), null, bundle3.getLong("time_to_live"), qy60VarQ2.h2(bundle3.getString("expired_event_name"), bundle3.getBundle("expired_event_params"), "", bundle3.getLong("creation_timestamp"), true)));
                    } catch (IllegalArgumentException unused) {
                        return;
                    }
                }
                break;
        }
    }

    public /* synthetic */ fr60() {
    }
}
