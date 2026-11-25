package defpackage;

import android.content.Intent;
import android.os.Bundle;
import com.alltrails.invalid.localmunity.feedpages.CommunityFeedPagesFragment;
import com.alltrails.alltrails.ui.authentication.AuthActivity;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import com.alltrails.alltrails.ui.homepage.hybrid.compose.ExploreFragment;
import com.alltrails.alltrails.ui.map.layermenu.MapLayerMenuSheetFragment;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.d;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.alltrails.alltrails.ui.saved.SavedActivity;
import com.alltrails.growth.plus.upsell.ui.modular.ModularUpsellFragment;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qf2 extends r5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qf2(Object obj, Object obj2, byte b) {
        super(obj, null);
        this.d = b;
        this.e = obj2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.r5
    public final bl20 e(String str, Class cls, spu spuVar) {
        byte b = this.d;
        Object obj = this.e;
        Object objB = null;
        objB = null;
        Object objB2 = null;
        switch (b) {
            case 0:
                AuthActivity authActivity = (AuthActivity) obj;
                gy7 gy7Var = authActivity.d;
                if (gy7Var == null) {
                    Intrinsics.l("authViewModelFactory");
                    throw null;
                }
                Intent intent = authActivity.getIntent();
                intent.getClass();
                t8h t8hVar = u8h.d;
                try {
                    String stringExtra = intent.getStringExtra("AuthenticationTriggerKey");
                    if (stringExtra != null) {
                        t8hVar.getClass();
                        objB = t8hVar.b(ol2.Companion.serializer(), stringExtra);
                    }
                    break;
                } catch (Exception unused) {
                }
                ol2 ol2Var = (ol2) objB;
                if (ol2Var == null) {
                    ol2Var = bl2.INSTANCE;
                }
                rx7 rx7Var = gy7Var.a;
                p28 p28Var = rx7Var.b;
                gw7 gw7Var = (gw7) rx7Var.d;
                p28 p28Var2 = (p28) gw7Var.c;
                return new dm2(ol2Var, (tfj) p28Var.D2.get(), p28Var.j(), new hjf((ozq) p28Var2.u3.get(), (s9) p28Var2.V2.get()), p28Var.h(), (jn3) ((rx7) gw7Var.d).get(), new tab(new g3i((ofy) p28Var2.c3.get(), (byte) 0), p28Var2.h()), new n030(p28Var2.h()), (ui8) ((dor) gw7Var.e).get());
            case 1:
                fx7 fx7Var = ((CommunityFeedPagesFragment) obj).z;
                if (fx7Var != null) {
                    return fx7Var.a(y4z.Activity, null);
                }
                Intrinsics.l("tooltipViewModelFactory");
                throw null;
            case 2:
                ContentListFragment contentListFragment = (ContentListFragment) obj;
                fx7 fx7Var2 = contentListFragment.y;
                if (fx7Var2 == null) {
                    Intrinsics.l("tooltipViewModelFactory");
                    throw null;
                }
                y4z y4zVar = y4z.CustomRouteList;
                Bundle arguments = contentListFragment.getArguments();
                return fx7Var2.a(y4zVar, arguments != null ? arguments.getString("TOOLTIP_ID") : null);
            case 3:
                ExploreFragment exploreFragment = (ExploreFragment) obj;
                fx7 fx7Var3 = (fx7) exploreFragment.U().A;
                y4z y4zVar2 = y4z.ExploreMap;
                Bundle arguments2 = exploreFragment.getArguments();
                return fx7Var3.a(y4zVar2, arguments2 != null ? arguments2.getString("TOOLTIP_ID") : null);
            case 4:
                MapLayerMenuSheetFragment mapLayerMenuSheetFragment = (MapLayerMenuSheetFragment) obj;
                g08 g08Var = mapLayerMenuSheetFragment.b;
                if (g08Var == null) {
                    Intrinsics.l("mapLayerMenuViewModelFactory");
                    throw null;
                }
                MapOptionsArgs mapOptionsArgsZ = mapLayerMenuSheetFragment.Z();
                e08 e08Var = g08Var.a;
                xz7 xz7Var = (xz7) e08Var.d;
                p28 p28Var3 = e08Var.b;
                xz7Var.getClass();
                p28 p28Var4 = xz7Var.c;
                j4k j4kVar = new j4k((s0o) p28Var4.N3.get(), (x1k) p28Var4.Qc.get());
                dor dorVar = xz7Var.u;
                p28 p28Var5 = xz7Var.c;
                z1k z1kVar = (z1k) dorVar.get();
                s0o s0oVar = (s0o) p28Var3.N3.get();
                ti00 ti00Var = (ti00) p28Var5.r5.get();
                sfk sfkVar = (sfk) p28Var5.E5.get();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                d dVar = new d(ti00Var, sfkVar, q0bVar, (ya30) p28Var5.Z4.get(), xz7Var.c());
                x1h x1hVar = new x1h((s0o) p28Var5.N3.get(), new czj((ozq) p28Var5.u3.get()));
                zt9 zt9Var = new zt9(new jb6(xz7Var.c().l), (ybp) p28Var5.E7.get(), p28Var5.g(), (io6) p28Var5.M2.get(), (slw) p28Var5.K7.get());
                ecf ecfVar = new ecf((j6b) p28Var5.r3.get());
                ybp ybpVar = (ybp) p28Var3.E7.get();
                g830 g830Var = (g830) xz7Var.t.get();
                ofy ofyVar = (ofy) p28Var3.c3.get();
                kpe kpeVar = (kpe) p28Var3.kc.get();
                ene eneVar = (ene) p28Var3.u4.get();
                ljo ljoVar = new ljo((ozq) p28Var5.u3.get(), p28Var5.p1(), (yif) p28Var5.y7.get(), (s0o) p28Var5.N3.get());
                kx50 kx50Var = new kx50(p28Var5.h0(), (byte) 26);
                ume umeVar = new ume((hgc) p28Var5.r3.get(), (kpe) p28Var5.kc.get());
                fse fseVar = new fse((hgc) p28Var5.r3.get(), (kpe) p28Var5.kc.get());
                xim ximVar = new xim((hgc) p28Var5.r3.get(), (byte) 4);
                g2k g2kVar = new g2k((k98) p28Var5.o3.get(), (tfj) p28Var5.D2.get());
                k3l k3lVarA = xz7Var.a();
                zct zctVar = (zct) p28Var3.Sa.get();
                ijc ijcVar = new ijc(new ez6((hgc) p28Var5.r3.get(), (byte) 3), new d9t((mhg) p28Var5.Rc.get(), (lhg) p28Var5.pa.get(), (hgc) p28Var5.r3.get(), (kpe) p28Var5.kc.get()));
                grf grfVarP1 = p28Var3.p1();
                hz0 hz0Var = (hz0) p28Var3.T2.get();
                hz0Var.getClass();
                return new g4k(mapOptionsArgsZ, j4kVar, z1kVar, s0oVar, dVar, x1hVar, zt9Var, ecfVar, ybpVar, g830Var, ofyVar, kpeVar, eneVar, ljoVar, kx50Var, umeVar, fseVar, ximVar, g2kVar, k3lVarA, zctVar, ijcVar, grfVarP1, new xcj(hz0Var, 0), new ise(new m7k((k98) p28Var5.o3.get(), (ofy) p28Var5.c3.get())), new iib((j6b) p28Var5.r3.get(), (byte) 1));
            case 5:
                ModularUpsellFragment modularUpsellFragment = (ModularUpsellFragment) obj;
                h08 h08Var = modularUpsellFragment.b;
                if (h08Var == null) {
                    Intrinsics.l("modularUpsellViewModelFactory");
                    throw null;
                }
                Bundle bundleRequireArguments = modularUpsellFragment.requireArguments();
                bundleRequireArguments.getClass();
                t9h t9hVarL = al6.L(u8h.d, new bek((byte) 28));
                try {
                    String string = bundleRequireArguments.getString("ModularUpsellFragment:trigger_key");
                    if (string == null) {
                        string = "";
                    }
                    objB2 = t9hVarL.b(cn3.V(UpsellTrigger.Companion.serializer()), string);
                    break;
                } catch (Exception unused2) {
                }
                UpsellTrigger upsellTrigger = (UpsellTrigger) objB2;
                if (upsellTrigger == null) {
                    upsellTrigger = UpsellTrigger.Unknown.INSTANCE;
                }
                e08 e08Var2 = h08Var.a;
                p08 p08Var = (p08) e08Var2.d;
                p28 p28Var6 = e08Var2.b;
                return new s9l(upsellTrigger, (i08) p08Var.O.get(), (tfj) p28Var6.D2.get(), (ymx) p08Var.P.get(), (ssr) p08Var.S.get(), (v030) p08Var.T.get(), (n08) p08Var.V.get(), (y8l) p08Var.W.get(), (td8) p28Var6.A7.get(), (s9) p28Var6.V2.get(), p28Var6.B2(), (o08) p08Var.X.get(), new dre((j6b) p28Var6.r3.get(), (s9) p28Var6.V2.get()), (fa) p28Var6.k7.get(), new r8f((j6b) p08Var.b.r3.get(), (byte) 1));
            case 6:
                RecordingDetailActivity recordingDetailActivity = (RecordingDetailActivity) obj;
                u18 u18Var = recordingDetailActivity.A;
                if (u18Var != null) {
                    return u18Var.a(Long.valueOf(recordingDetailActivity.I()));
                }
                Intrinsics.l("recordingSaveFlowViewModelFactory");
                throw null;
            case 7:
                fx7 fx7Var4 = ((RecordingDetailFragment) obj).x;
                if (fx7Var4 != null) {
                    return fx7Var4.a(y4z.RecordingDetail, null);
                }
                Intrinsics.l("tooltipViewModelFactory");
                throw null;
            default:
                fx7 fx7Var5 = ((SavedActivity) obj).Y;
                if (fx7Var5 != null) {
                    return fx7Var5.a(y4z.Saved, null);
                }
                Intrinsics.l("tooltipViewModelFactory");
                throw null;
        }
    }
}
