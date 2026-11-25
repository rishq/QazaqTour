package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rk40 extends f000 implements jf40 {
    public final pt40 f;
    public final Context g;
    public final WindowManager h;
    public final nu50 i;
    public DisplayMetrics j;
    public float k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;

    public rk40(pt40 pt40Var, Context context, nu50 nu50Var) {
        super((Object) pt40Var, (Object) "", (byte) 12);
        this.l = -1;
        this.m = -1;
        this.o = -1;
        this.p = -1;
        this.q = -1;
        this.r = -1;
        this.f = pt40Var;
        this.g = context;
        this.i = nu50Var;
        this.h = (WindowManager) context.getSystemService("window");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0063 A[PHI: r5
  0x0063: PHI (r5v2 int) = (r5v1 int), (r5v5 int) binds: [B:11:0x0042, B:17:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    public final void Y(int i, int i2) {
        int i3;
        pt40 pt40Var = this.f;
        st40 st40Var = pt40Var.b;
        Context context = this.g;
        int i4 = 0;
        if (context instanceof Activity) {
            m170 m170Var = g470.A.c;
            i3 = m170.n((Activity) context)[0];
        } else {
            i3 = 0;
        }
        if (st40Var.Y() == null || !st40Var.Y().b()) {
            int width = pt40Var.getWidth();
            int height = pt40Var.getHeight();
            if (((Boolean) qb40.d.c.a(xa40.U)).booleanValue()) {
                if (width == 0) {
                    width = st40Var.Y() != null ? st40Var.Y().c : 0;
                }
                if (height != 0) {
                    i4 = height;
                } else if (st40Var.Y() != null) {
                    i4 = st40Var.Y().b;
                }
            } else {
                i4 = height;
            }
            ua40 ua40Var = ua40.f;
            this.q = ua40Var.a.f(width, context);
            this.r = ua40Var.a.f(i4, context);
        }
        try {
            ((gt40) this.c).b("onDefaultPositionReceived", new JSONObject().put("x", i).put("y", i2 - i3).put("width", this.q).put("height", this.r));
        } catch (JSONException e) {
            zvz.U("Error occurred while dispatching default position.", e);
        }
        pk40 pk40Var = st40Var.o.y;
        if (pk40Var != null) {
            pk40Var.h = i;
            pk40Var.i = i2;
        }
    }

    @Override // defpackage.jf40
    public final void f(Object obj, Map map) {
        JSONObject jSONObjectPut;
        this.j = new DisplayMetrics();
        Display defaultDisplay = this.h.getDefaultDisplay();
        defaultDisplay.getMetrics(this.j);
        this.k = this.j.density;
        this.n = defaultDisplay.getRotation();
        sp50 sp50Var = ua40.f.a;
        DisplayMetrics displayMetrics = this.j;
        this.l = Math.round(displayMetrics.widthPixels / displayMetrics.density);
        DisplayMetrics displayMetrics2 = this.j;
        this.m = Math.round(displayMetrics2.heightPixels / displayMetrics2.density);
        pt40 pt40Var = this.f;
        st40 st40Var = pt40Var.b;
        Activity activityE = pt40Var.e();
        if (activityE == null || activityE.getWindow() == null) {
            this.o = this.l;
            this.p = this.m;
        } else {
            m170 m170Var = g470.A.c;
            int[] iArrM = m170.m(activityE);
            this.o = Math.round(iArrM[0] / this.j.density);
            this.p = Math.round(iArrM[1] / this.j.density);
        }
        if (st40Var.Y().b()) {
            this.q = this.l;
            this.r = this.m;
        } else {
            pt40Var.measure(0, 0);
        }
        R(this.l, this.m, this.o, this.p, this.k, this.n);
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(Uri.parse("tel:"));
        nu50 nu50Var = this.i;
        boolean zE = nu50Var.e(intent);
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.setData(Uri.parse("sms:"));
        boolean zE2 = nu50Var.e(intent2);
        boolean zE3 = nu50Var.e(new Intent("android.intent.action.INSERT").setType("vnd.android.cursor.dir/event"));
        pa40 pa40Var = new pa40((byte) 0);
        Context context = nu50Var.b;
        try {
            jSONObjectPut = new JSONObject().put("sms", zE2).put("tel", zE).put("calendar", zE3).put("storePicture", ((Boolean) zs40.b(context, pa40Var)).booleanValue() && va30.a(context).a.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0).put("inlineVideo", true);
        } catch (JSONException e) {
            zvz.U("Error occurred while obtaining the MRAID capabilities.", e);
            jSONObjectPut = null;
        }
        pt40Var.b("onDeviceFeaturesReceived", jSONObjectPut);
        int[] iArr = new int[2];
        pt40Var.getLocationOnScreen(iArr);
        ua40 ua40Var = ua40.f;
        sp50 sp50Var2 = ua40Var.a;
        int i = iArr[0];
        Context context2 = this.g;
        Y(sp50Var2.f(i, context2), ua40Var.a.f(iArr[1], context2));
        if (zvz.Z(2)) {
            zvz.V("Dispatching Ready Event.");
        }
        try {
            ((gt40) this.c).b("onReadyEventReceived", new JSONObject().put("js", st40Var.f.b));
        } catch (JSONException e2) {
            zvz.U("Error occurred while dispatching ready Event.", e2);
        }
    }
}
