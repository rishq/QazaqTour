package defpackage;

import android.graphics.Point;
import android.os.HandlerThread;
import androidx.fragment.app.q;
import com.alltrails.alltrails.ui.content.ListId;
import com.alltrails.alltrails.ui.map.util.mapelementcontrollers.InvalidConfigurationException;
import com.alltrails.alltrails.ui.user.contentlist.UserContentListActivity;
import com.alltrails.alltrails.ui.user.profile.photo.UserProfilePhotoFragment;
import com.alltrails.alltrails.ui.user.stats.v2.UserStatsV2Fragment;
import com.alltrails.cmty.collab.lists.ui.ListLeaveArguments;
import com.alltrails.cmty.collab.lists.ui.a;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.mapbox.geojson.FeatureCollection;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qh10 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qh10(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
        this.j = obj2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                qh10 qh10Var = new qh10(obj2, continuation, (byte) 0);
                qh10Var.i = obj;
                return qh10Var;
            case 1:
                return new qh10((qp10) this.i, (Function1) obj2, continuation, (byte) 1);
            case 2:
                return new qh10((Function1) this.i, (List) obj2, continuation, (byte) 2);
            case 3:
                return new qh10((kp10) this.i, (uo10) obj2, continuation, (byte) 3);
            case 4:
                return new qh10((UserContentListActivity) this.i, (sji) obj2, continuation, (byte) 4);
            case 5:
                return new qh10((Function2) this.i, (nhi) obj2, continuation, (byte) 5);
            case 6:
                qh10 qh10Var2 = new qh10(continuation, obj2, (byte) 6);
                qh10Var2.i = obj;
                return qh10Var2;
            case 7:
                qh10 qh10Var3 = new qh10(continuation, obj2, (byte) 7);
                qh10Var3.i = obj;
                return qh10Var3;
            case 8:
                return new qh10((s6w) this.i, (uhl) obj2, continuation, (byte) 8);
            case 9:
                qh10 qh10Var4 = new qh10(continuation, obj2, (byte) 9);
                qh10Var4.i = obj;
                return qh10Var4;
            case 10:
                return new qh10((th3) this.i, (v820) obj2, continuation, (byte) 10);
            case 11:
                return new qh10((cf20) this.i, (ArrayList) obj2, continuation, (byte) 11);
            case 12:
                return new qh10((gt20) this.i, (List) obj2, continuation, (byte) 12);
            case 13:
                qh10 qh10Var5 = new qh10((rt20) obj2, continuation, HttpConstants.CR);
                qh10Var5.i = (d50) obj;
                return qh10Var5;
            case 14:
                return new qh10((p330) this.i, (k330) obj2, continuation, (byte) 14);
            case 15:
                return new qh10((tg30) this.i, (Point) obj2, continuation, (byte) 15);
            case 16:
                return new qh10((tnt) this.i, (n6t) obj2, continuation, (byte) 16);
            case 17:
                return new qh10((gk30) this.i, (JSONObject) obj2, continuation, (byte) 17);
            default:
                return new qh10((cm30) this.i, (File) obj2, continuation, (byte) 18);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((qh10) create((mg10) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((qh10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((qh10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((qh10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((qh10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((qh10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((qh10) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((qh10) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((qh10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((qh10) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((qh10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((qh10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((qh10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((qh10) create((d50) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((qh10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((qh10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((qh10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((qh10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((qh10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        ListLeaveArguments listLeaveArgumentsA;
        Object value;
        w820 w820VarB6;
        byte b = this.h;
        char c = 1;
        byte b2 = 2;
        byte b3 = 0;
        Continuation continuation = null;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                mg10 mg10Var = (mg10) this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                File file = (File) obj2;
                if (file.exists()) {
                    file.delete();
                }
                return mg10Var;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                tfg<xm10> tfgVar = ((qp10) this.i).b;
                if (tfgVar == null || !tfgVar.isEmpty()) {
                    for (xm10 xm10Var : tfgVar) {
                        xm10Var.getClass();
                        if (xm10Var instanceof um10) {
                        }
                    }
                    ((Function1) obj2).invoke(m8l.a);
                } else {
                    ((Function1) obj2).invoke(m8l.a);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((Function1) this.i).invoke(new so10(CollectionsKt.Q0((List) obj2)));
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                kp10 kp10Var = (kp10) this.i;
                uo10 uo10Var = (uo10) obj2;
                ofy ofyVar = kp10Var.i;
                dl20 dl20Var = kp10Var.c;
                if (uo10Var instanceof ho10) {
                    kp10Var.h.getClass();
                    Unit unit = Unit.a;
                } else if (uo10Var instanceof oo10) {
                    UpsellTrigger upsellTrigger = ((oo10) uo10Var).a;
                    dl20Var.getClass();
                    yo10 yo10Var = new yo10(upsellTrigger);
                    qxa qxaVar = dl20Var.c;
                    if (qxaVar != null) {
                        ((p8b) qxaVar).b(yo10Var);
                    }
                    ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) yo10Var, continuation, (byte) 29), 3);
                    Unit unit2 = Unit.a;
                } else if (uo10Var instanceof no10) {
                    dl20Var.K2(new gc10(((no10) uo10Var).a, b2));
                    Unit unit3 = Unit.a;
                } else if (uo10Var.equals(mo10.a)) {
                    ln1.f0(a930.G(kp10Var), null, null, new fp10(kp10Var, continuation, c == true ? 1 : 0), 3);
                    Unit unit4 = Unit.a;
                } else if (uo10Var instanceof jo10) {
                    List list = ((jo10) uo10Var).a;
                    gjr gjrVar = kp10Var.f;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        int i = ap10.a[((wo10) it.next()).ordinal()];
                        if (i == 1) {
                            tfj.i(ofyVar.a(), "UpsellToolboxViewModel", "Clearing AllTrailsSubscription Cache", null, 12);
                            kp10Var.e.e();
                        } else if (i == 2) {
                            tfj.i(ofyVar.a(), "UpsellToolboxViewModel", "Clearing Plus Promotion Cache", null, 12);
                            gjrVar.a(mnx.INSTANCE);
                        } else {
                            if (i != 3) {
                                k530.a();
                                return null;
                            }
                            tfj.i(ofyVar.a(), "UpsellToolboxViewModel", "Clearing Peak Promotion Cache", null, 12);
                            gjrVar.a(lnx.INSTANCE);
                        }
                    }
                    Unit unit5 = Unit.a;
                } else if (uo10Var instanceof ko10) {
                    UpsellTrigger.Behavioral behavioral = ((ko10) uo10Var).a;
                    tfj.i(ofyVar.a(), "UpsellToolboxViewModel", d6e.B("Clearing ", behavioral.name(), " Cooloff"), null, 12);
                    gn1.V(new cp10(kp10Var, behavioral, null));
                    Unit unit6 = Unit.a;
                } else if (uo10Var instanceof io10) {
                    ln1.f0(a930.G(kp10Var), null, null, new c1w(((io10) uo10Var).a, kp10Var, continuation, (byte) 9), 3);
                    Unit unit7 = Unit.a;
                } else if (uo10Var instanceof ro10) {
                    ln1.f0(a930.G(kp10Var), null, null, new gp10(kp10Var, continuation, b3), 3);
                    Unit unit8 = Unit.a;
                } else if (uo10Var instanceof lo10) {
                    s9 s9Var = kp10Var.g;
                    s9Var.getClass();
                    ws10 ws10Var = s9Var.a.k;
                    ws10Var.getClass();
                    ln1.f0(a930.G(kp10Var), null, null, new qs00(kp10Var, ws10Var, continuation, HttpConstants.CR), 3);
                    Unit unit9 = Unit.a;
                } else if (uo10Var instanceof po10) {
                    m2q m2qVar = kp10Var.n;
                    tfj.i(m2qVar.a.a(), "PersistentAuthBackupOnStartPreference", "Resetting auth backup on startup preference", null, 12);
                    m2qVar.b.setValue(m2qVar, m2q.c[0], Boolean.TRUE);
                    Unit unit10 = Unit.a;
                } else if (uo10Var instanceof to10) {
                    Set set = ((to10) uo10Var).a;
                    e6x e6xVar = kp10Var.t;
                    Set setQ0 = set;
                    if (setQ0.isEmpty()) {
                        setQ0 = CollectionsKt.Q0(mp10.getEntries());
                    }
                    e6xVar.l(setQ0);
                    Unit unit11 = Unit.a;
                } else if (uo10Var instanceof so10) {
                    Set set2 = ((so10) uo10Var).a;
                    e6x e6xVar2 = kp10Var.v;
                    Set setA0 = set2;
                    if (setA0.isEmpty()) {
                        setA0 = w52.a0(new nnx[]{lnx.INSTANCE, mnx.INSTANCE});
                    }
                    e6xVar2.l(setA0);
                    Unit unit12 = Unit.a;
                } else {
                    if (!uo10Var.equals(qo10.a)) {
                        k530.a();
                        return null;
                    }
                    ln1.f0(a930.G(kp10Var), null, null, new fp10(kp10Var, continuation, b3), 3);
                }
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                UserContentListActivity userContentListActivity = (UserContentListActivity) this.i;
                yj yjVar = userContentListActivity.J;
                sji sjiVar = (sji) obj2;
                l220 l220Var = sjiVar.e;
                long j = l220Var != null ? l220Var.a : 0L;
                j220 j220Var = sjiVar.d;
                ListId listId = new ListId(j, j220Var != null ? j220Var.a : 0L);
                fu6 fu6Var = fu6.None;
                ck0 ck0Var = ck0.SavedTab;
                h0t h0tVarA = sjiVar.a();
                if (h0tVarA != null) {
                    long j2 = h0tVarA.a;
                    a aVar = userContentListActivity.F;
                    if (aVar == null) {
                        Intrinsics.l("createLeaveListFromEditDetailsArguments");
                        throw null;
                    }
                    listLeaveArgumentsA = aVar.a(j2);
                } else {
                    listLeaveArgumentsA = ListLeaveArguments.DeleteList.b;
                }
                yjVar.a(new wt6(listId, rt6.b, fu6Var, ck0Var, listLeaveArgumentsA), null);
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((Function2) this.i).invoke((nhi) obj2, new Integer(0));
                return Unit.a;
            case 6:
                Object obj3 = this.i;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (((r420) obj3) != null) {
                    ((UserProfilePhotoFragment) obj2).b();
                    return Unit.a;
                }
                k530.a();
                return null;
            case 7:
                Object obj4 = this.i;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((b8q) obj2).b.y((p0p) obj4);
                return Unit.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((uhl) obj2).setValue(Boolean.valueOf(((s6w) this.i).f() == f7w.Expanded));
                return Unit.a;
            case 9:
                UserStatsV2Fragment userStatsV2Fragment = (UserStatsV2Fragment) obj2;
                Object obj5 = this.i;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                k820 k820Var = (k820) obj5;
                if (k820Var != null) {
                    if (k820Var instanceof h820) {
                        q activity = userStatsV2Fragment.getActivity();
                        if (activity != null) {
                            activity.finish();
                        }
                    } else if (k820Var instanceof i820) {
                        q qVarRequireActivity = userStatsV2Fragment.requireActivity();
                        qVarRequireActivity.getClass();
                        gn.d(qVarRequireActivity);
                    } else if (k820Var instanceof j820) {
                        ln1.f0(nn1.H(userStatsV2Fragment), null, null, new z720(userStatsV2Fragment, ((j820) k820Var).a, null), 3);
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (((th3) this.i).a() == pi3.Hidden) {
                    v820 v820Var = (v820) obj2;
                    v820Var.getClass();
                    b6x b6xVar = v820Var.c;
                    b6xVar.getClass();
                    e6x e6xVar3 = b6xVar.c;
                    do {
                        value = e6xVar3.getValue();
                        ((w820) b6xVar.U4()).getClass();
                        kmu kmuVar = v820Var.e;
                        w820VarB6 = v820Var.U4();
                        kmuVar.getClass();
                        w820VarB6.getClass();
                    } while (!e6xVar3.k(value, w820.c(w820VarB6, null, null, null, null, false, 0, null, null, null, null, 959)));
                }
                return Unit.a;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                df20 df20Var = ((cf20) this.i).i;
                ArrayList arrayList = (ArrayList) obj2;
                if (df20Var.c == null) {
                    throw new InvalidConfigurationException("Missing data source {this.mapType.dataSourceId(DataSource.Polyline)}");
                }
                FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(new ArrayList(arrayList));
                wje wjeVar = df20Var.c;
                if (wjeVar != null) {
                    featureCollectionFromFeatures.getClass();
                    HandlerThread handlerThread = wje.j;
                    wjeVar.g(featureCollectionFromFeatures, "");
                }
                wje wjeVar2 = df20Var.d;
                if (wjeVar2 != null) {
                    featureCollectionFromFeatures.getClass();
                    HandlerThread handlerThread2 = wje.j;
                    wjeVar2.g(featureCollectionFromFeatures, "");
                }
                return Unit.a;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                gt20 gt20Var = (gt20) this.i;
                boolean z = !gt20Var.f.isConnected();
                List list2 = (List) obj2;
                y.e("WaypointListViewModel", "Fetched waypoints: " + list2.size());
                gt20Var.c.I4(new e43((Object) gt20Var, (Object) list2, z, (byte) 14));
                e6x e6xVar4 = gt20Var.g;
                Set setKeySet = gt20Var.U4().b.keySet();
                setKeySet.getClass();
                e6xVar4.l(CollectionsKt.M0(setKeySet));
                return Unit.a;
            case 13:
                d50 d50Var = (d50) this.i;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (d50Var == null) {
                    ((rt20) obj2).c.m(null, bu20.a);
                }
                return Unit.a;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                p330 p330Var = (p330) this.i;
                k330 k330Var = (k330) obj2;
                p330Var.getClass();
                if (!Intrinsics.f(p330Var.g, k330Var)) {
                    p330Var.g = k330Var;
                    long j3 = p330Var.i + 1;
                    p330Var.i = j3;
                    y1x y1xVar = p330Var.h;
                    if (y1xVar != null) {
                        y1xVar.a(null);
                    }
                    p330Var.h = ln1.f0(a930.G(p330Var), p330Var.d, null, new z720(p330Var, k330Var, j3, null), 2);
                }
                return Unit.a;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                tg30.x((tg30) this.i, (Point) obj2, 2);
                return Unit.a;
            case 16:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return FirebasePerfOkHttpClient.execute(((OkHttpClient) ((tnt) this.i).d).newCall((n6t) obj2));
            case 17:
                JSONObject jSONObject = (JSONObject) obj2;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                gk30 gk30Var = (gk30) this.i;
                File fileP = gk30Var.p();
                if (fileP == null) {
                    si30 si30Var = si30.a;
                    si30.c("[WireframeRecorder] Cannot save replay wireframe - session directory unavailable", ezw.ERROR, 0, 4);
                    return Unit.a;
                }
                try {
                    int andIncrement = gk30Var.h.getAndIncrement();
                    File file2 = new File(fileP, jSONObject.optLong("timestamp", System.currentTimeMillis()) + "_" + andIncrement + ".json");
                    String string = jSONObject.toString();
                    string.getClass();
                    zxc.d(file2, string);
                    break;
                } catch (Exception e) {
                    si30 si30Var2 = si30.a;
                    si30.c(rr4.l("[WireframeRecorder] Failed to save replay wireframe: ", e.getMessage()), ezw.ERROR, 0, 4);
                }
                return Unit.a;
            default:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                cm30 cm30Var = cm30.c;
                ((cm30) this.i).a((File) obj2, "");
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qh10(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qh10(Continuation continuation, Object obj, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }
}
