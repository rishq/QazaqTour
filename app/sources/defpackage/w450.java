package defpackage;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.internal.ads.zzden;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w450 extends cz40 {
    public final Context j;
    public final WeakReference k;
    public final vr50 l;
    public final d550 m;
    public final mz40 n;
    public final sv50 o;
    public final d150 p;
    public final np40 q;
    public boolean r;

    public w450(dl dlVar, Context context, gt40 gt40Var, vr50 vr50Var, d550 d550Var, mz40 mz40Var, sv50 sv50Var, d150 d150Var, np40 np40Var) {
        super(dlVar);
        this.r = false;
        this.j = context;
        this.k = new WeakReference(gt40Var);
        this.l = vr50Var;
        this.m = d550Var;
        this.n = mz40Var;
        this.o = sv50Var;
        this.p = d150Var;
        this.q = np40Var;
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
        fp50 fp50VarV;
        int i;
        Context context = this.j;
        d150 d150Var = this.p;
        vr50 vr50Var = this.l;
        vr50Var.R1(new wku((byte) 22));
        qa40 qa40Var = xa40.D0;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            m170 m170Var = g470.A.c;
            if (m170.f(context)) {
                zvz.W("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://goo.gle/admob-interstitial-policies");
                d150Var.n();
                if (((Boolean) qb40Var.c.a(xa40.E0)).booleanValue()) {
                    this.o.a(((hp50) this.a.b.d).b);
                    return;
                }
                return;
            }
        }
        gt40 gt40Var = (gt40) this.k.get();
        if (((Boolean) qb40Var.c.a(xa40.zb)).booleanValue() && gt40Var != null && (fp50VarV = gt40Var.V()) != null && fp50VarV.r0) {
            int i2 = fp50VarV.s0;
            np40 np40Var = this.q;
            synchronized (np40Var.a) {
                mp40 mp40Var = np40Var.d;
                synchronized (mp40Var.f) {
                    i = mp40Var.k;
                }
            }
            if (i2 != i) {
                zvz.W("The interstitial consent form has been shown.");
                d150Var.s(qq50.e(12, "The consent form has already been shown.", null));
                return;
            }
        }
        if (this.r) {
            zvz.W("The interstitial ad has been shown.");
            d150Var.s(qq50.e(10, null, null));
        }
        Context context2 = activity;
        if (this.r) {
            return;
        }
        if (activity == null) {
            context2 = context;
        }
        try {
            this.m.y(z, context2, d150Var);
            vr50Var.R1(new kmu((byte) 22));
            this.r = true;
        } catch (zzden e) {
            d150Var.y0(e);
        }
    }

    public final void finalize() throws Throwable {
        try {
            gt40 gt40Var = (gt40) this.k.get();
            if (((Boolean) qb40.d.c.a(xa40.p6)).booleanValue()) {
                if (!this.r && gt40Var != null) {
                    qp40.f.execute(new ot40(gt40Var, (byte) 3));
                }
            } else if (gt40Var != null) {
                gt40Var.destroy();
            }
        } finally {
            super.finalize();
        }
    }
}
