package defpackage;

import android.app.Notification;
import android.graphics.PointF;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.connections.connectpage.ConnectionsFragment;
import com.qazaqtour.qazaqtour.ui.homepage.hybrid.compose.ExploreFragment;
import com.qazaqtour.infra.map.area.download.AreaDownloadWorker;
import com.mapbox.bindgen.Value;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jv1 extends v4e implements Function2 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv1(mnd mndVar) {
        super(2, mndVar, mnd.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0);
        this.b = (byte) 24;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r6v12 */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        w4v w4vVar;
        ofy ofyVar;
        caz cazVar;
        cs0 cs0Var;
        es0 es0Var;
        es0 es0Var2;
        ks0 ks0Var;
        Object objK0;
        boolean zIsFocused;
        boolean zIsFocused2;
        int i;
        byte b = 15;
        int i2 = 0;
        uzh uzhVar = 0;
        switch (this.b) {
            case 0:
                long j = ((v30) obj).a;
                long jLongValue = ((Number) obj2).longValue();
                boq boqVar = (boq) this.receiver;
                boqVar.getClass();
                ln1.f0(a930.G(boqVar), null, null, new aoq(boqVar, j, jLongValue, null), 3);
                return Unit.a;
            case 1:
                Object objH = ((AreaDownloadWorker) this.receiver).h((o02) obj, (Continuation) obj2);
                return objH == vo6.COROUTINE_SUSPENDED ? objH : Unit.a;
            case 2:
                String str = (String) obj;
                Value value = (Value) obj2;
                str.getClass();
                value.getClass();
                ((w82) this.receiver).a(str, value);
                return Unit.a;
            case 3:
                ggc ggcVar = (ggc) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ggcVar.getClass();
                ((r93) this.receiver).B6(ggcVar, zBooleanValue);
                return Unit.a;
            case 4:
                PointF pointF = (PointF) obj;
                PointF pointF2 = (PointF) obj2;
                pointF.getClass();
                pointF2.getClass();
                ((fa3) this.receiver).getClass();
                return fa3.a(pointF, pointF2);
            case 5:
                bhv bhvVar = (bhv) obj;
                z8v z8vVar = (z8v) obj2;
                bhvVar.getClass();
                z8vVar.getClass();
                ((lg4) this.receiver).D6(bhvVar, z8vVar);
                return Unit.a;
            case 6:
                wz5 wz5Var = (wz5) obj;
                oe0 oe0Var = (oe0) obj2;
                wz5Var.getClass();
                oe0Var.getClass();
                ((Function2) this.receiver).invoke(wz5Var, oe0Var);
                return Unit.a;
            case 7:
                wz5 wz5Var2 = (wz5) obj;
                oe0 oe0Var2 = (oe0) obj2;
                wz5Var2.getClass();
                oe0Var2.getClass();
                fy5 fy5Var = (fy5) this.receiver;
                fy5Var.getClass();
                cdo cdoVar = fy5Var.g;
                long j2 = wz5Var2.a;
                sdi sdiVar = wz5Var2.b;
                cdo.c(cdoVar, j2, sdiVar);
                fy5Var.h.a(new xz5(sdiVar.getRel(), oe0Var2, null, Integer.valueOf(wz5Var2.d), wz5Var2.a, wz5Var2.e, 4));
                return Unit.a;
            case 8:
                String str2 = (String) obj;
                String str3 = ((pfn) obj2).a;
                str2.getClass();
                nz5 nz5Var = (nz5) this.receiver;
                nz5Var.getClass();
                ln1.f0(a930.G(nz5Var), null, null, new az5(nz5Var, str2, str3, null, (byte) 1), 3);
                return Unit.a;
            case 9:
                wz5 wz5Var3 = (wz5) obj;
                oe0 oe0Var3 = (oe0) obj2;
                wz5Var3.getClass();
                oe0Var3.getClass();
                q26 q26Var = (q26) this.receiver;
                q26Var.getClass();
                uhg uhgVar = q26Var.c;
                long j3 = wz5Var3.a;
                sdi sdiVar2 = wz5Var3.b;
                uhgVar.getClass();
                sdiVar2.getClass();
                Object domain = s06.toDomain(sdiVar2);
                hzg.W(domain);
                uhgVar.a(j3, (hr10) domain, null, null);
                q26Var.d.a(new xz5(sdiVar2.getRel(), oe0Var3, null, Integer.valueOf(wz5Var3.d), wz5Var3.a, wz5Var3.e, 4));
                return Unit.a;
            case 10:
                long jLongValue2 = ((Number) obj).longValue();
                int iIntValue = ((Number) obj2).intValue();
                ConnectionsFragment connectionsFragment = (ConnectionsFragment) this.receiver;
                vs5 vs5Var = ConnectionsFragment.r;
                ((wuk) connectionsFragment.m.getValue()).d.d(iIntValue, jLongValue2, sf0.MemberSearchTextResult, 0, null);
                q activity = connectionsFragment.getActivity();
                z13 z13Var = activity instanceof z13 ? (z13) activity : null;
                if (z13Var != null) {
                    z13Var.D(jLongValue2, null);
                }
                return Unit.a;
            case 11:
                wz5 wz5Var4 = (wz5) obj;
                oe0 oe0Var4 = (oe0) obj2;
                wz5Var4.getClass();
                oe0Var4.getClass();
                w56 w56Var = (w56) this.receiver;
                w56Var.getClass();
                zz5 zz5Var = w56Var.f;
                sdi sdiVar3 = wz5Var4.b;
                zz5Var.a(new xz5(sdiVar3.getRel(), oe0Var4, null, Integer.valueOf(wz5Var4.d), wz5Var4.a, wz5Var4.e, 4));
                uhg uhgVar2 = w56Var.e;
                long j4 = wz5Var4.a;
                uhgVar2.getClass();
                sdiVar3.getClass();
                Object domain2 = s06.toDomain(sdiVar3);
                hzg.W(domain2);
                uhgVar2.a(j4, (hr10) domain2, null, null);
                return Unit.a;
            case 12:
                wz5 wz5Var5 = (wz5) obj;
                oe0 oe0Var5 = (oe0) obj2;
                wz5Var5.getClass();
                oe0Var5.getClass();
                w56 w56Var2 = (w56) this.receiver;
                w56Var2.getClass();
                cdo cdoVar2 = w56Var2.d;
                long j5 = wz5Var5.a;
                sdi sdiVar4 = wz5Var5.b;
                cdo.c(cdoVar2, j5, sdiVar4);
                w56Var2.f.a(new xz5(sdiVar4.getRel(), oe0Var5, null, Integer.valueOf(wz5Var5.d), wz5Var5.a, wz5Var5.e, 4));
                return Unit.a;
            case 13:
                wz5 wz5Var6 = (wz5) obj;
                oe0 oe0Var6 = (oe0) obj2;
                wz5Var6.getClass();
                oe0Var6.getClass();
                b56 b56Var = (b56) this.receiver;
                b56Var.getClass();
                b56Var.i.v(wz5Var6.a, wz5Var6.b, new ga(b56Var, wz5Var6, oe0Var6, (byte) 17));
                return Unit.a;
            case 14:
                wt0 wt0Var = (wt0) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                wt0Var.getClass();
                ((zb6) this.receiver).j5(wt0Var, zBooleanValue2);
                return Unit.a;
            case 15:
                String str4 = (String) obj;
                String str5 = (String) obj2;
                str4.getClass();
                str5.getClass();
                ((t77) this.receiver).Y2(str4, str5);
                return Unit.a;
            case 16:
                int iIntValue2 = ((Number) obj).intValue();
                j7v j7vVar = (j7v) obj2;
                j7vVar.getClass();
                o6v o6vVar = (o6v) this.receiver;
                o6vVar.getClass();
                Long lValueOf = Long.valueOf(iIntValue2);
                y3v y3vVar = j7vVar.a;
                String strA = y3vVar.a();
                if (y3vVar instanceof o3v) {
                    w4vVar = w4v.Filter;
                } else if (y3vVar instanceof p3v) {
                    w4vVar = w4v.Guide;
                } else if (y3vVar instanceof r3v) {
                    w4vVar = w4v.Page;
                } else if (y3vVar instanceof s3v) {
                    w4vVar = w4v.Park;
                } else if (y3vVar instanceof t3v) {
                    w4vVar = w4v.Place;
                } else if (y3vVar instanceof u3v) {
                    w4vVar = w4v.Poi;
                } else if (y3vVar instanceof x3v) {
                    w4vVar = w4v.Trail;
                } else if (y3vVar instanceof w3v) {
                    w4vVar = w4v.SponsoredList;
                } else if (y3vVar instanceof n3v) {
                    w4vVar = w4v.ExploreCollection;
                } else {
                    if (!(y3vVar instanceof q3v)) {
                        k530.a();
                        return null;
                    }
                    w4vVar = w4v.NlsQuery;
                }
                Long lValueOf2 = Long.valueOf(((String) o6vVar.h.getValue()).length());
                o6vVar.c.getClass();
                j4v j4vVar = j4v.User;
                k4v k4vVar = k4v.CustomRouteEditor;
                j4vVar.getClass();
                k4vVar.getClass();
                f5v f5vVar = f5v.SearchSuggestion;
                f5vVar.getClass();
                x1v x1vVar = o6vVar.f;
                x1vVar.getClass();
                ofy ofyVar2 = x1vVar.a;
                caz cazVar2 = x1v.c;
                ofyVar2.f(cazVar2);
                try {
                    laz lazVar = new laz(ofyVar2, cazVar2);
                    if (w4vVar != null) {
                        switch (y1v.a[w4vVar.ordinal()]) {
                            case 1:
                                cs0Var = cs0.Filter;
                                break;
                            case 2:
                                cs0Var = cs0.Guide;
                                break;
                            case 3:
                                cs0Var = cs0.SponsoredList;
                                break;
                            case 4:
                                cs0Var = cs0.ExploreCollection;
                                break;
                            case 5:
                                cs0Var = cs0.GuideIndex;
                                break;
                            case 6:
                                cs0Var = cs0.Area;
                                break;
                            case 7:
                                cs0Var = cs0.Place;
                                break;
                            case 8:
                                cs0Var = cs0.Poi;
                                break;
                            case 9:
                                cs0Var = cs0.Trail;
                                break;
                            case 10:
                                cs0Var = cs0.Unknown;
                                break;
                            default:
                                k530.a();
                                cs0Var = null;
                                break;
                        }
                    } else {
                        cs0Var = null;
                    }
                    switch (y1v.b[k4vVar.ordinal()]) {
                        case 1:
                            es0Var = es0.CustomRouteCreator;
                            es0Var2 = es0Var;
                            break;
                        case 2:
                            es0Var = es0.ExploreListView;
                            es0Var2 = es0Var;
                            break;
                        case 3:
                            es0Var = es0.ExploreMapView;
                            es0Var2 = es0Var;
                            break;
                        case 4:
                            es0Var = es0.GlobalNav;
                            es0Var2 = es0Var;
                            break;
                        case 5:
                            es0Var = es0.Homepage;
                            es0Var2 = es0Var;
                            break;
                        case 6:
                            es0Var = es0.LocationFeed;
                            es0Var2 = es0Var;
                            break;
                        case 7:
                            es0Var = es0.LocationPage;
                            es0Var2 = es0Var;
                            break;
                        case 8:
                            es0Var = es0.ParksPage;
                            es0Var2 = es0Var;
                            break;
                        case 9:
                            es0Var = es0.TrailPage;
                            es0Var2 = es0Var;
                            break;
                        case 10:
                            es0Var = es0.Unknown;
                            es0Var2 = es0Var;
                            break;
                        default:
                            k530.a();
                            es0Var2 = null;
                            break;
                    }
                    qy0 qy0Var = qy0.Unknown;
                    switch (y1v.c[f5vVar.ordinal()]) {
                        case 1:
                            ks0Var = ks0.Nearby;
                            break;
                        case 2:
                            ks0Var = ks0.Recent;
                            break;
                        case 3:
                            ks0Var = ks0.SearchSuggestion;
                            break;
                        case 4:
                            ks0Var = ks0.NlsOpenQuery;
                            break;
                        case 5:
                            ks0Var = ks0.SuggestedPrompt;
                            break;
                        case 6:
                            ks0Var = ks0.RecentNls;
                            break;
                        case 7:
                            ks0Var = ks0.Unknown;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    ks0 ks0Var2 = ks0Var;
                    ofyVar = ofyVar2;
                    try {
                        cazVar = cazVar2;
                        try {
                            lazVar.a(new tz0(new v4v(null, lValueOf, strA, cs0Var, es0Var2, null, lValueOf2, null, qy0Var, ks0Var2, 5857)));
                            ofyVar.c(cazVar);
                            ln1.f0(a930.G(o6vVar), o6vVar.g, null, new moq(o6vVar, j7vVar, uzhVar, b), 2);
                            return Unit.a;
                        } catch (Exception e) {
                            e = e;
                            ofyVar.e(cazVar);
                            throw e;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        cazVar = cazVar2;
                        ofyVar.e(cazVar);
                        throw e;
                    }
                } catch (Exception e3) {
                    e = e3;
                    ofyVar = ofyVar2;
                }
                break;
            case 17:
                int iIntValue3 = ((Number) obj).intValue();
                Notification notification = (Notification) obj2;
                notification.getClass();
                dg8 dg8Var = (dg8) this.receiver;
                dg8Var.getClass();
                y.a("DebugNotificationGroupManager", "Showing debug notification for " + iIntValue3);
                NotificationManagerCompat notificationManagerCompat = dg8Var.a;
                notificationManagerCompat.notify(iIntValue3, notification);
                int iE = dg8Var.e();
                d8n d8nVar = new d8n(dg8Var.b, "debug");
                d8nVar.e = d8n.e("Debug Notifications");
                d8nVar.f = d8n.e("Debug notifications: " + iE);
                d8nVar.G.icon = R.drawable.qazaqtour_notification_icon;
                d8nVar.r = "DEBUG_GROUP";
                d8nVar.s = true;
                d8nVar.H = true;
                notificationManagerCompat.notify(2222, d8nVar.c());
                return Unit.a;
            case 18:
                s600 s600Var = (s600) this.receiver;
                s600Var.getClass();
                ln1.f0(a930.G(s600Var), null, null, new dyi(s600Var, ((Number) obj).intValue(), (List) obj2, null), 3);
                return Unit.a;
            case 19:
                int iIntValue4 = ((Number) obj).intValue();
                Notification notification2 = (Notification) obj2;
                notification2.getClass();
                ym9 ym9Var = (ym9) this.receiver;
                ym9Var.getClass();
                y.a("DownloadNotificationGroupManager", "Showing Download notification for " + iIntValue4);
                ym9Var.a.notify(iIntValue4, notification2);
                return Unit.a;
            case 20:
                s6w s6wVar = (s6w) obj;
                float fFloatValue = ((Number) obj2).floatValue();
                s6wVar.getClass();
                hvb hvbVar = (hvb) this.receiver;
                hvbVar.getClass();
                if (!((Boolean) hvbVar.j.b.getValue()).booleanValue()) {
                    e6x e6xVar = hvbVar.i;
                    Boolean boolValueOf = Boolean.valueOf(s6wVar.f() != f7w.Hidden);
                    e6xVar.getClass();
                    e6xVar.m(null, boolValueOf);
                }
                ptb ptbVar = hvbVar.g;
                s5w s5wVar = (s5w) hvbVar.n.b.getValue();
                r5w r5wVarG = s6wVar.g();
                float fD = s6wVar.d();
                float fC = s6wVar.c();
                Map map = s6wVar.f;
                f7w f7wVarF = s6wVar.f();
                s5wVar.getClass();
                r5wVarG.getClass();
                map.getClass();
                f7wVarF.getClass();
                s5w s5wVar2 = new s5w(r5wVarG, fD, fFloatValue, fC, map, f7wVarF);
                mr4 mr4VarG = a930.G(hvbVar);
                ptbVar.getClass();
                ln1.f0(mr4VarG, null, null, new v6b(ptbVar, (Continuation) uzhVar, s5wVar2, b), 3);
                return Unit.a;
            case 21:
                int iIntValue5 = ((Number) obj).intValue();
                int iIntValue6 = ((Number) obj2).intValue();
                ExploreFragment exploreFragment = (ExploreFragment) this.receiver;
                dgh[] dghVarArr = ExploreFragment.O;
                v7b v7bVar = (v7b) exploreFragment.U().n;
                t7b t7bVar = t7b.i;
                boolean z = !exploreFragment.c0().b().isEmpty();
                boolean zC = exploreFragment.c0().c();
                v7bVar.getClass();
                v7bVar.b(new x9b(t7bVar, iIntValue5, iIntValue6, z, zC));
                ((hz0) exploreFragment.U().r).b(new p57(null, ci0.ExploreMap, null, null, 125));
                q3c q3cVarW = exploreFragment.W();
                irj irjVar = (irj) exploreFragment.X().d.c.getValue();
                vie vieVarU = irjVar.a;
                if (vieVarU == null) {
                    List list = irjVar.b;
                    vieVarU = list != null ? wgj.U(list) : null;
                }
                ln1.f0(a930.G(q3cVarW), null, null, new w0c(vieVarU, q3cVarW, (Continuation) null), 3);
                return Unit.a;
            case 22:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                Continuation continuation = (Continuation) obj2;
                q3c q3cVar = (q3c) this.receiver;
                q3cVar.M4(zBooleanValue3);
                if (!zBooleanValue3 || (objK0 = ln1.K0(q3cVar.A, new o0c(q3cVar, uzhVar, (byte) 7), continuation)) != vo6.COROUTINE_SUSPENDED) {
                    objK0 = Unit.a;
                }
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                if (objK0 != vo6Var) {
                    objK0 = Unit.a;
                }
                return objK0 == vo6Var ? objK0 : Unit.a;
            case 23:
                and andVar = (and) obj;
                and andVar2 = (and) obj2;
                dnd dndVar = (dnd) this.receiver;
                if (dndVar.o && (zIsFocused = andVar2.isFocused()) != andVar.isFocused()) {
                    if (zIsFocused) {
                        els elsVar = new els();
                        isg.N(dndVar, new ge(elsVar, dndVar, HttpConstants.CR));
                        uzh uzhVar2 = (uzh) elsVar.b;
                        if (uzhVar2 != null) {
                            uzhVar2.a();
                            uzhVar = uzhVar2;
                        }
                        dndVar.s = uzhVar;
                    } else {
                        uzh uzhVar3 = dndVar.s;
                        if (uzhVar3 != null) {
                            uzhVar3.b();
                        }
                        dndVar.s = null;
                    }
                }
                return Unit.a;
            case 24:
                and andVar3 = (and) obj;
                and andVar4 = (and) obj2;
                mnd mndVar = (mnd) this.receiver;
                if (mndVar.o && (zIsFocused2 = andVar4.isFocused()) != andVar3.isFocused()) {
                    Function1 function1 = mndVar.s;
                    if (function1 != null) {
                        function1.invoke(Boolean.valueOf(zIsFocused2));
                    }
                    hw5 hw5Var = nnd.p;
                    if (zIsFocused2) {
                        ln1.f0(mndVar.Q0(), null, null, new jn5((Object) mndVar, (Continuation) uzhVar, (byte) 23), 3);
                        els elsVar2 = new els();
                        isg.N(mndVar, new p2a(elsVar2, mndVar, (byte) 26));
                        uzh uzhVar4 = (uzh) elsVar2.b;
                        if (uzhVar4 != null) {
                            uzhVar4.a();
                        } else {
                            uzhVar4 = null;
                        }
                        mndVar.u = uzhVar4;
                        w4n w4nVar = mndVar.v;
                        if (w4nVar != null && w4nVar.i1().o && mndVar.o) {
                            gr00.a(mndVar, hw5Var);
                        }
                    } else {
                        uzh uzhVar5 = mndVar.u;
                        if (uzhVar5 != null) {
                            uzhVar5.b();
                        }
                        mndVar.u = null;
                        if (mndVar.o) {
                            gr00.a(mndVar, hw5Var);
                        }
                    }
                    cn3.a0(mndVar);
                    lgl lglVar = mndVar.r;
                    if (lglVar != null) {
                        xld xldVar = mndVar.t;
                        if (zIsFocused2) {
                            if (xldVar != null) {
                                mndVar.f1(lglVar, new yld(xldVar));
                                mndVar.t = null;
                            }
                            xld xldVar2 = new xld();
                            mndVar.f1(lglVar, xldVar2);
                            mndVar.t = xldVar2;
                        } else if (xldVar != null) {
                            mndVar.f1(lglVar, new yld(xldVar));
                            mndVar.t = null;
                        }
                    }
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                wz5 wz5Var7 = (wz5) obj;
                oe0 oe0Var7 = (oe0) obj2;
                wz5Var7.getClass();
                oe0Var7.getClass();
                n1e n1eVar = (n1e) this.receiver;
                n1eVar.getClass();
                cdo cdoVar3 = n1eVar.c;
                long j6 = wz5Var7.a;
                sdi sdiVar5 = wz5Var7.b;
                cdo.c(cdoVar3, j6, sdiVar5);
                n1eVar.d.a(new xz5(sdiVar5.getRel(), oe0Var7, null, Integer.valueOf(wz5Var7.d), wz5Var7.a, wz5Var7.e, 4));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                long jLongValue3 = ((Number) obj).longValue();
                long jLongValue4 = ((Number) obj2).longValue();
                idf idfVar = (idf) ((v8f) this.receiver);
                idfVar.getClass();
                ln1.f0(a930.G(idfVar), null, null, new gdf(idfVar, null, jLongValue4, jLongValue3, (byte) 0), 3);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                long jLongValue5 = ((Number) obj).longValue();
                int iIntValue7 = ((Number) obj2).intValue();
                idf idfVar2 = (idf) ((v8f) this.receiver);
                long jC6 = idfVar2.C6();
                zbf zbfVar = zbf.Recommendations;
                gaf gafVar = ((jdf) idfVar2.c.d.b.getValue()).b;
                faf fafVar = gafVar instanceof faf ? (faf) gafVar : null;
                if (fafVar != null) {
                    Iterator it = fafVar.b.a.iterator();
                    while (it.hasNext()) {
                        if (((bcf) it.next()).a() == zbf.Recommendations) {
                            i = i2;
                        } else {
                            i2++;
                        }
                    }
                    i = -1;
                } else {
                    i = -1;
                }
                idfVar2.j.c(new zaf(jC6, new qaf(i, iIntValue7 + 1, jLongValue5, zbfVar)));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((nff) this.receiver).f.a.b(new y9f(String.valueOf(((Number) obj).longValue()), ((Number) obj2).intValue()));
                return Unit.a;
            default:
                Object objB6 = ((vof) this.receiver).B6((cof) obj, (Continuation) obj2);
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                if (objB6 != vo6Var2) {
                    objB6 = Unit.a;
                }
                return objB6 == vo6Var2 ? objB6 : Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jv1(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv1(Object obj) {
        super(2, obj, zb6.class, "onMonthlyStreakTileClick", "onMonthlyStreakTileClick(Lcom/qazaqtour/qazaqtour/util/analytics/AnalyticsEnumerations$StreakTileMonthTypeValues;Z)V", 0);
        this.b = (byte) 14;
    }
}
