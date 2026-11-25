package defpackage;

import android.content.Context;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.connections.connectionrequestspage.ConnectionRequestsFragment;
import com.qazaqtour.invalid.localmunity.connections.connectpage.ConnectionsFragment;
import com.qazaqtour.qazaqtour.ui.connections.ConnectionsListFragment;
import com.qazaqtour.byot.ui.CustomRouteEditorActivity;
import io.ktor.server.application.ServerConfigBuilder;
import io.ktor.server.config.ApplicationConfig;
import io.ktor.server.engine.CommandLineKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nb4 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nb4(l58 l58Var, t0k t0kVar, String str) {
        this.b = (byte) 26;
        this.d = t0kVar;
        this.c = str;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x027a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x027c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0289  */
    /* JADX WARN: Code duplicated, block: B:69:0x028c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v83, types: [v7f, w7f] */
    /* JADX WARN: Type inference failed for: r1v37, types: [y9a] */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v44, types: [java.util.ArrayList] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        ?? arrayList;
        ax9 ax9Var;
        oh0 oh0Var;
        ws10 ws10Var;
        sy0 zo9Var;
        koi koiVar;
        byte b = this.b;
        byte b2 = 4;
        byte b3 = 3;
        byte b4 = 2;
        boolean z = false;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ysy ysyVar = (ysy) obj2;
                wxr wxrVar = (wxr) obj;
                wxrVar.getClass();
                ((nqw) wxrVar.n).setValue(new cdx((String) obj3));
                ((nqw) wxrVar.p).setValue(new ujj(ysyVar.c));
                ((nqw) wxrVar.q).setValue(new ujj(ysyVar.d));
                Long l = ysyVar.e;
                if (l != null) {
                    ((nqw) wxrVar.r).setValue(new ujj(l.longValue()));
                }
                Long l2 = ysyVar.h;
                if (l2 != null) {
                    ((nqw) wxrVar.v).setValue(new ujj(l2.longValue()));
                }
                Long l3 = ysyVar.i;
                if (l3 != null) {
                    ((nqw) wxrVar.y).setValue(new ujj(l3.longValue()));
                }
                return Unit.a;
            case 1:
                zks zksVar = (zks) obj2;
                z = zksVar.b || ((ike) obj).v((cjg) obj3);
                zksVar.b = z;
                return Boolean.valueOf(!z);
            case 2:
                zks zksVar2 = (zks) obj2;
                boolean z2 = zksVar2.b || ((ike) obj).s0((ssq) obj3);
                zksVar2.b = z2;
                return Boolean.valueOf(!z2);
            case 3:
                d81 d81Var = (d81) obj2;
                z1o z1oVar = (z1o) obj;
                eny enyVar = (eny) ((uhl) obj3).getValue();
                if (enyVar != null) {
                    d81Var.invoke(Integer.valueOf(enyVar.b.g(z1oVar.a)));
                }
                return Unit.a;
            case 4:
                yr9 yr9Var = (yr9) obj;
                yr9Var.getClass();
                ((xq4) obj3).f1(yr9Var, (m4f) obj2);
                return Unit.a;
            case 5:
                bw4 bw4Var = (bw4) obj3;
                long j = ((h0t) obj).a;
                bw4Var.getClass();
                ln1.f0(a930.G(bw4Var), null, null, new tv4(bw4Var, (Continuation) null, bw4Var, j, (pw4) obj2), 3);
                return Unit.a;
            case 6:
                return CommandLineKt.CommandLineConfig$lambda$4((Map) obj3, (ApplicationConfig) obj2, (ServerConfigBuilder) obj);
            case 7:
                mwq mwqVar = (mwq) obj3;
                la5 la5Var = (la5) obj2;
                chg chgVar = la5Var.e;
                ((f45) obj).getClass();
                if (mwqVar != null) {
                    if (mwqVar instanceof lwq) {
                        la5Var.n = ((lwq) mwqVar).a.m626getIdDKY8Xjw();
                        f45 f45VarB6 = la5Var.U4();
                        chgVar.getClass();
                        return chg.J(f45VarB6, false);
                    }
                    if (mwqVar instanceof kwq) {
                        f45 f45VarB7 = la5Var.U4();
                        chgVar.getClass();
                        return chg.J(f45VarB7, false);
                    }
                }
                k530.a();
                return null;
            case 8:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ((ab5) obj3).b.D(ofuVar, (ArrayList) obj2);
                return Unit.a;
            case 9:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                return Long.valueOf(((ab5) obj3).c.G(ofuVar2, (db5) obj2));
            case 10:
                ji6 ji6Var = (ji6) obj3;
                jpi jpiVar = ((hf5) obj2).b;
                fy10 fy10Var = (fy10) obj;
                fy10Var.getClass();
                if (ji6Var instanceof li6) {
                    return jpiVar.k0(fy10Var.getLocalId(), ((li6) ji6Var).a.a.b(), r020.b.Map);
                }
                if (ji6Var instanceof ki6) {
                    return jpiVar.k0(fy10Var.getLocalId(), ((ki6) ji6Var).a.b.a.b(), r020.b.Map);
                }
                return ji6Var instanceof mi6 ? jpiVar.j0(fy10Var.getLocalId(), ((mi6) ji6Var).a.b.a) : he5.b;
            case 11:
                w0s w0sVar = (w0s) obj3;
                qi6 qi6Var = (qi6) obj2;
                evw evwVar = (evw) obj;
                evwVar.getClass();
                if (evwVar.l()) {
                    evwVar.a(w0sVar, qi6Var);
                }
                return qao.b;
            case 12:
                ofy ofyVar = (ofy) obj;
                ofyVar.getClass();
                ofyVar.m((dvp) obj3, (eaz) obj2);
                return Unit.a;
            case 13:
                ((nqw) ((fbi) obj3).f).setValue((o0v) obj2);
                return Unit.a;
            case 14:
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                m0i.e(m0iVar, null, null, nat.a, 3);
                m0i.e(m0iVar, null, null, new gh5(true, 164571324, new vr((i5t) obj3, (Function1) obj2, (byte) 9)), 3);
                return Unit.a;
            case 15:
                ((nz5) obj3).K6((oz5) obj2, (aee) obj);
                return Unit.a;
            case 16:
                ?? r0 = (w7f) obj3;
                ConnectionRequestsFragment connectionRequestsFragment = (ConnectionRequestsFragment) obj2;
                qyi qyiVar = (qyi) obj;
                if (qyiVar != null) {
                    if (qyiVar instanceof nyi) {
                        arrayList = new ArrayList(10);
                        for (int i = 0; i < 10; i++) {
                            arrayList.add(new b36(i, z ? (byte) 1 : (byte) 0));
                        }
                    } else if (qyiVar instanceof kyi) {
                        Iterable<d26> iterable = (Iterable) ((kyi) qyiVar).a;
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, iterable));
                        for (d26 d26Var : iterable) {
                            Context contextRequireContext = connectionRequestsFragment.requireContext();
                            contextRequireContext.getClass();
                            p26 p26VarM = c5q.M(d26Var, contextRequireContext);
                            long remoteId = d26Var.getConnection().getUser().getRemoteId();
                            jv1 jv1Var = new jv1(2, (q26) connectionRequestsFragment.i.getValue(), q26.class, "executeConnectionUpdate", "executeConnectionUpdate(Lcom/qazaqtour/qazaqtour/community/connections/model/ConnectionActionDetails;Lcom/qazaqtour/qazaqtour/util/analytics/AnalyticsEnumerations$CommunityConnectActionLocationValues;)V", 0, (byte) 9);
                            ft4 ft4Var = new ft4(1, connectionRequestsFragment, ConnectionRequestsFragment.class, "navigateToProfile", "navigateToProfile(J)V", 0, (byte) 12);
                            l8i viewLifecycleOwner = connectionRequestsFragment.getViewLifecycleOwner();
                            viewLifecycleOwner.getClass();
                            wic wicVar = connectionRequestsFragment.g;
                            if (wicVar == null) {
                                Intrinsics.l("feedAnalyticsLogger");
                                throw null;
                            }
                            b06 b06Var = connectionRequestsFragment.h;
                            if (b06Var == null) {
                                Intrinsics.l("analyticsResourcesFactory");
                                throw null;
                            }
                            arrayList2.add(new o26(remoteId, p26VarM, jv1Var, ft4Var, 0, viewLifecycleOwner, wicVar, b06Var.a(x16.ConnectionRequestPage), 48));
                        }
                        arrayList = arrayList2;
                    } else if (qyiVar instanceof myi) {
                        arrayList = y9a.b;
                    }
                    r0.l(arrayList);
                    return Unit.a;
                }
                k530.a();
                return null;
            case 17:
                cg20 cg20Var = (cg20) obj3;
                cg20 cg20Var2 = (cg20) obj2;
                Object[] objArr = (Object[]) obj;
                vs5 vs5Var = ConnectionsFragment.r;
                objArr.getClass();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : objArr) {
                    if (obj4 instanceof List) {
                        arrayList3.add(obj4);
                    }
                }
                List list = (List) CollectionsKt.W(0, arrayList3);
                if (list == null) {
                    list = y9a.b;
                }
                List list2 = (List) CollectionsKt.W(1, arrayList3);
                if (list2 == null) {
                    list2 = y9a.b;
                }
                List list3 = (List) CollectionsKt.W(2, arrayList3);
                if (list3 == null) {
                    list3 = y9a.b;
                }
                List list4 = (List) CollectionsKt.W(3, arrayList3);
                if (list4 == null) {
                    list4 = y9a.b;
                }
                List list5 = (List) CollectionsKt.W(4, arrayList3);
                if (list5 == null) {
                    list5 = y9a.b;
                }
                Collection collection = (List) CollectionsKt.W(5, arrayList3);
                if (collection == null) {
                    collection = y9a.b;
                }
                list.getClass();
                list2.getClass();
                list3.getClass();
                list4.getClass();
                list5.getClass();
                collection.getClass();
                return !collection.isEmpty() ? collection : jz4.r(iz4.j(a.c(cg20Var), list, list2, list3, list5, list4, a.c(cg20Var2)));
            case 18:
                ConnectionsListFragment connectionsListFragment = (ConnectionsListFragment) obj3;
                lyo lyoVar = (lyo) obj2;
                Throwable th = (Throwable) obj;
                fv5 fv5Var = ConnectionsListFragment.o;
                th.getClass();
                g46 g46VarB0 = connectionsListFragment.b0();
                wvh wvhVar = connectionsListFragment.i;
                if (wvhVar == null) {
                    Intrinsics.l("nullStateFactory");
                    throw null;
                }
                c26 c26Var = (c26) wvhVar.get();
                k46 k46Var = new k46(lyoVar);
                nj5 nj5Var = new nj5((byte) 7);
                c26Var.getClass();
                g46VarB0.getClass();
                boolean z3 = th instanceof u46;
                c26Var.c.a(c26.c(g46VarB0), z3 ? kf0.NoContent : kf0.ServerError);
                if (z3) {
                    boolean z4 = g46VarB0 instanceof b46;
                    rw9 rw9Var = rw9.b;
                    if (z4) {
                        b46 b46Var = (b46) g46VarB0;
                        ax9Var = b46Var.c ? c26.a(R.drawable.illustration_denali_shroom, R.string.null_state_first_party_no_followings_title, R.string.null_state_first_party_no_followings_message, new tw9(R.string.connect_with_friends, new bp5(c26Var, b46Var, b3))) : c26.a(R.drawable.illustration_denali_shroom, R.string.null_state_third_party_no_followings_title, R.string.null_state_third_party_no_followings_message, rw9Var);
                    } else if (g46VarB0 instanceof a46) {
                        a46 a46Var = (a46) g46VarB0;
                        ax9Var = a46Var.c ? c26.a(R.drawable.illustration_denali_shroom, R.string.null_state_first_party_no_followers_title, R.string.null_state_first_party_no_followers_message, new tw9(R.string.connect_with_friends, new bp5(c26Var, a46Var, b2))) : c26.a(R.drawable.illustration_denali_shroom, R.string.null_state_third_party_no_followers_title, R.string.null_state_third_party_no_followers_message, new uw9(new ww5(c26Var, a46Var, k46Var, nj5Var, null, (byte) 1)));
                    } else if (g46VarB0 instanceof e46) {
                        ax9Var = c26.a(R.drawable.illustration_denali_shroom, R.string.null_state_no_mutual_connections_title, R.string.null_state_no_mutual_connections_message, rw9Var);
                    } else if (g46VarB0 instanceof f46) {
                        ax9Var = c26.a(R.drawable.illustration_denali_butterfly, R.string.reactions_null_state_title, R.string.reactions_null_state_message, rw9Var);
                    } else if (g46VarB0 instanceof c46) {
                        ax9Var = c26.a(R.drawable.illustration_denali_shroom, R.string.feed_error_null_state_title, R.string.feed_error_null_state_message, rw9Var);
                    } else {
                        if (!(g46VarB0 instanceof d46)) {
                            k530.a();
                            return null;
                        }
                        ax9Var = c26.a(R.drawable.ic_blocked, R.string.blocked_members_nullstate_title, R.string.blocked_members_nullstate_message, rw9Var);
                    }
                } else {
                    ax9Var = new ax9(R.drawable.illustration_denali_tent, R.string.feed_error_null_state_title, R.string.feed_error_null_state_message, new yw9(Integer.valueOf(R.dimen.follow_list_null_state_top_margin)), null, 48);
                }
                return new qw9(ax9Var, a930.G((b56) connectionsListFragment.l.getValue()), vbh.B(connectionsListFragment.getLifecycle()));
            case 19:
                re6 re6Var = (re6) obj3;
                wd0 wd0Var = (wd0) obj2;
                List list6 = (List) obj;
                list6.getClass();
                int size = list6.size();
                s9 s9Var = re6Var.E;
                qzi qziVar = re6Var.h;
                if (qziVar != null) {
                    if (qziVar instanceof nzi) {
                        String strValueOf = String.valueOf(((nzi) qziVar).d);
                        ws10 ws10Var2 = s9Var.a.k;
                        ws10Var2.getClass();
                        zo9Var = new zpi(String.valueOf(size - 2), strValueOf, ws10Var2.r(((nzi) qziVar).d));
                    } else if (qziVar instanceof yyi) {
                        String strValueOf2 = String.valueOf(((yyi) qziVar).d);
                        ws10 ws10Var3 = s9Var.a.k;
                        ws10Var3.getClass();
                        zo9Var = new ue(String.valueOf(size), ws10Var3.r(((yyi) qziVar).d), strValueOf2, wd0Var);
                    } else {
                        if (qziVar instanceof czi) {
                            ak0 ak0Var = ak0.Completed;
                            String strValueOf3 = String.valueOf(((czi) qziVar).d);
                            ws10 ws10Var4 = s9Var.a.k;
                            ws10Var4.getClass();
                            koiVar = new koi(Long.valueOf(size), "1001", ak0Var, ws10Var4.r(((czi) qziVar).d), strValueOf3);
                        } else if (qziVar instanceof hzi) {
                            ak0 ak0Var2 = ak0.Favorites;
                            ws10 ws10Var5 = s9Var.a.k;
                            ws10Var5.getClass();
                            koiVar = new koi(Long.valueOf(size), "1000", ak0Var2, true, String.valueOf(ws10Var5.p()));
                        } else if (qziVar instanceof kzi) {
                            kzi kziVar = (kzi) qziVar;
                            String strValueOf4 = String.valueOf(kziVar.g);
                            ak0 ak0Var3 = ak0.Custom;
                            String strValueOf5 = String.valueOf(kziVar.d);
                            ws10 ws10Var6 = s9Var.a.k;
                            ws10Var6.getClass();
                            koiVar = new koi(Long.valueOf(size), strValueOf4, ak0Var3, ws10Var6.r(((kzi) qziVar).d), strValueOf5);
                        } else if (qziVar instanceof fzi) {
                            ws10 ws10Var7 = s9Var.a.k;
                            ws10Var7.getClass();
                            zo9Var = new g57(String.valueOf(size), String.valueOf(ws10Var7.p()));
                        } else if (qziVar instanceof pzi) {
                            if (size == 0) {
                                ws10 ws10Var8 = s9Var.a.k;
                                ws10Var8.getClass();
                                if (!ws10Var8.s()) {
                                    oh0Var = oh0.ProAwareness;
                                } else if (size == 0) {
                                    ws10Var = s9Var.a.k;
                                    ws10Var.getClass();
                                    if (ws10Var.s()) {
                                        oh0Var = oh0.ProUserUpsell;
                                    } else {
                                        oh0Var = oh0.Downloads;
                                    }
                                } else {
                                    oh0Var = oh0.Downloads;
                                }
                            } else if (size == 0) {
                                ws10Var = s9Var.a.k;
                                ws10Var.getClass();
                                if (ws10Var.s()) {
                                    oh0Var = oh0.ProUserUpsell;
                                } else {
                                    oh0Var = oh0.Downloads;
                                }
                            } else {
                                oh0Var = oh0.Downloads;
                            }
                            zo9Var = new zo9(String.valueOf(size), oh0Var);
                        }
                        zo9Var = koiVar;
                    }
                    re6Var.c.b(zo9Var);
                    return Unit.a;
                }
                k530.l("Unsupported LoadConfig in ContentListFragmentViewModel");
                return null;
            case 20:
                ((yrj) obj).getClass();
                ((xe6) obj3).a.V5((kg6) obj2);
                return Unit.a;
            case 21:
                x5i x5iVar = (x5i) obj3;
                yl3 yl3Var = (yl3) obj2;
                dvh dvhVar = (dvh) obj;
                dvhVar.a();
                if (((Boolean) ((nqw) x5iVar.s).getValue()).booleanValue() || x5iVar.e()) {
                    yr9.K(dvhVar, yl3Var, 0L, 0L, 0.0f, null, 126);
                }
                return Unit.a;
            case 22:
                CustomRouteEditorActivity customRouteEditorActivity = (CustomRouteEditorActivity) obj3;
                qn10 qn10Var = (qn10) obj;
                int i2 = CustomRouteEditorActivity.z;
                qn10Var.getClass();
                ((f7k) customRouteEditorActivity.p.getValue()).E6(new n6k((qlo) obj2, qn10Var, customRouteEditorActivity.v().i.R3()));
                return Unit.a;
            case 23:
                m0i m0iVar2 = (m0i) obj;
                m0iVar2.getClass();
                tfg tfgVar = ((ii7) obj3).a;
                m0iVar2.f(tfgVar.b.size(), new z5(new ys6((byte) 21), tfgVar, b2), new sk(tfgVar, (byte) 7), new gh5(true, 802480018, new g01(tfgVar, (lf7) obj2, b4)));
                return Unit.a;
            case 24:
                w5x w5xVar = (w5x) obj2;
                idq idqVar = (idq) obj;
                idqVar.getClass();
                Iterator it = ((ArrayList) obj3).iterator();
                while (it.hasNext()) {
                    idqVar.r((jdq) it.next(), 0, 0, ((Number) w5xVar.getValue()).floatValue());
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ofu ofuVar3 = (ofu) obj;
                ofuVar3.getClass();
                ((l58) obj3).b.E(ofuVar3, (u0k) obj2);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                t0k t0kVar = (t0k) obj2;
                String str = (String) obj3;
                ofu ofuVar4 = (ofu) obj;
                ofuVar4.getClass();
                ufu ufuVarI1 = ofuVar4.i1("UPDATE MAP_LAYER_DOWNLOAD_BUNDLE SET status = ? WHERE mapBundleKey = ?");
                try {
                    ufuVarI1.I(1, vo5.c(t0kVar));
                    ufuVarI1.I(2, str);
                    ufuVarI1.g1();
                    return Unit.a;
                } finally {
                    ufuVarI1.close();
                }
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ofu ofuVar5 = (ofu) obj;
                ofuVar5.getClass();
                return Integer.valueOf(((s58) obj3).d.G(ofuVar5, (ArrayList) obj2));
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ofu ofuVar6 = (ofu) obj;
                ofuVar6.getClass();
                return Integer.valueOf(((w58) obj3).b.F(ofuVar6, (cbx) obj2));
            default:
                ofu ofuVar7 = (ofu) obj;
                ofuVar7.getClass();
                return Long.valueOf(((dc8) obj3).P.T(ofuVar7, (sqa) obj2));
        }
    }

    public /* synthetic */ nb4(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
