package defpackage;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import ch.qos.logback.core.joran.action.Action;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.alltrails.ui.content.ListId;
import com.alltrails.alltrails.ui.map.MapPageContext;
import com.alltrails.alltrails.ui.navigator.listdetails.ListDetailsFragment;
import com.alltrails.alltrails.ui.navigator.listselection.ListSelectionFragment;
import com.alltrails.model.MapIdentifier;
import com.alltrails.model.rpc.response.UserListCollectionResponse;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsStates;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nwh implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nwh(wni wniVar, lvw lvwVar, String str) {
        this.b = (byte) 12;
        this.c = lvwVar;
        this.d = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v0, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v8 */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        String strL;
        long jHashCode;
        int iHashCode;
        byte b = this.b;
        he5 he5Var = he5.b;
        byte b2 = 9;
        byte b3 = 2;
        ?? r14 = 0;
        byte b4 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                lwh lwhVar = (lwh) obj3;
                kwh kwhVar = (kwh) obj2;
                int iIntValue = ((Integer) obj).intValue();
                uwh uwhVar = (uwh) lwhVar.f;
                int i2 = uwhVar.i;
                int iE = uwhVar.e(iIntValue);
                return kwhVar.V1(iIntValue, 0, iE, lwhVar.a(0, iE), kwhVar.f);
            case 1:
                return new q1i((iju) obj3, (Map) obj, (eju) obj2);
            case 2:
                l8i l8iVar = (l8i) obj3;
                ((gj9) obj).getClass();
                cxd cxdVar = new cxd((Function2) obj2, b4);
                l8iVar.getLifecycle().a(cxdVar);
                return new wx2(l8iVar, cxdVar, b2);
            case 3:
                jdq jdqVar = (jdq) obj2;
                idq idqVar = (idq) obj;
                idqVar.getClass();
                int iG = b96.g(((b96) obj3).a) - jdqVar.c;
                if (iG < 0) {
                    iG = 0;
                }
                idqVar.h(jdqVar, 0, iG, 0.0f);
                return Unit.a;
            case 4:
                idq idqVar2 = (idq) obj;
                ?? J0 = bb20.j0((List) obj3, (Function0) ((gk7) obj2).b);
                if (J0 != 0) {
                    int size = J0.size();
                    while (r14 < size) {
                        Pair pair = (Pair) J0.get(r14);
                        jdq jdqVar2 = (jdq) pair.b;
                        Function0 function0 = (Function0) pair.c;
                        idq.n(idqVar2, jdqVar2, function0 != null ? ((mug) function0.invoke()).a : 0L);
                        r14++;
                    }
                }
                return Unit.a;
            case 5:
                ListDetailsFragment listDetailsFragment = (ListDetailsFragment) obj3;
                ln1.f0(vbh.B(listDetailsFragment.getLifecycle()), null, null, new z1c(obj2, (Object) listDetailsFragment, obj, (Continuation) null, (byte) 26), 3);
                return Unit.a;
            case 6:
                ComponentCallbacks2 componentCallbacks2 = (Activity) obj2;
                b40 b40VarO = ((xji) obj3).O(((Long) obj).longValue());
                if (b40VarO != null) {
                    ahb ahbVar = componentCallbacks2 instanceof ahb ? (ahb) componentCallbacks2 : null;
                    if (ahbVar != null) {
                        ahbVar.g(new MapIdentifier(Long.valueOf(b40VarO.getRemoteId()), Long.valueOf(b40VarO.getLocalId()), null, null, 8, null));
                    }
                }
                return Unit.a;
            case 7:
                ((xji) obj3).d5(((Long) obj).longValue(), (to6) obj2);
                return Unit.a;
            case 8:
                imi imiVar = (imi) obj3;
                Function0 function1 = (Function0) obj2;
                sli sliVar = (sli) obj;
                sliVar.getClass();
                imiVar.getClass();
                new nwh(sliVar, imiVar, b2).invoke(imiVar.d.a.k);
                if (sliVar instanceof nli) {
                    function1.invoke();
                }
                return Unit.a;
            case 9:
                sli sliVar2 = (sli) obj3;
                imi imiVar2 = (imi) obj2;
                ws10 ws10Var = (ws10) obj;
                ws10Var.getClass();
                if (sliVar2 instanceof rli) {
                    Object value = imiVar2.m.getValue();
                    mmi mmiVar = value instanceof mmi ? (mmi) value : null;
                    Integer numValueOf = mmiVar != null ? Integer.valueOf(mmiVar.a.b.indexOf(sliVar2)) : null;
                    jli jliVar = imiVar2.g;
                    rli rliVar = (rli) sliVar2;
                    String strValueOf = String.valueOf(rliVar.e);
                    jliVar.getClass();
                    strValueOf.getClass();
                    ofy ofyVar = jliVar.b;
                    caz cazVar = jli.c;
                    ofyVar.f(cazVar);
                    try {
                        new laz(ofyVar, cazVar).a(new tz0(new wei(numValueOf != null ? Long.valueOf(numValueOf.intValue()) : null, strValueOf)));
                        ofyVar.c(cazVar);
                        ((imu) imiVar2.f).d(rliVar.h, ws10Var.p(), rliVar.e, rliVar.f);
                    } catch (Exception e) {
                        ofyVar.e(cazVar);
                        throw e;
                    }
                } else if (sliVar2 instanceof kli) {
                    ((imu) imiVar2.f).b(ws10Var.p(), true);
                } else if (sliVar2 instanceof mli) {
                    ofy ofyVar2 = imiVar2.g.b;
                    caz cazVar2 = jli.c;
                    ofyVar2.f(cazVar2);
                    try {
                        new laz(ofyVar2, cazVar2).a(new tz0(new w((byte) 12)));
                        ofyVar2.c(cazVar2);
                        ((imu) imiVar2.f).c();
                    } catch (Exception e2) {
                        ofyVar2.e(cazVar2);
                        throw e2;
                    }
                } else if (sliVar2 instanceof nli) {
                    jli jliVar2 = imiVar2.g;
                    nli nliVar = (nli) sliVar2;
                    tfg tfgVar = nliVar.d;
                    List list = tfgVar.b;
                    int size2 = list.size();
                    ofy ofyVar3 = jliVar2.b;
                    caz cazVar3 = jli.c;
                    ofyVar3.f(cazVar3);
                    try {
                        laz lazVar = new laz(ofyVar3, cazVar3);
                        Long lValueOf = Long.valueOf(size2);
                        wd0 wd0Var = wd0.Saved;
                        lazVar.a(new tz0(new s4s(lValueOf, wd0Var)));
                        ofyVar3.c(cazVar3);
                        jli jliVar3 = imiVar2.g;
                        int size3 = list.size();
                        ofy ofyVar4 = jliVar3.b;
                        ofyVar4.f(cazVar3);
                        try {
                            new laz(ofyVar4, cazVar3).a(new tz0(new u4s(Long.valueOf(size3), wd0Var)));
                            ofyVar4.c(cazVar3);
                            e6x e6xVar = imiVar2.o;
                            b5s b5sVar = new b5s(tfgVar, nliVar.a);
                            e6xVar.getClass();
                            e6xVar.m(null, b5sVar);
                        } catch (Exception e3) {
                            ofyVar4.e(cazVar3);
                            throw e3;
                        }
                    } catch (Exception e4) {
                        ofyVar3.e(cazVar3);
                        throw e4;
                    }
                } else if (sliVar2 instanceof lli) {
                    lli lliVar = (lli) sliVar2;
                    h5s h5sVar = lliVar.f;
                    String str = h5sVar != null ? h5sVar.e : null;
                    Long l = h5sVar != null ? h5sVar.f : null;
                    String str2 = h5sVar != null ? h5sVar.d : null;
                    if (str != null && l != null && str2 != null) {
                        long jLongValue = l.longValue();
                        jli jliVar4 = imiVar2.g;
                        int i3 = (int) jLongValue;
                        jliVar4.getClass();
                        ofy ofyVar5 = jliVar4.b;
                        caz cazVar4 = jli.c;
                        ofyVar5.f(cazVar4);
                        try {
                            new laz(ofyVar5, cazVar4).a(new tz0(new zrg(Long.valueOf(i3), str2, ae0.SavedTabListsView, str)));
                            ofyVar5.c(cazVar4);
                        } catch (Exception e5) {
                            ofyVar5.e(cazVar4);
                            throw e5;
                        }
                    }
                    hmu hmuVar = imiVar2.f;
                    yku ykuVar = lliVar.e;
                    imu imuVar = (imu) hmuVar;
                    imuVar.getClass();
                    snu snuVar = ykuVar.a;
                    if (snuVar.equals(pnu.a)) {
                        v2y v2yVar = gn.a;
                        gn.e(imuVar.a, bi6.ListsUi, ykuVar.b, bpg.Saved, false);
                    } else if (!snuVar.equals(qnu.a) && !snuVar.equals(rnu.a)) {
                        k530.a();
                        return null;
                    }
                    break;
                } else if (sliVar2.equals(pli.a)) {
                    imiVar2.D6();
                } else if (!sliVar2.equals(oli.a)) {
                    k530.a();
                    return null;
                }
                return Unit.a;
            case 10:
                n35 n35Var = (n35) obj3;
                eni eniVar = (eni) obj2;
                ini iniVar = (ini) obj;
                iniVar.getClass();
                List<xc> list2 = iniVar.a;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                for (xc xcVar : list2) {
                    ListSelectionFragment listSelectionFragment = (ListSelectionFragment) n35Var.d;
                    xfi xfiVar = new xfi((Object) eniVar, (Object) xcVar, (byte) 4);
                    Context context = (Context) n35Var.b;
                    long j = n35Var.c;
                    lxm lxmVar = (lxm) n35Var.e;
                    xcVar.getClass();
                    ngv ngvVar = xcVar.c;
                    context.getClass();
                    lxmVar.getClass();
                    boolean z = ngvVar instanceof kgv;
                    if (z) {
                        i = R.drawable.ic_heart_with_background_gray;
                    } else {
                        if (!(ngvVar instanceof lgv)) {
                            if (ngvVar instanceof mgv) {
                                i = R.drawable.ic_map_with_background_gray;
                            } else {
                                k530.a();
                            }
                            return null;
                        }
                        i = R.drawable.ic_list_with_background_gray;
                    }
                    int i4 = i;
                    boolean z2 = ngvVar instanceof lgv;
                    int iC = doy.c(!z2);
                    if (z2) {
                        strL = hj30.L(context, ((lgv) ngvVar).b, j);
                    } else {
                        if (!z) {
                            if (ngvVar instanceof mgv) {
                                strL = "";
                            } else {
                                k530.a();
                            }
                            return null;
                        }
                        strL = hj30.L(context, 1000L, j);
                    }
                    rei reiVar = new rei(xcVar.a, xcVar.b, a.c(strL), doy.c(z2), i4, iC, null, false, false, null, 0, lxmVar, 7616);
                    if (z) {
                        iHashCode = new ListId(0L, 1000L).hashCode();
                    } else {
                        if (z2) {
                            lgv lgvVar = (lgv) ngvVar;
                            iHashCode = new ListId(lgvVar.c, lgvVar.b).hashCode();
                        } else {
                            if (!(ngvVar instanceof mgv)) {
                                k530.a();
                                return null;
                            }
                            jHashCode = new ListId(0L, 0L).hashCode();
                        }
                        arrayList.add(new oei(listSelectionFragment, xfiVar, null, null, reiVar, jHashCode, null, 204));
                    }
                    jHashCode = iHashCode;
                    arrayList.add(new oei(listSelectionFragment, xfiVar, null, null, reiVar, jHashCode, null, 204));
                }
                return arrayList;
            case 11:
                wni wniVar = (wni) obj3;
                Throwable th = (Throwable) obj;
                wniVar.u = false;
                kvw kvwVar = ((lvw) obj2).d;
                yni.b.getClass();
                tfj.k(kvwVar, xni.b, "Error retrieving lists", th, null, null, 24);
                if (th != null) {
                    wniVar.C(th);
                }
                return whn.b;
            case 12:
                String str3 = (String) obj2;
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                kvw kvwVar2 = ((lvw) obj3).d;
                eqi.c.getClass();
                kvwVar2.e(dqi.b, "", th2, d6e.w("flexiblePrivacy", str3 != null ? str3 : ""), luv.b(pfj.a));
                return Unit.a;
            case 13:
                jpi jpiVar = (jpi) obj3;
                y60 y60Var = (y60) obj2;
                lvp lvpVar = (lvp) obj;
                lvpVar.getClass();
                r020 r020Var = (r020) yg8.i0(lvpVar);
                if (r020Var != null) {
                    return new de5(new toi(jpiVar, r020Var.getId(), b3), (byte) 1);
                }
                long j2 = y60Var.b;
                long j3 = y60Var.a;
                StringBuilder sbP = fbu.p(j2, "List item to mark for deletion not found: trail remoteId ", " localId ");
                sbP.append(j3);
                y.a("ListWorker", sbP.toString());
                return he5Var;
            case 14:
                jpi jpiVar2 = (jpi) obj3;
                MapIdentifier mapIdentifier = (MapIdentifier) obj2;
                lvp lvpVar2 = (lvp) obj;
                lvpVar2.getClass();
                r020 r020Var2 = (r020) yg8.i0(lvpVar2);
                if (r020Var2 != null) {
                    return new de5(new toi(jpiVar2, r020Var2.getId(), b3), (byte) 1);
                }
                y.a("ListWorker", "List item to mark for deletion not found: map remoteId " + mapIdentifier.getMapRemoteId() + " localId " + mapIdentifier.getMapLocalId());
                return he5Var;
            case 15:
                jpi jpiVar3 = (jpi) obj3;
                qew qewVar = (qew) obj2;
                List<fy10> list3 = (List) obj;
                list3.getClass();
                ArrayList arrayList2 = new ArrayList();
                for (fy10 fy10Var : list3) {
                    long localId = fy10Var.getLocalId();
                    jpiVar3.getClass();
                    List list4 = (List) new vf3(new n63(jpiVar3, localId, b4), b3).d();
                    h220 h220Var = new h220(fy10Var);
                    h220Var.b = list4;
                    arrayList2.add(h220Var);
                }
                qewVar.b(arrayList2);
                return Unit.a;
            case 16:
                jpi jpiVar4 = (jpi) obj3;
                ihn ihnVar = (ihn) obj2;
                UserListCollectionResponse userListCollectionResponse = (UserListCollectionResponse) obj;
                if (userListCollectionResponse != UserListCollectionResponse.NONE) {
                    List list5 = (List) new qin(qgn.t(userListCollectionResponse.getUserLists()), new qni(new y5i((byte) 14), b2), (byte) 0).I().d();
                    list5.getClass();
                    jpiVar4.getClass();
                    q0b q0bVar = jpiVar4.z;
                    new vf3(new tr8(list5, (boolean) r14, jpiVar4, new IAllTrailsService.IdArrayRequest((List<Long>) list5)), b3).E(q0bVar).E(q0bVar).b(new vnh(new moi(new pni(ihnVar, b4), r14), new moi(new pni(ihnVar, b3), b4), new noi(ihnVar, (byte) 0)));
                } else {
                    ihnVar.a();
                }
                return Unit.a;
            case 17:
                return l3j.J((mgl) obj3, new nwh(obj2, obj, (byte) 18));
            case 18:
                return ((Function2) obj3).invoke(obj2, obj);
            case 19:
                kvw kvwVar3 = ((laz) obj2).d;
                zwi.d.getClass();
                String str4 = s2l.m;
                tfj.b(kvwVar3, "NoFile-LiveShareSyncTask", "performSyncObservable", null, 12);
                ((wwi) obj3).v();
                return Unit.a;
            case 20:
                ((daj) obj3).m.g((caj) obj2);
                return Unit.a;
            case 21:
                tfj.c(((ofy) obj3).a(), "LocationObservableUseCase", d6e.B("Location observable - ", (String) obj2, ": Subscribed"), null, 12);
                return Unit.a;
            case 22:
                LocationRequest locationRequest = (LocationRequest) obj2;
                LocationSettingsStates locationSettingsStates = ((hbj) obj).a.c;
                tfj.b(((lj4) obj3).a.a(), "LogLocationSettingsUseCase", "Location settings for " + locationRequest + " -> locationUsable=" + (locationSettingsStates != null ? Boolean.valueOf(locationSettingsStates.b || locationSettingsStates.c) : null) + ", gpsUsable=" + (locationSettingsStates != null ? Boolean.valueOf(locationSettingsStates.b) : null) + ", networkLocationUsable=" + (locationSettingsStates != null ? Boolean.valueOf(locationSettingsStates.c) : null), null, 12);
                return Unit.a;
            case 23:
                List list6 = (List) obj3;
                pfy pfyVar = (pfy) obj;
                pfyVar.getClass();
                return new owu((String) list6.get(0), (String) list6.get(1), pfyVar, (ajv) obj2);
            case 24:
                q9d q9dVar = (q9d) obj3;
                ((fkw) obj).getClass();
                Set set = (Set) ((uhl) obj2).getValue();
                if (set != null && (!set.isEmpty())) {
                    q9dVar.getClass();
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((b40) obj).getClass();
                ((smk) obj3).b(new fdk((b40) obj2));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                rn4 rn4Var = (rn4) obj;
                rn4Var.getClass();
                rn4.a(rn4Var, Action.KEY_ATTRIBUTE, ((egh) obj3).getDescriptor());
                rn4.a(rn4Var, "value", ((egh) obj2).getDescriptor());
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                g4k g4kVar = (g4k) obj3;
                alo aloVar = (alo) obj;
                aloVar.getClass();
                xcj xcjVar = g4kVar.z;
                qlo overlayType = ((w23) obj2).getOverlayType();
                MapPageContext mapPageContext = g4kVar.d.i;
                xcjVar.getClass();
                overlayType.getClass();
                mapPageContext.getClass();
                xcjVar.a.b(new g7k(xcj.a(aloVar), xcj.d(mapPageContext), xcj.e(overlayType), xcj.g(aloVar), xcj.h(aloVar)));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                g4k g4kVar2 = (g4k) obj3;
                String str5 = (String) obj2;
                ((h4k) obj).getClass();
                j4k j4kVar = g4kVar2.e;
                h4k h4kVarF6 = g4kVar2.U4();
                j4kVar.getClass();
                h4kVarF6.getClass();
                str5.getClass();
                tfg tfgVar2 = h4kVarF6.b;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, tfgVar2));
                for (b3k b3kVarA : tfgVar2.b) {
                    if (b3kVarA.a == n5y.BaseMap) {
                        yfg yfgVar = b3kVarA.i;
                        ArrayList arrayList4 = new ArrayList(yfgVar.b.size());
                        for (Map.Entry entry : yfgVar.b.entrySet()) {
                            r2k r2kVar = (r2k) entry.getKey();
                            ith ithVar = (ith) entry.getValue();
                            arrayList4.add(((r2kVar instanceof z33) && Intrinsics.f(((z33) r2kVar).c, str5)) ? new Pair(r2kVar, ithVar.p()) : new Pair(r2kVar, j4kVar.a(ithVar)));
                        }
                        Map mapL = sjk.l(arrayList4);
                        mapL.getClass();
                        b3kVarA = b3k.a(b3kVarA, new yfg(mapL));
                    }
                    arrayList3.add(b3kVarA);
                }
                return h4k.d(h4kVarF6, isg.c0(arrayList3), 0, false, false, null, null, null, null, null, false, null, null, false, null, 65534);
            default:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ((w5k) obj3).c.G(ofuVar, (List) obj2);
                return Unit.a;
        }
    }

    public /* synthetic */ nwh(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
