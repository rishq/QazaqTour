package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import ch.qos.logback.core.CoreConstants;
import com.alltrails.alltrails.R;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dol {
    public final Context a;
    public final vml b;
    public final gn3 c;
    public final Activity d;
    public boolean e;
    public final tml f;
    public final boolean g;
    public final v2y h;

    /* JADX WARN: Multi-variable type inference failed */
    public dol(Context context) {
        context.getClass();
        this.a = context;
        this.b = new vml(this, new rml(this, (byte) 0));
        this.c = new gn3(context, 0 == true ? 1 : 0);
        for (Object obj : vlv.e(context, new j0b((byte) 19))) {
            if (((Context) obj) instanceof Activity) {
                this.d = (Activity) obj;
                this.f = new tml(this);
                this.g = true;
                this.b.t().a(new xnl(this.b.t()));
                this.b.t().a(new kj(this.a));
                this.h = myh.b(new rml(this, (byte) 1));
            }
        }
        obj = null;
        this.d = (Activity) obj;
        this.f = new tml(this);
        this.g = true;
        this.b.t().a(new xnl(this.b.t()));
        this.b.t().a(new kj(this.a));
        this.h = myh.b(new rml(this, (byte) 1));
    }

    public static void c(dol dolVar, Object obj, nol nolVar, int i) {
        if ((i & 2) != 0) {
            nolVar = null;
        }
        dolVar.getClass();
        obj.getClass();
        dolVar.b.x(obj, nolVar);
    }

    public static void d(dol dolVar, String str, nol nolVar, int i) {
        if ((i & 2) != 0) {
            nolVar = null;
        }
        dolVar.getClass();
        str.getClass();
        dolVar.b.z(str, nolVar);
    }

    public final void a(Bundle bundle) {
        int i;
        nol nolVar;
        Bundle bundleX;
        vml vmlVar = this.b;
        enl enlVarS = vmlVar.h().isEmpty() ? vmlVar.s() : ((nml) vmlVar.h().last()).c;
        if (enlVarS == null) {
            throw new IllegalStateException("No current destination found. Ensure a navigation graph has been set for NavController " + this + CoreConstants.DOT);
        }
        kml kmlVarD = enlVarS.d();
        if (kmlVarD != null) {
            nolVar = kmlVarD.b;
            i = kmlVarD.a;
            Bundle bundle2 = kmlVarD.c;
            if (bundle2 != null) {
                aaa.b.getClass();
                bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
                waj.a0(bundleX, bundle2);
            } else {
                bundleX = null;
            }
        } else {
            i = R.id.action_placeholder_to_flyoverFragment;
            nolVar = null;
            bundleX = null;
        }
        if (bundleX == null) {
            aaa.b.getClass();
            bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
        }
        waj.a0(bundleX, bundle);
        if (i == 0 && nolVar != null && (nolVar.e() != -1 || nolVar.f() != null || nolVar.g() != null)) {
            if (nolVar.f() != null) {
                String strF = nolVar.f();
                strF.getClass();
                vmlVar.E(strF, nolVar.h(), false);
                return;
            } else if (nolVar.g() != null) {
                ceh cehVarG = nolVar.g();
                cehVarG.getClass();
                vmlVar.D(zfj.J(jq6.g0(cehVarG)), nolVar.h());
                return;
            } else {
                if (nolVar.e() != -1) {
                    vmlVar.D(nolVar.e(), nolVar.h());
                    return;
                }
                return;
            }
        }
        if (i == 0) {
            k530.l("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo");
            return;
        }
        enl enlVarE = vmlVar.e(i, null);
        if (enlVarE != null) {
            vmlVar.w(enlVarE, bundleX, nolVar);
            return;
        }
        int i2 = enl.g;
        gn3 gn3Var = this.c;
        String strB = j740.B(gn3Var, i);
        if (kmlVarD == null) {
            ea20.i("Navigation action/destination ", strB, " cannot be found from the current destination ", enlVarS);
            return;
        }
        StringBuilder sbU = u.u("Navigation destination ", strB, " referenced from action ");
        sbU.append(j740.B(gn3Var, R.id.action_placeholder_to_flyoverFragment));
        sbU.append(" cannot be found from the current destination ");
        sbU.append(enlVarS);
        throw new IllegalArgumentException(sbU.toString().toString());
    }

    public final void b(Object obj, Function1 function1) {
        obj.getClass();
        this.b.y(obj, function1);
    }

    public final void e() {
        this.b.C();
    }

    public final void f(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(this.a.getClassLoader());
        }
        this.b.M(bundle);
        if (bundle != null) {
            Boolean boolD = x9j.D(bundle);
            this.e = boolD != null ? boolD.booleanValue() : false;
        }
    }

    public final Bundle g() {
        Bundle bundleO = this.b.O();
        if (this.e) {
            if (bundleO == null) {
                aaa.b.getClass();
                bundleO = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
            }
            waj.b0(bundleO, "android-support-nav:controller:deepLinkHandled", this.e);
        }
        return bundleO;
    }
}
