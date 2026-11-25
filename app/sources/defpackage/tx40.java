package defpackage;

import android.os.SystemClock;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tx40 implements s540 {
    public gt40 b;
    public final Executor c;
    public final jx40 d;
    public final vl8 e;
    public boolean f = false;
    public boolean g = false;
    public final lx40 h = new lx40();

    public tx40(Executor executor, jx40 jx40Var, vl8 vl8Var) {
        this.c = executor;
        this.d = jx40Var;
        this.e = vl8Var;
    }

    @Override // defpackage.s540
    public final void H(r540 r540Var) {
        boolean z = this.g ? false : r540Var.j;
        lx40 lx40Var = this.h;
        lx40Var.a = z;
        this.e.getClass();
        lx40Var.c = SystemClock.elapsedRealtime();
        lx40Var.e = r540Var;
        if (this.f) {
            a();
        }
    }

    public final void a() {
        try {
            JSONObject jSONObjectC = this.d.c(this.h);
            if (this.b != null) {
                this.c.execute(new b6e(this, jSONObjectC, (byte) 28));
            }
        } catch (JSONException e) {
            zvz.O("Failed to call video active view js", e);
        }
    }
}
