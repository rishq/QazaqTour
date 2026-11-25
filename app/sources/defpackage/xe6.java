package defpackage;

import android.content.Context;
import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xe6 {
    public final zb6 a;
    public final Context b;
    public final un8 c;
    public final long d;
    public final jb6 e;
    public final jb6 f;
    public final WeakReference g;
    public final gc6 h;
    public final df6 i;
    public final z85 j;
    public final yx4 k;
    public final bt4 l;
    public final cd6 m;
    public final eyv n;
    public final mlw o;
    public final c6x p;
    public final c6x q;
    public final c6x r;

    public xe6(Resources resources, zb6 zb6Var, Context context, un8 un8Var, long j, jb6 jb6Var, jb6 jb6Var2, WeakReference weakReference, gc6 gc6Var, df6 df6Var, z85 z85Var, yx4 yx4Var, bt4 bt4Var, cd6 cd6Var, eyv eyvVar, mlw mlwVar, c6x c6xVar, c6x c6xVar2, c6x c6xVar3) {
        resources.getClass();
        zb6Var.getClass();
        context.getClass();
        gc6Var.getClass();
        z85Var.getClass();
        bt4Var.getClass();
        mlwVar.getClass();
        this.a = zb6Var;
        this.b = context;
        this.c = un8Var;
        this.d = j;
        this.e = jb6Var;
        this.f = jb6Var2;
        this.g = weakReference;
        this.h = gc6Var;
        this.i = df6Var;
        this.j = z85Var;
        this.k = yx4Var;
        this.l = bt4Var;
        this.m = cd6Var;
        this.n = eyvVar;
        this.o = mlwVar;
        this.p = c6xVar;
        this.q = c6xVar2;
        this.r = c6xVar3;
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [ve6] */
    /* JADX WARN: Type inference failed for: r11v12, types: [ue6] */
    /* JADX WARN: Type inference failed for: r11v4, types: [ve6] */
    /* JADX WARN: Type inference failed for: r12v24, types: [se6] */
    public final vb3 a(final kg6 kg6Var, lxm lxmVar, boolean z) {
        kg6Var.getClass();
        long j = kg6Var.a;
        lxmVar.getClass();
        boolean z2 = kg6Var instanceof zf6;
        final byte b = 1;
        final byte b2 = 0;
        Context context = this.b;
        if (z2) {
            final goi goiVar = ((zf6) kg6Var).b;
            return new oei(b(), new Function0(this) { // from class: se6
                public final /* synthetic */ xe6 c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    byte b3 = b2;
                    goi goiVar2 = goiVar;
                    xe6 xe6Var = this.c;
                    switch (b3) {
                        case 0:
                            xe6Var.a.n3(goiVar2);
                            break;
                        default:
                            xe6Var.a.r(goiVar2);
                            break;
                    }
                    return Unit.a;
                }
            }, new Function0(this) { // from class: ue6
                public final /* synthetic */ xe6 c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    byte b3 = b;
                    kg6 kg6Var2 = kg6Var;
                    xe6 xe6Var = this.c;
                    switch (b3) {
                        case 0:
                            xe6Var.j.b(vzd.E(((lf6) kg6Var2).b), kf0.NoContent, gf0.ExploreTrails);
                            xe6Var.a.L();
                            break;
                        default:
                            xe6Var.a.V5(kg6Var2);
                            break;
                    }
                    return Unit.a;
                }
            }, new Function0(this) { // from class: se6
                public final /* synthetic */ xe6 c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    byte b3 = b;
                    goi goiVar2 = goiVar;
                    xe6 xe6Var = this.c;
                    switch (b3) {
                        case 0:
                            xe6Var.a.n3(goiVar2);
                            break;
                        default:
                            xe6Var.a.r(goiVar2);
                            break;
                    }
                    return Unit.a;
                }
            }, o2o.u(goiVar, context, this.d, lxmVar), kg6Var.a, this.g, 64);
        }
        boolean z3 = kg6Var instanceof hg6;
        gc6 gc6Var = this.h;
        if (z3) {
            riz rizVar = ((hg6) kg6Var).b;
            return new ihz(b(), rizVar, gc6Var.j(), new z930(this, kg6Var, (byte) 4), this.e, this.o, null, rizVar.g, 64);
        }
        boolean z4 = kg6Var instanceof of6;
        zb6 zb6Var = this.a;
        if (z4) {
            return new qu6(b(), zb6Var, j);
        }
        if (kg6Var.equals(if6.b)) {
            return new en3(b(), zb6Var, j);
        }
        if (kg6Var instanceof wf6) {
            return new t0d(b(), (wf6) kg6Var);
        }
        if (kg6Var.equals(vf6.b)) {
            String string = context.getString(R.string.search_null_title);
            pen penVar = new pen(R.drawable.illustration_denali_binoculars, string, sh5.p(context, R.string.saved_filter_null_message, string), (String) null, 0.0f, 0.0f, 88);
            l8i l8iVarB = b();
            nen nenVar = nen.c;
            return new oen(l8iVarB, penVar, u2j.D(), kg6Var.a);
        }
        if (kg6Var.equals(xf6.b)) {
            zb6Var.o();
            String string2 = context.getString(R.string.saved_custom_list_null_title);
            String strP = sh5.p(context, R.string.saved_custom_list_null_message, string2);
            String string3 = context.getString(R.string.explore_trails);
            string3.getClass();
            return new ien(b(), new pen(R.drawable.illustration_denali_backpack, string2, strP, string3, 0.0f, 0.0f, 80), new nen(new zqi(new te6(this, (byte) 5))), kg6Var.a);
        }
        if (kg6Var.equals(fg6.b)) {
            String string4 = context.getString(R.string.saved_custom_list_3p_null_title);
            return new ien(b(), new pen(R.drawable.illustration_denali_bear, string4, sh5.p(context, R.string.saved_custom_list_3p_null_message, string4), (String) null, 0.0f, 0.0f, 88), new nen(new zqi(new te6(this, (byte) 6))), kg6Var.a);
        }
        if (kg6Var.equals(uf6.b)) {
            String string5 = context.getString(R.string.saved_favorites_null_title);
            String strP2 = sh5.p(context, R.string.saved_favorites_null_message, string5);
            String string6 = context.getString(R.string.explore_trails);
            string6.getClass();
            return new ien(b(), new pen(R.drawable.illustration_denali_leaf, string5, strP2, string6, 0.0f, 0.0f, 80), new nen(new zqi(new te6(this, (byte) 0))), kg6Var.a);
        }
        if (kg6Var.equals(eg6.b)) {
            String string7 = context.getString(R.string.saved_my_maps_null_title);
            String strP3 = sh5.p(context, R.string.saved_my_maps_null_message, string7);
            String string8 = context.getString(R.string.saved_my_maps_null_cta);
            string8.getClass();
            return new ien(b(), new pen(R.drawable.illustration_denali_deer, string7, strP3, string8, 0.0f, 0.0f, 80), new nen(new zqi(new te6(this, (byte) 1))), kg6Var.a);
        }
        if (kg6Var instanceof qf6) {
            return new tu7(j, new oy5(zb6Var, (byte) 22), b());
        }
        if (kg6Var instanceof rf6) {
            return new ro9(kg6Var.a, b(), ((rf6) kg6Var).b, new oy5(zb6Var, (byte) 23));
        }
        if (kg6Var.equals(sf6.b)) {
            String string9 = context.getString(R.string.saved_downloaded_maps_null_pro_title);
            String strP4 = sh5.p(context, R.string.saved_downloaded_maps_null_pro_message, string9);
            String string10 = context.getString(R.string.explore_trails);
            string10.getClass();
            return new ien(b(), new pen(R.drawable.illustration_denali_sign, string9, strP4, string10, 0.0f, 0.0f, 80), new nen(new zqi(new te6(this, (byte) 2))), kg6Var.a);
        }
        if (kg6Var instanceof tf6) {
            Integer numValueOf = Integer.valueOf(R.drawable.illustration_denali_sign);
            String string11 = context.getString(R.string.explore_trails);
            int iIntValue = numValueOf.intValue();
            string11.getClass();
            String string12 = context.getString(R.string.saved_downloaded_maps_null_pro_title);
            return new ien(b(), new pen(iIntValue, string12, sh5.p(context, R.string.saved_downloaded_maps_null_pro_message, string12), string11, 0.0f, 0.0f, 80), new nen(new zqi(new te6(this, (byte) 3))), kg6Var.a);
        }
        if (kg6Var instanceof ff6) {
            cd6 cd6Var = this.m;
            if (cd6Var != null) {
                cd6Var.a();
            }
            return new vn(b(), zb6Var, j);
        }
        if (kg6Var instanceof lf6) {
            String string13 = context.getString(R.string.saved_completed_null_title);
            String strP5 = sh5.p(context, R.string.saved_completed_null_message, string13);
            String string14 = context.getString(R.string.explore_trails);
            string14.getClass();
            pen penVar2 = new pen(R.drawable.illustration_denali_butterfly, string13, strP5, string14, 0.0f, 0.0f, 80);
            nen nenVar2 = new nen(new zqi(new Function0(this) { // from class: ue6
                public final /* synthetic */ xe6 c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    byte b3 = b2;
                    kg6 kg6Var2 = kg6Var;
                    xe6 xe6Var = this.c;
                    switch (b3) {
                        case 0:
                            xe6Var.j.b(vzd.E(((lf6) kg6Var2).b), kf0.NoContent, gf0.ExploreTrails);
                            xe6Var.a.L();
                            break;
                        default:
                            xe6Var.a.V5(kg6Var2);
                            break;
                    }
                    return Unit.a;
                }
            }));
            this.j.a(vzd.E(((lf6) kg6Var).b), kf0.NoContent);
            return new ien(b(), penVar2, nenVar2, kg6Var.a);
        }
        if (kg6Var.equals(yf6.b)) {
            l8i l8iVarB2 = b();
            String string15 = context.getString(R.string.privacy_error_null_state_title);
            pen penVar3 = new pen(R.drawable.illustration_denali_tent, string15, sh5.p(context, R.string.privacy_error_null_state_message, string15), (String) null, 0.0f, 0.0f, SyslogConstants.LOG_CLOCK);
            nen nenVar3 = nen.c;
            return new ien(l8iVarB2, penVar3, u2j.D(), kg6Var.a);
        }
        byte b3 = 20;
        if (kg6Var instanceof gf6) {
            int i = of.t;
            return chg.G(((gf6) kg6Var).b, gc6Var.i(zz9.MAP_TYPE_ACTIVITY), this.f, b(), fb20.B(new nb4(this, kg6Var, b3)), null, new ea4(R.dimen.space_24, R.dimen.space_12, R.dimen.space_24, R.dimen.space_24), oks.a, z, this.n, 32);
        }
        boolean z5 = kg6Var instanceof gg6;
        df6 df6Var = this.i;
        if (z5) {
            l8i l8iVarB3 = b();
            df6Var.getClass();
            return new iiz((gg6) kg6Var, l8iVarB3);
        }
        if (kg6Var instanceof ag6) {
            ag6 ag6Var = (ag6) kg6Var;
            return zvz.M(ag6Var, b(), gc6Var.i(ag6Var.b.a().b()), this.f, new e30(kg6Var, this, (byte) 11), new we6(zb6Var), lxmVar.c());
        }
        if (kg6Var instanceof bg6) {
            l8i l8iVarB4 = b();
            df6Var.getClass();
            return new hsj((bg6) kg6Var, l8iVarB4);
        }
        if (kg6Var instanceof hf6) {
            l8i l8iVarB5 = b();
            df6Var.getClass();
            return new ng((hf6) kg6Var, l8iVarB5);
        }
        if (kg6Var instanceof kf6) {
            return new ut4(kg6Var.a, this.k, b(), new oy5(this.l, (byte) 15));
        }
        if (kg6Var instanceof nf6) {
            return new qc6(new te6(this, (byte) 4));
        }
        if (kg6Var instanceof mf6) {
            return new lc6((mf6) kg6Var, b());
        }
        if (kg6Var instanceof pf6) {
            return new gu7(j, new oy5(zb6Var, (byte) 16), b());
        }
        if (kg6Var instanceof ig6) {
            return new k8f(kg6Var, b(), new m45(new oy5(zb6Var, (byte) 17), new oy5(zb6Var, (byte) 18), null, null, null, null, null, null, 252), null, null, null, 56);
        }
        if (kg6Var instanceof jf6) {
            return new k8f(kg6Var, b(), new m45(null, null, new Function1(this) { // from class: ve6
                public final /* synthetic */ xe6 c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    byte b4 = b2;
                    xe6 xe6Var = this.c;
                    q30 q30Var = (q30) obj;
                    switch (b4) {
                        case 0:
                            xe6Var.a.U1(q30Var.a, false);
                            break;
                        default:
                            xe6Var.a.U1(q30Var.a, true);
                            break;
                    }
                    return Unit.a;
                }
            }, new Function1(this) { // from class: ve6
                public final /* synthetic */ xe6 c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    byte b4 = b;
                    xe6 xe6Var = this.c;
                    q30 q30Var = (q30) obj;
                    switch (b4) {
                        case 0:
                            xe6Var.a.U1(q30Var.a, false);
                            break;
                        default:
                            xe6Var.a.U1(q30Var.a, true);
                            break;
                    }
                    return Unit.a;
                }
            }, null, null, null, null, 243), null, this.q, null, 40);
        }
        if (kg6Var instanceof dg6) {
            return new k8f(kg6Var, b(), new m45(null, null, null, null, new oy5(zb6Var, (byte) 19), new oy5(zb6Var, (byte) 20), new jv1(zb6Var), null, 143), this.p, null, null, 48);
        }
        if (kg6Var instanceof jg6) {
            return new k8f(kg6Var, b(), new m45(null, null, null, null, null, null, null, new oy5(zb6Var, (byte) 21), ModuleDescriptor.MODULE_VERSION), null, null, this.r, 24);
        }
        k530.a();
        return null;
    }

    public final l8i b() {
        l8i viewLifecycleOwner = ((Fragment) this.c.c).getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        return viewLifecycleOwner;
    }

    public /* synthetic */ xe6(Resources resources, Context context, un8 un8Var, long j, jb6 jb6Var, jb6 jb6Var2, WeakReference weakReference, gc6 gc6Var, df6 df6Var, a4n a4nVar, eyv eyvVar, mlw mlwVar) {
        this(resources, vlf.f, context, un8Var, j, jb6Var, jb6Var2, weakReference, gc6Var, df6Var, a4nVar, hct.d, at4.b, null, eyvVar, mlwVar, null, null, null);
    }
}
