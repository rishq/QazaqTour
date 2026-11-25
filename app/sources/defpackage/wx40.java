package defpackage;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.internal.ads.zzden;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wx40 extends cz40 {
    public final gt40 j;
    public final int k;
    public final Context l;
    public final g620 m;
    public final d550 n;
    public final vr50 o;
    public final d150 p;
    public final boolean q;
    public final np40 r;
    public boolean s;

    public wx40(dl dlVar, Context context, gt40 gt40Var, int i, g620 g620Var, d550 d550Var, vr50 vr50Var, d150 d150Var, np40 np40Var) {
        super(dlVar);
        this.s = false;
        this.j = gt40Var;
        this.l = context;
        this.k = i;
        this.m = g620Var;
        this.n = d550Var;
        this.o = vr50Var;
        this.p = d150Var;
        this.q = ((Boolean) qb40.d.c.a(xa40.f5)).booleanValue();
        this.r = np40Var;
    }

    public final void b() {
        m150 m150Var = this.c;
        m150Var.getClass();
        m150Var.R1(new ho3(null, (byte) 3));
        gt40 gt40Var = this.j;
        if (gt40Var != null) {
            gt40Var.destroy();
        }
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
    public final void c(Activity activity, boolean z) {
        gt40 gt40Var;
        fp50 fp50VarV;
        int i;
        vr50 vr50Var = this.o;
        boolean z2 = this.q;
        d150 d150Var = this.p;
        Context context = activity;
        if (activity == null) {
            context = this.l;
        }
        if (z2) {
            vr50Var.R1(new wku((byte) 22));
        }
        qa40 qa40Var = xa40.D0;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            g470 g470Var = g470.A;
            m170 m170Var = g470Var.c;
            if (m170.f(context)) {
                zvz.W("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit https://goo.gle/admob-interstitial-policies");
                d150Var.n();
                if (((Boolean) qb40Var.c.a(xa40.E0)).booleanValue()) {
                    new sv50(context.getApplicationContext(), g470Var.r.q()).a(((hp50) this.a.b.d).b);
                    return;
                }
                return;
            }
        }
        if (((Boolean) qb40Var.c.a(xa40.zb)).booleanValue() && (gt40Var = this.j) != null && (fp50VarV = gt40Var.V()) != null && fp50VarV.r0) {
            int i2 = fp50VarV.s0;
            np40 np40Var = this.r;
            synchronized (np40Var.a) {
                mp40 mp40Var = np40Var.d;
                synchronized (mp40Var.f) {
                    i = mp40Var.k;
                }
            }
            if (i2 != i) {
                zvz.W("The app open consent form has been shown.");
                d150Var.s(qq50.e(12, "The consent form has already been shown.", null));
                return;
            }
        }
        if (this.s) {
            zvz.W("App open interstitial ad is already visible.");
            d150Var.s(qq50.e(10, null, null));
        }
        if (this.s) {
            return;
        }
        try {
            this.n.y(z, context, d150Var);
            if (z2) {
                vr50Var.R1(new kmu((byte) 22));
            }
            this.s = true;
        } catch (zzden e) {
            d150Var.y0(e);
        }
    }

    public final void d(int i, long j) {
        String str;
        g620 g620Var = this.m;
        f000 f000VarA = ((pa50) g620Var.c).a();
        f000VarA.B("gqi", ((hp50) ((zp50) g620Var.d).b.d).b);
        f000VarA.B("action", "ad_closed");
        f000VarA.B("show_time", String.valueOf(j));
        f000VarA.B("ad_format", "app_open_ad");
        int i2 = i - 1;
        if (i2 == 0) {
            str = "h";
        } else if (i2 == 1) {
            str = "bb";
        } else if (i2 == 2) {
            str = "cc";
        } else if (i2 != 3) {
            str = i2 != 4 ? "u" : "ac";
        } else {
            str = "cb";
        }
        f000VarA.B("acr", str);
        f000VarA.Q();
    }
}
