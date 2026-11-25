package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import com.qazaqtour.qazaqtour.ui.map.layermenu.MapLayerMenuSheetFragment;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import com.qazaqtour.growth.plus.upsell.ui.modular.ModularUpsellFragment;
import com.qazaqtour.onboarding.ui.welcome.PlusWelcomeActivity;
import com.mapbox.maps.MapboxMap;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xfi implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xfi(sml smlVar, nml nmlVar, boolean z) {
        this.b = (byte) 27;
        this.c = smlVar;
        this.d = nmlVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = 0;
        i = 0;
        byte b = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (this.b) {
            case 0:
                ((Function1) this.c).invoke((gz10) this.d);
                return Unit.a;
            case 1:
                imi imiVar = (imi) this.c;
                foj fojVar = (foj) this.d;
                imiVar.getClass();
                fojVar.getClass();
                ofy ofyVar = imiVar.g.b;
                caz cazVar = jli.c;
                ofyVar.f(cazVar);
                try {
                    new laz(ofyVar, cazVar).a(new tz0(new clu(wr0.ListsTab)));
                    ofyVar.c(cazVar);
                    ln1.f0(a930.G(imiVar), null, null, new lki((Object) imiVar, (Object) fojVar, (Continuation) (objArr == true ? 1 : 0), b), 3);
                    return Unit.a;
                } catch (Exception e) {
                    ofyVar.e(cazVar);
                    throw e;
                }
            case 2:
                imi imiVar2 = (imi) this.c;
                nmi nmiVar = (nmi) this.d;
                jli jliVar = imiVar2.g;
                jliVar.getClass();
                ws10 ws10Var = jliVar.a.a.k;
                ws10Var.getClass();
                long jP = ws10Var.p();
                tfg tfgVar = ((mmi) nmiVar).a;
                ArrayList arrayList = new ArrayList();
                for (Object obj : tfgVar.b) {
                    if (obj instanceof rli) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (!l220.b(((rli) it.next()).e, 1000L) && (i = i + 1) < 0) {
                            iz4.o();
                            throw null;
                        }
                    }
                }
                ofy ofyVar2 = jliVar.b;
                caz cazVar2 = jli.c;
                ofyVar2.f(cazVar2);
                try {
                    new laz(ofyVar2, cazVar2).a(new tz0(new zpi(String.valueOf(i), String.valueOf(jP), true)));
                    ofyVar2.c(cazVar2);
                    return Unit.a;
                } catch (Exception e2) {
                    ofyVar2.e(cazVar2);
                    throw e2;
                }
            case 3:
                imi imiVar3 = (imi) this.c;
                nli nliVar = (nli) this.d;
                jli jliVar2 = imiVar3.g;
                int size = nliVar.d.b.size();
                ofy ofyVar3 = jliVar2.b;
                caz cazVar3 = jli.c;
                ofyVar3.f(cazVar3);
                try {
                    new laz(ofyVar3, cazVar3).a(new tz0(new t4s(Long.valueOf(size), wd0.Saved)));
                    ofyVar3.c(cazVar3);
                    return Unit.a;
                } catch (Exception e3) {
                    ofyVar3.e(cazVar3);
                    throw e3;
                }
            case 4:
                eni eniVar = (eni) this.c;
                ngv ngvVar = ((xc) this.d).c;
                eniVar.getClass();
                ln1.f0(a930.G(eniVar), null, null, new tzf(eniVar, ngvVar, objArr2 == true ? 1 : 0, (byte) 16), 3);
                return Unit.a;
            case 5:
                ((Function1) this.c).invoke((vli) this.d);
                return Unit.a;
            case 6:
                ((Context) this.c).unregisterReceiver((fl1) this.d);
                return Unit.a;
            case 7:
                ((Function1) this.c).invoke(new rtk((agj) this.d));
                return Unit.a;
            case 8:
                ((un8) ((z930) this.c).d).B("User_Force_Logged_Out", rjk.b(new Pair("trigger_url", new sz0(((n6t) this.d).a.i))));
                return Unit.a;
            case 9:
                xrj xrjVar = (xrj) this.c;
                bsj bsjVar = (bsj) this.d;
                ksj ksjVar = xrjVar.e;
                if (ksjVar.u == isj.Pending) {
                    isj isjVar = isj.Success;
                    isjVar.getClass();
                    ksjVar.u = isjVar;
                    xrjVar.q(bsjVar);
                }
                return Unit.a;
            case 10:
                MapLayerMenuSheetFragment mapLayerMenuSheetFragment = (MapLayerMenuSheetFragment) this.c;
                String str = (String) this.d;
                cf7 cf7Var = mapLayerMenuSheetFragment.q;
                if (cf7Var != null) {
                    cf7Var.a(str);
                    return Unit.a;
                }
                Intrinsics.l("tileLayerSelectorHelper");
                throw null;
            case 11:
                return new muu(((u8k) this.d).d.d, (ViewGroup) this.c);
            case 12:
                ((Function1) this.c).invoke((ua4) this.d);
                return Unit.a;
            case 13:
                cik cikVar = (cik) this.c;
                xhk xhkVar = (xhk) this.d;
                MapboxMap mapboxMap = cikVar.b;
                if (mapboxMap != null) {
                    mapboxMap.gesturesPlugin(new gp(xhkVar, (byte) 23));
                }
                return Unit.a;
            case 14:
                cik cikVar2 = (cik) this.c;
                zhk zhkVar = (zhk) this.d;
                MapboxMap mapboxMap2 = cikVar2.b;
                if (mapboxMap2 != null) {
                    mapboxMap2.gesturesPlugin(new gp(zhkVar, (byte) 24));
                }
                return Unit.a;
            case 15:
                cik cikVar3 = (cik) this.c;
                aik aikVar = (aik) this.d;
                MapboxMap mapboxMap3 = cikVar3.b;
                if (mapboxMap3 != null) {
                    mapboxMap3.gesturesPlugin(new gp(aikVar, (byte) 25));
                }
                return Unit.a;
            case 16:
                cik cikVar4 = (cik) this.c;
                bik bikVar = (bik) this.d;
                MapboxMap mapboxMap4 = cikVar4.b;
                if (mapboxMap4 != null) {
                    mapboxMap4.gesturesPlugin(new gp(bikVar, (byte) 26));
                }
                return Unit.a;
            case 17:
                k49 k49Var = (k49) this.c;
                Function0 function0 = (Function0) this.d;
                Float f = (Float) k49Var.getValue();
                float fC = 1.0f;
                if (f != null) {
                    float fFloatValue = f.floatValue();
                    Object objInvoke = function0.invoke();
                    Integer num = (Integer) (((Number) objInvoke).intValue() > 0 ? objInvoke : null);
                    fC = num != null ? ixr.c((-fFloatValue) / num.intValue(), 0.0f, 1.0f) : 0.0f;
                }
                return Float.valueOf(fC);
            case 18:
                ((Function1) this.c).invoke(new yzv(((t1w) this.d).d));
                return Unit.a;
            case 19:
                xtx xtxVar = (xtx) this.d;
                Function1 function1 = (Function1) this.c;
                ((nqw) xtxVar.b).setValue(Boolean.TRUE);
                ((nqw) xtxVar.a).setValue(Boolean.FALSE);
                function1.invoke(vzv.a);
                return Unit.a;
            case 20:
                j5l j5lVar = (j5l) this.c;
                j5lVar.c = CollectionsKt.t0(j5lVar.c, new qzp(Long.valueOf(((long) j5lVar.c.size()) + 1000), ((j0q) this.d).b.toString(), null));
                return Unit.a;
            case 21:
                ModularUpsellFragment modularUpsellFragment = (ModularUpsellFragment) this.c;
                j9l j9lVar = (j9l) this.d;
                if (modularUpsellFragment.e == null) {
                    Intrinsics.l("showUpgradeWelcome");
                    throw null;
                }
                Context contextRequireContext = modularUpsellFragment.requireContext();
                contextRequireContext.getClass();
                nnx nnxVar = ((c9l) j9lVar).a;
                nnxVar.getClass();
                int i2 = PlusWelcomeActivity.c;
                contextRequireContext.startActivity(nv5.t(contextRequireContext, nnxVar));
                return Unit.a;
            case 22:
                return j61.L((Context) this.c, ((blg) ((cal) this.d).b).b());
            case 23:
                ((Function1) this.c).invoke((oup) this.d);
                return Unit.a;
            case 24:
                ((Function1) this.c).invoke(new v30(((xdl) this.d).a));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return Boolean.valueOf(((Number) ((uhl) this.d).getValue()).intValue() == ((tfg) this.c).b.size());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return tll.c((tll) this.c, (String) this.d);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                sml smlVar = (sml) this.c;
                nml nmlVar = (nml) this.d;
                nmlVar.getClass();
                synchronized (smlVar.a) {
                    try {
                        e6x e6xVar = smlVar.b;
                        Iterable iterable = (Iterable) e6xVar.getValue();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : iterable) {
                            if (Intrinsics.f((nml) obj2, nmlVar)) {
                                e6xVar.m(null, arrayList2);
                            } else {
                                arrayList2.add(obj2);
                            }
                        }
                        e6xVar.m(null, arrayList2);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Function1) this.c).invoke((g1m) this.d);
                return Unit.a;
            default:
                ((NavigatorComposeFragment) this.c).s0().p(((rqq) ((tqq) this.d)).a.g, null, (2 & 4) != 0);
                return Unit.a;
        }
    }

    public /* synthetic */ xfi(xtx xtxVar, Function1 function1) {
        this.b = (byte) 19;
        this.d = xtxVar;
        this.c = function1;
    }

    public /* synthetic */ xfi(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
