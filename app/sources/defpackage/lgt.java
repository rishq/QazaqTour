package defpackage;

import com.qazaqtour.qazaqtour.ui.saved.SavedActivity;
import com.qazaqtour.review.flow.ui.ReviewFlowConfig;
import com.google.android.filament.Engine;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lgt implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lgt(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        lr10 lr10Var;
        nsw nswVar;
        byte b = this.b;
        byte b2 = 0;
        byte b3 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                mgt mgtVar = (mgt) obj3;
                Collection collection = (Collection) obj2;
                List list = (List) obj;
                mgtVar.f = list;
                list.getClass();
                e6x e6xVar = mgtVar.g;
                List<ggz> list2 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                for (ggz ggzVar : list2) {
                    ggzVar.getClass();
                    String uid = ggzVar.getUid();
                    uid.getClass();
                    String name = ggzVar.getName();
                    name.getClass();
                    arrayList.add(new v0g(uid, name, collection != null ? collection.contains(ggzVar.getUid()) : false));
                }
                e6xVar.m(null, arrayList);
                return Unit.a;
            case 1:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ((dht) obj3).b.D(ofuVar, (ArrayList) obj2);
                return Unit.a;
            case 2:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ((nht) obj3).b.D(ofuVar2, (ArrayList) obj2);
                return Unit.a;
            case 3:
                ofu ofuVar3 = (ofu) obj;
                ofuVar3.getClass();
                ((nht) obj3).c.G(ofuVar3, (List) obj2);
                return Unit.a;
            case 4:
                nrt nrtVar = (nrt) obj3;
                uhl uhlVar = (uhl) obj2;
                if (Intrinsics.f((Boolean) obj, Boolean.TRUE)) {
                    nrtVar.F6(eft.a);
                    nrtVar.c.I4(new frt(nrtVar, b3));
                }
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 5:
                ((rkt) obj).getClass();
                ((nrt) obj3).B6(true, ((ReviewFlowConfig) obj2).i);
                return Unit.a;
            case 6:
                hnt hntVar = (hnt) obj3;
                xr10 xr10Var = (xr10) obj2;
                ((jnt) obj).getClass();
                vs5 vs5Var = hntVar.e;
                jnt jntVarC6 = hntVar.U4();
                vs5Var.getClass();
                jntVarC6.getClass();
                xr10Var.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = jntVarC6.b.entrySet().iterator();
                while (it.hasNext()) {
                    emt emtVar = (emt) ((Map.Entry) it.next()).getValue();
                    uz5 uz5Var = (uz5) xr10Var.get(Long.valueOf(emtVar.a.c));
                    if (uz5Var != null) {
                        Object domain$default = s06.toDomain$default(uz5Var, null, 1, null);
                        ect ectVar = gct.c;
                        if (domain$default instanceof fct) {
                            domain$default = null;
                        }
                        lr10Var = (lr10) domain$default;
                    } else {
                        lr10Var = null;
                    }
                    linkedHashMap.put(Long.valueOf(emtVar.a.a), emt.a(emtVar, new ert(lr10Var, false), null, 524283));
                }
                return new jnt(linkedHashMap);
            case 7:
                ofu ofuVar4 = (ofu) obj;
                ofuVar4.getClass();
                ((rnt) obj3).b.D(ofuVar4, (ArrayList) obj2);
                return Unit.a;
            case 8:
                ofu ofuVar5 = (ofu) obj;
                ofuVar5.getClass();
                ((vnt) obj3).b.D(ofuVar5, (ArrayList) obj2);
                return Unit.a;
            case 9:
                ofu ofuVar6 = (ofu) obj;
                ofuVar6.getClass();
                ((vnt) obj3).c.G(ofuVar6, (List) obj2);
                return Unit.a;
            case 10:
                ofu ofuVar7 = (ofu) obj;
                ofuVar7.getClass();
                ((ynt) obj3).b.D(ofuVar7, (ArrayList) obj2);
                return Unit.a;
            case 11:
                ofu ofuVar8 = (ofu) obj;
                ofuVar8.getClass();
                ((ynt) obj3).c.G(ofuVar8, (List) obj2);
                return Unit.a;
            case 12:
                ofu ofuVar9 = (ofu) obj;
                ofuVar9.getClass();
                ((eot) obj3).b.D(ofuVar9, (ArrayList) obj2);
                return Unit.a;
            case 13:
                ofu ofuVar10 = (ofu) obj;
                ofuVar10.getClass();
                return Long.valueOf(((gqt) obj3).b.G(ofuVar10, (hqt) obj2));
            case 14:
                Throwable th = (Throwable) obj;
                th.getClass();
                ((kqt) obj3).r = false;
                kvw kvwVar = ((lvw) obj2).d;
                mqt.g.getClass();
                tfj.k(kvwVar, lqt.b, "Error retrieving reviews", th, null, null, 24);
                return whn.b;
            case 15:
                kqt kqtVar = (kqt) obj3;
                ihn ihnVar = (ihn) obj2;
                lvw lvwVar = (lvw) obj;
                lvwVar.getClass();
                kvw kvwVar2 = lvwVar.d;
                mqt.g.getClass();
                tfj.i(kvwVar2, lqt.b, "performSyncObservable", null, 12);
                kqtVar.v();
                long jP = kqtVar.l.k.p();
                z5e z5eVar = new z5e((Object) kqtVar, (Object) lvwVar, jP, (byte) 7);
                vnh vnhVar = new vnh(new sni(), new b7s(new jqt(kqtVar, lvwVar, ihnVar, b2), (byte) 14), new jck(kqtVar, lvwVar, ihnVar, jP, (byte) 1));
                try {
                    ihn ihnVar2 = new ihn(vnhVar);
                    vnhVar.c(ihnVar2);
                    try {
                        z5eVar.f(ihnVar2);
                        break;
                    } catch (Throwable th2) {
                        hvo.K(th2);
                        ihnVar2.b(th2);
                        break;
                    }
                    return Unit.a;
                } catch (NullPointerException e) {
                    throw e;
                } catch (Throwable th3) {
                    hvo.K(th3);
                    eo1.E(th3);
                    NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                    nullPointerException.initCause(th3);
                    throw nullPointerException;
                }
            case 16:
                nrt nrtVar2 = (nrt) obj3;
                oit oitVar = (oit) obj2;
                ((prt) obj).getClass();
                cv5 cv5Var = nrtVar2.d;
                prt prtVarE6 = nrtVar2.U4();
                cv5Var.getClass();
                prtVarE6.getClass();
                return prt.c(prtVarE6, null, null, rc0.a(prtVarE6.e, null, 0, null, null, null, oitVar.i, oitVar.e, oitVar.k, oitVar.c, oitVar.p, oitVar.b(), oitVar.d, oitVar.f, oitVar.g, 98367), null, null, null, null, null, null, null, false, 32751);
            case 17:
                ((lf7) obj3).O3(((pxt) ((qxt) obj2)).a, ((Boolean) obj).booleanValue());
                return Unit.a;
            case 18:
                als alsVar = (als) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                List list3 = (List) obj;
                list3.getClass();
                n3l n3lVar = (n3l) list3.get(0);
                double d = n3lVar.a;
                double d2 = ((n3l) list3.get(1)).a - n3lVar.a;
                if (d2 > 0.0d) {
                    alsVar.b += d2;
                }
                return Boolean.valueOf(arrayList2.add(Double.valueOf(alsVar.b)));
            case 19:
                i4u i4uVar = (i4u) obj3;
                d3u d3uVar = (d3u) obj2;
                laz lazVar = (laz) obj;
                lazVar.getClass();
                kvw kvwVar3 = lazVar.d;
                mr4 mr4Var = i4uVar.m;
                if (mr4Var != null) {
                    y1x y1xVar = i4uVar.n;
                    Continuation continuation = null;
                    if (y1xVar != null) {
                        y1xVar.a(null);
                    }
                    i4uVar.j.m(null, new w3u(d3uVar));
                    i4uVar.n = ln1.f0(mr4Var, i4uVar.i, null, new djq((Object) kvwVar3, (Object) d3uVar, (Object) i4uVar, continuation, (byte) 11), 2);
                }
                return Unit.a;
            case 20:
                ((Boolean) obj).booleanValue();
                ((Function1) obj3).invoke(((bbu) obj2).a);
                return Unit.a;
            case 21:
                SavedActivity savedActivity = (SavedActivity) obj3;
                sgm sgmVar = (sgm) obj2;
                b40 b40Var = (b40) obj;
                int i = SavedActivity.y1;
                b40Var.getClass();
                s9 s9Var = savedActivity.s;
                if (s9Var == null) {
                    Intrinsics.l("withCurrentUser");
                    throw null;
                }
                ws10 ws10Var = s9Var.a.k;
                int i2 = SavedActivity.y1;
                ws10Var.getClass();
                wq10 user = b40Var.getUser();
                if (ws10Var.r(user != null ? user.getRemoteId() : 0L)) {
                    savedActivity.J().b(new w(HttpConstants.CR));
                } else {
                    savedActivity.J().b(new n8y((byte) 1));
                }
                Unit unit = Unit.a;
                if (x2j.d0(Long.valueOf(b40Var.getLocalId()))) {
                    r7s r7sVar = savedActivity.L;
                    if (r7sVar != null) {
                        return s7s.b(r7sVar, b40Var.getLocalId(), sgmVar, 2);
                    }
                    Intrinsics.l("recorderContentManager");
                    throw null;
                }
                if (!x2j.d0(Long.valueOf(b40Var.getRemoteId()))) {
                    y.c("SavedActivity", "Map has no local or remote id. Cannot follow.", true);
                    return ddw.f(Boolean.FALSE);
                }
                r7s r7sVar2 = savedActivity.L;
                if (r7sVar2 == null) {
                    Intrinsics.l("recorderContentManager");
                    throw null;
                }
                long remoteId = b40Var.getRemoteId();
                sgmVar.getClass();
                return oo3.S(h.b, new ji1((Object) r7sVar2, remoteId, (Object) sgmVar, (Continuation) null, (byte) 19));
            case 22:
                tfg tfgVar = (tfg) obj3;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                m0i.e(m0iVar, "start", null, u84.h, 2);
                m0i.g(m0iVar, tfgVar.b.size(), new wl(tfgVar, (byte) 9), new gh5(true, -715591620, new fr(tfgVar, (cku) obj2, (byte) 19)), 4);
                return Unit.a;
            case 23:
                mnu mnuVar = (mnu) obj3;
                ((nnu) obj).getClass();
                onu onuVar = mnuVar.g;
                nnu nnuVarB6 = mnuVar.U4();
                onuVar.getClass();
                nnuVarB6.getClass();
                return nnu.c(nnuVarB6, umu.a(nnuVarB6.b, (String) obj2, false, null, false, 62), null, null, null, 30);
            case 24:
                imi imiVar = (imi) obj3;
                to6 to6Var = (to6) obj2;
                long j = ((v30) obj).a;
                imiVar.getClass();
                to6Var.getClass();
                ofy ofyVar = imiVar.g.b;
                caz cazVar = jli.c;
                ofyVar.f(cazVar);
                try {
                    new laz(ofyVar, cazVar).a(new tz0(new fhu(ae0.RecentlyViewedCard, null, null, ol0.Trail, null, null, kl0.SavedTab, Long.valueOf(j), 622)));
                    ofyVar.c(cazVar);
                    imiVar.i.b(j, x120.Trail, to6Var);
                    return Unit.a;
                } catch (Exception e2) {
                    ofyVar.e(cazVar);
                    throw e2;
                }
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                imi imiVar2 = (imi) obj3;
                uhl uhlVar2 = (uhl) obj2;
                vli vliVar = (vli) obj;
                vliVar.getClass();
                imiVar2.getClass();
                e6x e6xVar2 = imiVar2.l;
                int i3 = nqi.b[vliVar.ordinal()];
                if (i3 == 1) {
                    nswVar = nsw.UpdatedAt;
                } else {
                    if (i3 != 2) {
                        k530.a();
                        return null;
                    }
                    nswVar = nsw.Name;
                }
                e6xVar2.l(nswVar);
                uhlVar2.setValue(Boolean.FALSE);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                tsu tsuVar = (tsu) obj;
                tsuVar.getClass();
                usu usuVar = ((jru) obj3).c;
                return tsu.c(tsuVar, null, null, null, null, false, (dru) obj2, 31);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                m0i m0iVar2 = (m0i) obj;
                m0iVar2.getClass();
                m0i.e(m0iVar2, null, null, new gh5(true, 847727432, new xun((ssu) obj3, (pqu) obj2, (byte) 21)), 3);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((nqw) ((eil) obj3).a).setValue(new rza((f5d) obj2, (g430) obj));
                return Unit.a;
            default:
                ((gj9) obj).getClass();
                return new wx2((Engine) obj3, (wlk) obj2, (byte) 20);
        }
    }
}
