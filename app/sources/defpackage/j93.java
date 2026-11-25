package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j93 implements ho8 {
    public final ofy b;
    public final Context c;
    public final caz d;
    public Double e;
    public osg f;

    public j93(ofy ofyVar, Context context) {
        ofyVar.getClass();
        this.b = ofyVar;
        this.c = context;
        daz dazVar = eaz.V0;
        nfy[] nfyVarArr = {fb20.r, w2l.t};
        dazVar.getClass();
        this.d = new caz("AppSessionBatteryLevel", nfyVarArr);
    }

    @Override // defpackage.ho8
    public final void onStart(l8i l8iVar) {
        s93 s93Var;
        l8iVar.getClass();
        Intent intentRegisterReceiver = this.c.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), 4);
        if (intentRegisterReceiver != null) {
            int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
            s93Var = new s93((((double) intentRegisterReceiver.getIntExtra("level", -1)) / ((double) intentRegisterReceiver.getIntExtra("scale", -1))) * 100.0d, intExtra == 2 || intExtra == 5);
        } else {
            s93Var = null;
        }
        this.e = s93Var != null ? Double.valueOf(s93Var.a) : null;
        this.f = rsg.a.d();
    }

    @Override // defpackage.ho8
    public final void onStop(l8i l8iVar) throws Exception {
        s93 s93Var;
        wu9 wu9Var;
        i93 i93Var = null;
        Intent intentRegisterReceiver = this.c.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), 4);
        if (intentRegisterReceiver != null) {
            int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
            s93Var = new s93((((double) intentRegisterReceiver.getIntExtra("level", -1)) / ((double) intentRegisterReceiver.getIntExtra("scale", -1))) * 100.0d, intExtra == 2 || intExtra == 5);
        } else {
            s93Var = null;
        }
        Double dValueOf = s93Var != null ? Double.valueOf(s93Var.a) : null;
        osg osgVar = this.f;
        if (osgVar != null) {
            osg osgVarD = rsg.a.d();
            osgVarD.getClass();
            vu9 vu9Var = wu9.c;
            wu9Var = new wu9(wu9.n(bb20.H0(osgVarD.b - osgVar.b, cv9.SECONDS), bb20.G0(osgVarD.c - osgVar.c, cv9.NANOSECONDS)));
        } else {
            wu9Var = null;
        }
        Double d = this.e;
        if (d != null && dValueOf != null && wu9Var != null) {
            i93Var = new i93(wu9Var.b, d.doubleValue(), dValueOf.doubleValue());
        }
        if (i93Var != null) {
            ofy ofyVar = this.b;
            caz cazVar = this.d;
            ofyVar.f(cazVar);
            try {
                new laz(ofyVar, cazVar).a(new tz0(i93Var));
                ofyVar.c(cazVar);
            } catch (Exception e) {
                ofyVar.e(cazVar);
                throw e;
            }
        }
    }
}
