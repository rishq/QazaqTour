package defpackage;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.internal.ads.zzbvb;
import com.google.android.gms.internal.ads.zzden;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class b950 extends cz40 {
    public final Context j;
    public final WeakReference k;
    public final d550 l;
    public final vr50 m;
    public final d150 n;
    public final t150 o;
    public final mz40 p;
    public final vn40 q;
    public final sv50 r;
    public final bq50 s;
    public boolean t;

    public b950(dl dlVar, Context context, gt40 gt40Var, d550 d550Var, vr50 vr50Var, d150 d150Var, t150 t150Var, mz40 mz40Var, fp50 fp50Var, sv50 sv50Var, bq50 bq50Var) {
        super(dlVar);
        this.t = false;
        this.j = context;
        this.l = d550Var;
        this.k = new WeakReference(gt40Var);
        this.m = vr50Var;
        this.n = d150Var;
        this.o = t150Var;
        this.p = mz40Var;
        this.r = sv50Var;
        zzbvb zzbvbVar = fp50Var.l;
        this.q = new vn40(zzbvbVar != null ? zzbvbVar.b : "", zzbvbVar != null ? zzbvbVar.c : 1);
        this.s = bq50Var;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b(Activity activity, boolean z) {
        qa40 qa40Var = xa40.D0;
        qb40 qb40Var = qb40.d;
        boolean zBooleanValue = ((Boolean) qb40Var.c.a(qa40Var)).booleanValue();
        Context context = this.j;
        d150 d150Var = this.n;
        if (zBooleanValue) {
            m170 m170Var = g470.A.c;
            if (m170.f(context)) {
                zvz.W("Rewarded ads that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit https://goo.gle/admob-interstitial-policies");
                d150Var.n();
                if (((Boolean) qb40Var.c.a(xa40.E0)).booleanValue()) {
                    this.r.a(((hp50) this.a.b.d).b);
                    return;
                }
                return;
            }
        }
        if (this.t) {
            zvz.W("The rewarded ad have been showed.");
            d150Var.s(qq50.e(10, null, null));
            return;
        }
        this.t = true;
        wku wkuVar = new wku((byte) 22);
        vr50 vr50Var = this.m;
        vr50Var.R1(wkuVar);
        Context context2 = activity;
        if (activity == null) {
            context2 = context;
        }
        try {
            this.l.y(z, context2, d150Var);
            vr50Var.R1(new kmu((byte) 22));
        } catch (zzden e) {
            d150Var.y0(e);
        }
    }

    public final void finalize() throws Throwable {
        try {
            gt40 gt40Var = (gt40) this.k.get();
            if (((Boolean) qb40.d.c.a(xa40.p6)).booleanValue()) {
                if (!this.t && gt40Var != null) {
                    qp40.f.execute(new ot40(gt40Var, (byte) 5));
                }
            } else if (gt40Var != null) {
                gt40Var.destroy();
            }
        } finally {
            super.finalize();
        }
    }
}
