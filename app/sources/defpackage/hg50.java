package defpackage;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hg50 {
    public final Context a;
    public final VersionInfoParcel b;
    public final fp50 c;
    public final gt40 d;
    public final pa50 e;
    public f2w f;

    public hg50(Context context, VersionInfoParcel versionInfoParcel, fp50 fp50Var, gt40 gt40Var, pa50 pa50Var) {
        this.a = context;
        this.b = versionInfoParcel;
        this.c = fp50Var;
        this.d = gt40Var;
        this.e = pa50Var;
    }

    public final synchronized void a() {
        gt40 gt40Var;
        if (this.f == null || (gt40Var = this.d) == null) {
            return;
        }
        gt40Var.c("onSdkImpression", l260.h);
    }

    public final synchronized void b() {
        gt40 gt40Var;
        try {
            f2w f2wVar = this.f;
            if (f2wVar == null || (gt40Var = this.d) == null) {
                return;
            }
            for (View view : gt40Var.b0()) {
                u4u u4uVar = g470.A.v;
                u4u.p(new m650((Object) f2wVar, (Object) view, (byte) 4));
            }
            this.d.c("onSdkLoaded", l260.h);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean c() {
        if (this.c.T) {
            qa40 qa40Var = xa40.U4;
            qb40 qb40Var = qb40.d;
            if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                if (((Boolean) qb40Var.c.a(xa40.X4)).booleanValue() && this.d != null) {
                    if (this.f != null) {
                        zvz.W("Omid javascript session service already started for ad.");
                        return false;
                    }
                    Context context = this.a;
                    u4u u4uVar = g470.A.v;
                    if (!u4u.l(context)) {
                        zvz.W("Unable to initialize omid.");
                        return false;
                    }
                    sk40 sk40Var = this.c.V;
                    sk40Var.getClass();
                    if (((JSONObject) sk40Var.b).optBoolean((String) qb40Var.c.a(xa40.Z4), true)) {
                        f2w f2wVarH = u4u.h(this.b, this.d.u());
                        if (((Boolean) qb40Var.c.a(xa40.Y4)).booleanValue()) {
                            pa50 pa50Var = this.e;
                            String str = f2wVarH != null ? "1" : "0";
                            f000 f000VarA = pa50Var.a();
                            f000VarA.B("omid_js_session_success", str);
                            f000VarA.Q();
                        }
                        if (f2wVarH == null) {
                            zvz.W("Unable to create javascript session service.");
                            return false;
                        }
                        zvz.V("Created omid javascript session service.");
                        this.f = f2wVarH;
                        this.d.w0(this);
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
