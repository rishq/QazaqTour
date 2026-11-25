package defpackage;

import android.content.Context;
import android.hardware.SensorManager;
import android.os.Bundle;
import androidx.fragment.app.y;
import androidx.navigation.fragment.NavHostFragment;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.navigator.a;
import com.qazaqtour.qazaqtour.ui.settings.notifications.NotificationSettingsFragment;
import com.qazaqtour.multiuseravatar.MultiUserAvatar;
import com.facebook.shimmer.ShimmerFrameLayout;
import io.ktor.http.content.MultipartJvmKt;
import io.ktor.http.content.PartData;
import io.ktor.server.netty.NettyApplicationRequest;
import io.ktor.server.netty.http1.NettyConnectionPoint;
import io.ktor.server.netty.http2.NettyHttp2ApplicationRequest;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tck implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tck(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        Object value2;
        cpy cpyVar;
        byte b = this.b;
        byte b2 = 1;
        Object[] objArr = 0;
        Object obj = this.c;
        switch (b) {
            case 0:
                ShimmerFrameLayout shimmerFrameLayout = ((gjz) obj).c;
                shimmerFrameLayout.e();
                shimmerFrameLayout.a();
                return Unit.a;
            case 1:
                ((q36) ((tuc) obj).d).invoke();
                return Unit.a;
            case 2:
                return Integer.valueOf(((r1w) obj).a.b.size());
            case 3:
                ejd ejdVar = (ejd) obj;
                oyk oykVar = oyk.Flyover;
                ejdVar.getClass();
                oykVar.getClass();
                ((nqw) ejdVar.a).setValue(oykVar);
                return Unit.a;
            case 4:
                return new fj1(new qyj(obj, (byte) 8));
            case 5:
                return MultiUserAvatar.p((MultiUserAvatar) obj);
            case 6:
                sso ssoVar = (sso) CollectionsKt.firstOrNull(((q6d) ((t040) ((ufl) obj).b.d).c).b());
                if (ssoVar == null || !(ssoVar instanceof nso)) {
                    return null;
                }
                nso nsoVar = (nso) ssoVar;
                if (nsoVar.a == h1j.REFRESH) {
                    return nsoVar;
                }
                return null;
            case 7:
                return MultipartJvmKt._get_streamProvider_$lambda$0((PartData.FileItem) obj);
            case 8:
                zt9 zt9Var = (zt9) obj;
                y1x y1xVar = (y1x) zt9Var.e;
                if (y1xVar != null) {
                    cn3.x(y1xVar, "clearing listeners", null);
                }
                zt9Var.d = null;
                return Unit.a;
            case 9:
                sjl sjlVar = (sjl) obj;
                z85 z85Var = sjlVar.g;
                mnc mncVar = sjlVar.e;
                z85Var.b(mncVar.o, kf0.NoContent, gf0.ExploreTrails);
                z13 z13Var = ((b55) mncVar.c.a).a;
                z13 z13Var2 = z13Var != null ? z13Var : null;
                if (z13Var2 != null) {
                    z13Var2.w();
                }
                return Unit.a;
            case 10:
                NavHostFragment navHostFragment = (NavHostFragment) obj;
                Context context = navHostFragment.getContext();
                if (context == null) {
                    k530.f("NavController cannot be created before the fragment is attached");
                    return null;
                }
                dol dolVar = new dol(context);
                vml vmlVar = dolVar.b;
                vmlVar.R(navHostFragment);
                ll20 viewModelStore = navHostFragment.getViewModelStore();
                viewModelStore.getClass();
                vmlVar.S(viewModelStore);
                pjm pjmVar = vmlVar.t;
                Context contextRequireContext = navHostFragment.requireContext();
                contextRequireContext.getClass();
                y childFragmentManager = navHostFragment.getChildFragmentManager();
                childFragmentManager.getClass();
                pjmVar.a(new hd9(contextRequireContext, childFragmentManager));
                pjm pjmVar2 = vmlVar.t;
                Context contextRequireContext2 = navHostFragment.requireContext();
                contextRequireContext2.getClass();
                y childFragmentManager2 = navHostFragment.getChildFragmentManager();
                childFragmentManager2.getClass();
                int id = navHostFragment.getId();
                if (id == 0 || id == -1) {
                    id = R.id.nav_host_fragment_container;
                }
                pjmVar2.a(new fxd(contextRequireContext2, childFragmentManager2, id));
                fqu savedStateRegistry = navHostFragment.getSavedStateRegistry();
                savedStateRegistry.getClass();
                Bundle bundleA = savedStateRegistry.a.a("android-support-nav:fragment:navControllerState");
                if (bundleA != null) {
                    dolVar.f(bundleA);
                }
                fqu savedStateRegistry2 = navHostFragment.getSavedStateRegistry();
                eol eolVar = new eol(dolVar, objArr == true ? 1 : 0);
                savedStateRegistry2.getClass();
                savedStateRegistry2.a.g("android-support-nav:fragment:navControllerState", eolVar);
                fqu savedStateRegistry3 = navHostFragment.getSavedStateRegistry();
                savedStateRegistry3.getClass();
                Bundle bundleA2 = savedStateRegistry3.a.a("android-support-nav:fragment:graphId");
                if (bundleA2 != null) {
                    navHostFragment.d = bundleA2.getInt("android-support-nav:fragment:graphId");
                }
                fqu savedStateRegistry4 = navHostFragment.getSavedStateRegistry();
                eol eolVar2 = new eol(navHostFragment, b2);
                savedStateRegistry4.getClass();
                savedStateRegistry4.a.g("android-support-nav:fragment:graphId", eolVar2);
                int i = navHostFragment.d;
                v2y v2yVar = dolVar.h;
                if (i != 0) {
                    vmlVar.Q(((iol) v2yVar.getValue()).b(i), null);
                } else {
                    Bundle arguments = navHostFragment.getArguments();
                    int i2 = arguments != null ? arguments.getInt("android-support-nav:fragment:graphId") : 0;
                    Bundle bundle = arguments != null ? arguments.getBundle("android-support-nav:fragment:startDestinationArgs") : null;
                    if (i2 != 0) {
                        vmlVar.Q(((iol) v2yVar.getValue()).b(i2), bundle);
                    }
                }
                return dolVar;
            case 11:
                return ((ozq) ((j3h) obj).c).b(gqm.RawGpsPolylineEnabled, Boolean.FALSE);
            case 12:
                e6x e6xVar = ((ipo) obj).K;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, jpo.a((jpo) value, null, false, false, 3)));
                return Unit.a;
            case 13:
                uql uqlVar = (uql) obj;
                uqlVar.f.a.f(r7o.d, Boolean.TRUE, kzq.Apply);
                tfj.b(uqlVar.j.a(), "NavigationDetectorStateContainer", "User has disabled blue dot detection.", null, 12);
                e6x e6xVar2 = uqlVar.p;
                do {
                    value2 = e6xVar2.getValue();
                    cpyVar = ((gql) value2).b;
                    cpyVar.getClass();
                } while (!e6xVar2.k(value2, new gql(false, cpyVar)));
                return Unit.a;
            case 14:
                d3a d3aVar = (d3a) obj;
                if (d3aVar != null) {
                    if (d3aVar instanceof b3a) {
                        return eg4.U(((b3a) d3aVar).a);
                    }
                    if (d3aVar instanceof c3a) {
                        tfg tfgVar = ((c3a) d3aVar).a;
                        ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                        for (a3a a3aVar : tfgVar.b) {
                            int i3 = a3aVar.a;
                            long j = a3aVar.c;
                            arrayList.add(new jbi(isg.G(new hbi(i3, a3aVar.b)), ofj.M(iz4.j(new vz4(j), new vz4(vz4.c(j, 0.7f))), 0.0f, 0.0f, 14)));
                        }
                        return isg.c0(arrayList);
                    }
                }
                k530.a();
                return null;
            case 15:
                ((a) obj).B6(fxl.b);
                return Unit.a;
            case 16:
                ws10 ws10Var = ((vim) obj).f.a.k;
                ws10Var.getClass();
                return Long.valueOf(ws10Var.p());
            case 17:
                thm thmVar = (thm) obj;
                if (thmVar.c() == null) {
                    int i4 = shm.a[thmVar.a.g().ordinal()];
                    if (i4 == 1 || i4 == 2) {
                        thmVar.a(f7w.Collapsed);
                    } else if (i4 != 3 && i4 != 4) {
                        k530.a();
                        return null;
                    }
                }
                return Unit.a;
            case 18:
                b9k b9kVar = ((tum) obj).d;
                a9k a9kVar = b9kVar instanceof a9k ? (a9k) b9kVar : null;
                if (a9kVar == null) {
                    return null;
                }
                ArrayList arrayList2 = a9kVar.c;
                if (arrayList2.isEmpty()) {
                    return null;
                }
                return new gso(a9kVar.b + 1, arrayList2.size(), R.plurals.x_out_of_y, false);
            case 19:
                return NettyApplicationRequest.rawQueryParameters_delegate$lambda$1((NettyApplicationRequest) obj);
            case 20:
                return NettyConnectionPoint.scheme_delegate$lambda$0((NettyConnectionPoint) obj);
            case 21:
                return NettyHttp2ApplicationRequest.engineHeaders_delegate$lambda$2((NettyHttp2ApplicationRequest) obj);
            case 22:
                nwm nwmVar = (nwm) obj;
                int i5 = 0;
                int i6 = 0;
                Class<nwm> cls = nwm.class;
                return new u6a(new hrm(i6, nwmVar, cls, "getRequestLimitPerDomain", "getRequestLimitPerDomain()I", i5, (byte) 1), new hrm(i6, nwmVar, cls, "getLimitsByDomain", "getLimitsByDomain()Ljava/util/Map;", i5, (byte) 2));
            case 23:
                u3n u3nVar = (u3n) obj;
                u3nVar.i.b(u3nVar.e, kf0.NoService, gf0.Retry);
                u3nVar.f.invoke();
                return Unit.a;
            case 24:
                ((cbn) obj).f.f.invoke();
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                el20 el20Var = ((NotificationSettingsFragment) obj).b;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                edn ednVar = (edn) obj;
                rdn rdnVar = ednVar.a;
                te teVar = new te(rdnVar.a, rdnVar.b, rdnVar.c);
                ednVar.b = teVar;
                return teVar;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                dc8 dc8Var = ((jnn) obj).c;
                dc8Var.getClass();
                return new cc8(new hvt("\n                SELECT * FROM table_observation\n                ORDER BY datetime_millis DESC\n            ", new fmt((byte) 5)), dc8Var, dc8Var.a, new String[]{"table_observation_suggestion_image", "table_observation_suggestion", "table_observation"});
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((myn) obj).B6(vxn.b);
                return Unit.a;
            default:
                m930 m930Var = (m930) obj;
                return new m53((SensorManager) m930Var.b, (ofy) m930Var.d);
        }
    }
}
