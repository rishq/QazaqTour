package defpackage;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hn50 extends ge50 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn50(ji jiVar, Activity activity, t750 t750Var) {
        super((je50) jiVar.c, true);
        this.f = (byte) 4;
        this.g = activity;
        this.i = t750Var;
        this.h = jiVar;
    }

    @Override // defpackage.ge50
    public final void a() {
        Bundle bundle = null;
        switch (this.f) {
            case 0:
                h750 h750Var = ((je50) this.h).i;
                cn1.x(h750Var);
                h750Var.logHealthData(5, (String) this.g, new ngn(this.i), new ngn(null), new ngn(null));
                break;
            case 1:
                h750 h750Var2 = ((je50) this.h).i;
                cn1.x(h750Var2);
                h750Var2.getMaxUserProperties((String) this.g, (t750) this.i);
                break;
            case 2:
                h750 h750Var3 = ((je50) this.h).i;
                cn1.x(h750Var3);
                h750Var3.performAction((Bundle) this.g, (t750) this.i, this.b);
                break;
            case 3:
                if (((Bundle) this.g) != null) {
                    bundle = new Bundle();
                    if (((Bundle) this.g).containsKey("com.google.app_measurement.screen_service")) {
                        Object obj = ((Bundle) this.g).get("com.google.app_measurement.screen_service");
                        if (obj instanceof Bundle) {
                            bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                        }
                    }
                }
                h750 h750Var4 = ((je50) ((ji) this.h).c).i;
                cn1.x(h750Var4);
                h750Var4.onActivityCreated(new ngn((Activity) this.i), bundle, this.c);
                break;
            default:
                h750 h750Var5 = ((je50) ((ji) this.h).c).i;
                cn1.x(h750Var5);
                h750Var5.onActivitySaveInstanceState(new ngn((Activity) this.g), (t750) this.i, this.c);
                break;
        }
    }

    @Override // defpackage.ge50
    public void b() {
        byte b = this.f;
        Object obj = this.i;
        switch (b) {
            case 1:
                ((t750) obj).j0(null);
                break;
            case 2:
                ((t750) obj).j0(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hn50(je50 je50Var, Object obj, t750 t750Var, byte b) {
        super(je50Var, true);
        this.f = b;
        this.g = obj;
        this.i = t750Var;
        this.h = je50Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn50(ji jiVar, Bundle bundle, Activity activity) {
        super((je50) jiVar.c, true);
        this.f = (byte) 3;
        this.g = bundle;
        this.i = activity;
        this.h = jiVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn50(je50 je50Var, String str, Object obj) {
        super(je50Var, false);
        this.f = (byte) 0;
        this.g = str;
        this.i = obj;
        this.h = je50Var;
    }
}
