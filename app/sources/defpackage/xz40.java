package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzbud;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xz40 implements k250, s450 {
    public f2w b;
    public final Context d;
    public final is50 e;
    public final VersionInfoParcel f;
    public final pp40 g;
    public boolean h = false;
    public boolean i = false;
    public final AtomicBoolean c = new AtomicBoolean();

    public xz40(Context context, is50 is50Var, VersionInfoParcel versionInfoParcel, pp40 pp40Var) {
        this.d = context;
        this.e = is50Var;
        this.f = versionInfoParcel;
        this.g = pp40Var;
    }

    @Override // defpackage.s450
    public final void a(bg40 bg40Var) {
        c();
    }

    @Override // defpackage.s450
    public final void b(String str) {
        c();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    public final void c() {
        f2w f2wVar;
        int i;
        fi40 fi40VarC;
        if (!this.c.getAndSet(true)) {
            if (((Boolean) cc40.j.e()).booleanValue()) {
                i = 2;
            } else {
                i = 3;
                if (!((Boolean) cc40.k.e()).booleanValue()) {
                    if (((Boolean) cc40.i.e()).booleanValue()) {
                        try {
                            String strOptString = new JSONObject(g470.A.g.d().n().e).optString("local_flag_write");
                            if (TextUtils.equals(strOptString, "client")) {
                                i = 2;
                            } else if (!TextUtils.equals(strOptString, "service")) {
                                i = 1;
                            }
                        } catch (JSONException unused) {
                        }
                    } else {
                        i = 1;
                    }
                }
            }
            int i2 = i - 1;
            is50 is50Var = this.e;
            Context context = this.d;
            if (i2 == 1) {
                fi40VarC = g470.A.p.C(context, VersionInfoParcel.Z(), is50Var);
            } else if (i2 == 2) {
                fi40VarC = g470.A.p.E(context, VersionInfoParcel.Z(), is50Var);
            }
            xpu xpuVar = ei40.b;
            this.b = new f2w(context, fi40VarC.a("google.afma.sdkConstants.getSdkConstants", xpuVar, xpuVar), this.f);
            this.h = true;
        }
        if (this.h && (f2wVar = this.b) != null) {
            lpi lpiVarH = f2wVar.H();
            if (!this.i && ((Boolean) wb40.i.e()).booleanValue()) {
                lpiVarH.k(new o340(this, (byte) 21), this.g);
            }
            rp40.b(lpiVarH, "persistFlagsClient");
        }
    }

    @Override // defpackage.k250
    public final void q0(zzbud zzbudVar) {
        c();
    }

    @Override // defpackage.k250
    public final void T0(zp50 zp50Var) {
    }
}
