package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.community.localfeed.search.ui.LocalFeedSearchFragment;
import com.alltrails.alltrails.ui.map.layermenu.MapLayerMenuSheetFragment;
import com.alltrails.alltrails.ui.map.util.MapDisplayFragment;
import com.alltrails.model.MapIdentifier;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CoordinateBounds;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lki extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lki(tfg tfgVar, boolean z, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 3;
        this.j = tfgVar;
        this.i = z;
        this.k = function0;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new lki(this.j, obj2, continuation, (byte) 0);
            case 1:
                return new lki(this.j, obj2, continuation, (byte) 1);
            case 2:
                return new lki((imi) obj2, continuation, (byte) 2);
            case 3:
                return new lki((tfg) this.j, this.i, (Function0) obj2, continuation);
            case 4:
                return new lki(this.i, (tfg) this.j, (Function1) obj2, continuation);
            case 5:
                return new lki(this.j, obj2, continuation, (byte) 5);
            case 6:
                return new lki(this.j, obj2, continuation, (byte) 6);
            case 7:
                return new lki((rwi) obj2, continuation, (byte) 7);
            case 8:
                return new lki(this.j, obj2, continuation, (byte) 8);
            case 9:
                lki lkiVar = new lki((gyi) obj2, continuation, (byte) 9);
                lkiVar.j = obj;
                return lkiVar;
            case 10:
                return new lki((ycd) this.j, continuation, (Fragment) obj2, (byte) 10);
            case 11:
                return new lki(this.j, obj2, continuation, (byte) 11);
            case 12:
                lki lkiVar2 = new lki((Context) obj2, continuation, (byte) 12);
                lkiVar2.j = obj;
                return lkiVar2;
            case 13:
                lki lkiVar3 = new lki((daj) obj2, continuation, HttpConstants.CR);
                lkiVar3.j = obj;
                return lkiVar3;
            case 14:
                return new lki(this.j, obj2, continuation, (byte) 14);
            case 15:
                lki lkiVar4 = new lki((faj) obj2, continuation, (byte) 15);
                lkiVar4.j = obj;
                return lkiVar4;
            case 16:
                return new lki((ycd) this.j, continuation, (Fragment) obj2, (byte) 16);
            case 17:
                return new lki(this.j, obj2, continuation, (byte) 17);
            case 18:
                return new lki(this.j, obj2, continuation, (byte) 18);
            case 19:
                lki lkiVar5 = new lki((psj) obj2, continuation, (byte) 19);
                lkiVar5.j = obj;
                return lkiVar5;
            case 20:
                lki lkiVar6 = new lki((dni) obj2, continuation, (byte) 20);
                lkiVar6.j = obj;
                return lkiVar6;
            case 21:
                return new lki(this.j, obj2, continuation, (byte) 21);
            case 22:
                return new lki((ycd) this.j, continuation, (Fragment) obj2, (byte) 22);
            case 23:
                return new lki((ycd) this.j, continuation, (Fragment) obj2, (byte) 23);
            case 24:
                return new lki(this.j, obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new lki(this.j, obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new lki(this.j, obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new lki(this.j, obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new lki(this.j, obj2, continuation, (byte) 28);
            default:
                return new lki(this.j, obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((lki) create((acr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((lki) create((gti) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((lki) create((acr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((lki) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((lki) create((wsq) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((lki) create((wsq) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((lki) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        e6x e6xVar;
        mwi mwiVar;
        Object fctVar;
        f44 z34Var;
        Unit unitV;
        byte b = this.h;
        byte b2 = 6;
        byte b3 = 20;
        Object obj2 = this.k;
        byte b4 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ti00 ti00Var = ((tki) this.j).i;
                    zh00 zh00Var = new zh00((List) obj2, oxe.ListMapViewViewModel, di00.c);
                    this.i = true;
                    obj = ti00Var.d(zh00Var, this);
                    if (obj == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    t60 t60VarO = aij.O((xkz) it.next());
                    if (t60VarO != null) {
                        arrayList.add(t60VarO);
                    }
                }
                return arrayList;
            case 1:
                imi imiVar = (imi) this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    g830 g830Var = imiVar.k;
                    tee teeVar = tee.b;
                    gb1 gb1Var = new gb1(imiVar, continuation, (byte) 5);
                    h6i h6iVar = new h6i(imiVar, (yj) obj2, continuation, b4);
                    bmi bmiVar = new bmi(imiVar, continuation, b4);
                    this.i = true;
                    g830Var.getClass();
                    if (g830.g(g830Var, teeVar, gb1Var, h6iVar, bmiVar, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    imi imiVar2 = (imi) obj2;
                    e6x e6xVar2 = imiVar2.q;
                    this.j = e6xVar2;
                    this.i = true;
                    Object objC6 = imiVar2.C6(this);
                    if (objC6 == vo6Var3) {
                        return vo6Var3;
                    }
                    obj = objC6;
                    e6xVar = e6xVar2;
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e6xVar = (e6x) this.j;
                    hzg.W(obj);
                }
                e6xVar.l(obj);
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (((tfg) this.j).b.isEmpty() && this.i) {
                    ((Function0) obj2).invoke();
                }
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (this.i && !((tfg) this.j).isEmpty()) {
                    ((Function1) obj2).invoke(fzt.a);
                }
                return Unit.a;
            case 5:
                gri griVar = (gri) this.j;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    no6 no6Var = griVar.a;
                    this.i = true;
                    if (no6Var.m(this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                griVar.a.k(obj2);
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    this.i = true;
                    if (((rwi) this.j).n.emit((n73) obj2, this) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 7:
                rwi rwiVar = (rwi) obj2;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    mwi mwiVar2 = (mwi) rwiVar.E6().getValue();
                    kpe kpeVar = rwiVar.l;
                    zee zeeVar = zee.b;
                    this.j = mwiVar2;
                    this.i = true;
                    Enum enumA = kpeVar.a(zeeVar, this);
                    if (enumA == vo6Var8) {
                        return vo6Var8;
                    }
                    obj = enumA;
                    mwiVar = mwiVar2;
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwiVar = (mwi) this.j;
                    hzg.W(obj);
                }
                i1r i1rVar = (i1r) obj;
                mwiVar.getClass();
                i1rVar.getClass();
                mwiVar.i = i1rVar;
                return Unit.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    wwi wwiVar = (wwi) this.j;
                    ibd ibdVar = new ibd(wwiVar, continuation, b2);
                    this.i = true;
                    if (zwi.t(wwiVar, (laz) obj2, ibdVar, this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 9:
                gyi gyiVar = (gyi) obj2;
                gti gtiVar = (gti) this.j;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    e6x e6xVar3 = gyiVar.n;
                    this.j = null;
                    this.i = true;
                    e6xVar3.l(gtiVar);
                    if (Unit.a == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                y1x y1xVar = gyiVar.x;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                gyiVar.x = null;
                return Unit.a;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    ycd ycdVar = (ycd) this.j;
                    tzf tzfVar = new tzf(continuation, (LocalFeedSearchFragment) obj2, b3);
                    this.i = true;
                    if (uq50.r(ycdVar, tzfVar, this) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 11:
                Object obj3 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    kvf kvfVar = ((p5j) this.j).g;
                    this.i = true;
                    phm phmVar = (phm) kvfVar.b;
                    Object objK0 = ln1.K0((io6) phmVar.d, new n4l((Object) phmVar, obj2, continuation, (byte) 17), this);
                    if (objK0 != obj3) {
                        objK0 = Unit.a;
                    }
                    if (objK0 != obj3) {
                        objK0 = Unit.a;
                    }
                    if (objK0 == obj3) {
                        return obj3;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 12:
                Context context = (Context) obj2;
                acr acrVar = (acr) this.j;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    fl1 fl1Var = new fl1(acrVar, (byte) 4);
                    context.registerReceiver(fl1Var, new IntentFilter("android.intent.action.LOCALE_CHANGED"), 4);
                    xfi xfiVar = new xfi(context, fl1Var, b2);
                    this.j = null;
                    this.i = true;
                    if (hzg.f(acrVar, xfiVar, this) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 13:
                daj dajVar = (daj) obj2;
                to6 to6Var = (to6) this.j;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    anc ancVar = dajVar.c;
                    this.j = to6Var;
                    this.i = true;
                    obj = ancVar.t(this);
                    if (obj == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                vie vieVar = (vie) obj;
                if (vieVar != null) {
                    Location locationM = c0f.M(vieVar);
                    locationM.setAccuracy(10000.0f);
                    try {
                        ect ectVar = gct.c;
                        Location location = daj.n;
                        dajVar.a(locationM);
                        fctVar = Unit.a;
                    } catch (Throwable th) {
                        ect ectVar2 = gct.c;
                        fctVar = new fct(th);
                    }
                    Throwable thB = gct.b(fctVar);
                    if (thB != null) {
                        y.i("LocationObservableBroker", "Error distributing last known location", thB);
                    }
                    break;
                }
                return Unit.a;
            case 14:
                Object obj4 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    anc ancVar2 = ((daj) this.j).c;
                    vie vieVarN = c0f.N((Location) obj2);
                    this.i = true;
                    Object objK1 = ln1.K0((io6) ancVar2.d, new hkd(ancVar2, vieVarN, continuation, (byte) 18), this);
                    if (objK1 != obj4) {
                        objK1 = Unit.a;
                    }
                    if (objK1 == obj4) {
                        return obj4;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 15:
                faj fajVar = (faj) obj2;
                add addVar = (add) this.j;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    vie vieVarU = fajVar.b.u();
                    if (vieVarU != null) {
                        Location locationM2 = c0f.M(vieVarU);
                        tfj.i(fajVar.c.a(), "LocationObservableUseCase", "Starting with last known location: " + locationM2, null, 12);
                        this.j = null;
                        this.i = true;
                        if (addVar.emit(locationM2, this) == vo6Var14) {
                            return vo6Var14;
                        }
                    }
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 16:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    ycd ycdVar2 = (ycd) this.j;
                    tzf tzfVar2 = new tzf(continuation, (Fragment) obj2, (byte) 22);
                    this.i = true;
                    if (uq50.r(ycdVar2, tzfVar2, this) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 17:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    ged gedVarQ = eo1.q((c6x) this.j, 1);
                    ofb ofbVar = new ofb((vhl) obj2, (byte) 16);
                    this.i = true;
                    if (gedVarQ.collect(ofbVar, this) == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (!z16) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 18:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    hpj hpjVar = (hpj) this.j;
                    this.i = true;
                    obj = hpjVar.c(this);
                    if (obj == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (!z17) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                ((npj) obj2).h((String) obj);
                return Unit.a;
            case 19:
                Object obj5 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    wsq wsqVar = (wsq) this.j;
                    dni dniVar = new dni((psj) obj2, (byte) 8);
                    this.i = true;
                    Object objA0 = al6.a0(new lki((Object) wsqVar, (Object) dniVar, continuation, (byte) 21), this);
                    if (objA0 != obj5) {
                        objA0 = Unit.a;
                    }
                    if (objA0 == obj5) {
                        return obj5;
                    }
                } else {
                    if (!z18) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 20:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    wsq wsqVar2 = (wsq) this.j;
                    r51 r51Var = new r51((dni) obj2, continuation, b4);
                    this.i = true;
                    if (((uwx) wsqVar2).c1(r51Var, this) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z19) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 21:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (!z20) {
                    hzg.W(obj);
                    wsq wsqVar3 = (wsq) this.j;
                    lki lkiVar = new lki((dni) obj2, continuation, b3);
                    this.i = true;
                    if (bb20.I(wsqVar3, lkiVar, this) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (!z20) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 22:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    ycd ycdVar3 = (ycd) this.j;
                    tzf tzfVar3 = new tzf(continuation, (Fragment) obj2, (byte) 26);
                    this.i = true;
                    if (uq50.r(ycdVar3, tzfVar3, this) == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (!z21) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 23:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    w8b w8bVar = (w8b) this.j;
                    avj avjVar = new avj((MapDisplayFragment) obj2, (byte) 2);
                    this.i = true;
                    if (w8bVar.collect(avjVar, this) == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (!z22) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 24:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    m4w m4wVar = ((gxj) this.j).z1;
                    g9d g9dVar = new g9d((x8k) obj2);
                    this.i = true;
                    if (m4wVar.emit(g9dVar, this) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    this.i = true;
                    if (((gxj) this.j).B1.emit((vie) obj2, this) == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (!z24) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    e6x e6xVar4 = ((gxj) this.j).U;
                    this.i = true;
                    e6xVar4.getClass();
                    e6xVar4.m(null, (crj) obj2);
                    if (Unit.a == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (!z25) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (!z26) {
                    hzg.W(obj);
                    g7 g7Var = ((gxj) this.j).i;
                    Bundle bundle = (Bundle) obj2;
                    this.i = true;
                    g7Var.getClass();
                    e6x e6xVar5 = (e6x) g7Var.e;
                    String string = bundle.getString("cameraOrientationState");
                    if (string == null) {
                        unitV = Unit.a;
                    } else {
                        if (string.equals(y34.class.getSimpleName())) {
                            boolean zContainsKey = bundle.containsKey("ManualCameraModeLocation");
                            ooj oojVar = moj.b;
                            ooj oojVar2 = zContainsKey ? (ooj) bundle.getParcelable("ManualCameraModeLocation") : bundle.containsKey("ManualCameraModeBounds") ? (ooj) bundle.getParcelable("ManualCameraModeBounds") : oojVar;
                            if (oojVar2 != null) {
                                oojVar = oojVar2;
                            }
                            z34Var = new y34(oojVar);
                        } else if (string.equals(d44.class.getSimpleName())) {
                            z34Var = d44.a;
                        } else if (string.equals(e44.class.getSimpleName())) {
                            z34Var = e44.a;
                        } else if (string.equals(z34.class.getSimpleName())) {
                            CoordinateBounds coordinateBoundsWorld = CoordinateBounds.world();
                            coordinateBoundsWorld.getClass();
                            z34Var = new z34(new CoordinateBounds(Point.fromLngLat(bundle.getDouble("MapContentBoundsSwLon", coordinateBoundsWorld.getSouthwest().longitude()), bundle.getDouble("MapContentBoundsSwLat", coordinateBoundsWorld.getSouthwest().latitude())), Point.fromLngLat(bundle.getDouble("MapContentBoundsNeLon", coordinateBoundsWorld.getNortheast().longitude()), bundle.getDouble("MapContentBoundsNeLat", coordinateBoundsWorld.getNortheast().latitude()))));
                        } else {
                            z34Var = ((jrj) e6xVar5.getValue()).k;
                        }
                        if (Intrinsics.f(z34Var, ((jrj) e6xVar5.getValue()).k)) {
                            unitV = Unit.a;
                        } else {
                            y.e("MapCameraController", "Restoring camera state: " + z34Var);
                            unitV = g7Var.v(z34Var);
                            if (unitV != vo6Var25) {
                                unitV = Unit.a;
                            }
                        }
                    }
                    if (unitV == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (!z26) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                gxj gxjVar = (gxj) obj2;
                wtj wtjVar = (wtj) this.j;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    y.a(MapDisplayFragment.TAG, "removeMapController: " + wtjVar);
                    gxjVar.C.remove(wtjVar);
                    m4w m4wVar2 = gxjVar.L;
                    pxj pxjVar = new pxj(wtjVar);
                    this.i = true;
                    if (m4wVar2.emit(pxjVar, this) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (!z28) {
                    hzg.W(obj);
                    qhf qhfVar = ((MapLayerMenuSheetFragment) this.j).o;
                    if (qhfVar == null) {
                        Intrinsics.l("handleSmartDownloadPromotionUseCase");
                        throw null;
                    }
                    this.i = true;
                    if (qhfVar.a((MapIdentifier) obj2, this) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (!z28) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lki(ycd ycdVar, Continuation continuation, Fragment fragment, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ycdVar;
        this.k = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lki(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lki(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lki(boolean z, tfg tfgVar, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 4;
        this.i = z;
        this.j = tfgVar;
        this.k = function1;
    }
}
