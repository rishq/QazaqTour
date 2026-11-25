package defpackage;

import android.content.Context;
import android.view.textclassifier.TextClassifier;
import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.ui.parks.ParkActivity;
import com.qazaqtour.qazaqtour.ui.parks.ParkDetailsActivity;
import com.qazaqtour.qazaqtour.ui.parks.b;
import com.qazaqtour.infra.parks.downloads.worker.ParkDownloadContentWorker;
import com.qazaqtour.parks.download.alert.ParkDownloadUiAlertParameters;
import com.qazaqtour.parks.download.alert.a;
import com.qazaqtour.ui.alerts.domain.UiAlert$Parameters;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xko extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xko(boolean z, dzp dzpVar, dyz dyzVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 24;
        this.i = z;
        this.j = dzpVar;
        this.k = dyzVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new xko(this.j, obj2, continuation, (byte) 0);
            case 1:
                return new xko(this.j, obj2, continuation, (byte) 1);
            case 2:
                return new xko(this.j, obj2, continuation, (byte) 2);
            case 3:
                return new xko(this.j, obj2, continuation, (byte) 3);
            case 4:
                return new xko(this.j, obj2, continuation, (byte) 4);
            case 5:
                return new xko(this.j, obj2, continuation, (byte) 5);
            case 6:
                return new xko(this.j, continuation, obj2, (byte) 6);
            case 7:
                return new xko(this.j, obj2, continuation, (byte) 7);
            case 8:
                return new xko(this.j, obj2, continuation, (byte) 8);
            case 9:
                return new xko(this.j, obj2, continuation, (byte) 9);
            case 10:
                return new xko(this.j, obj2, continuation, (byte) 10);
            case 11:
                return new xko(this.j, obj2, continuation, (byte) 11);
            case 12:
                return new xko(this.j, continuation, obj2, (byte) 12);
            case 13:
                return new xko((a) this.j, (UiAlert$Parameters) obj2, continuation, HttpConstants.CR);
            case 14:
                return new xko(this.j, obj2, continuation, (byte) 14);
            case 15:
                xko xkoVar = new xko((ov9) obj2, continuation, (byte) 15);
                xkoVar.j = obj;
                return xkoVar;
            case 16:
                return new xko(this.j, obj2, continuation, (byte) 16);
            case 17:
                return new xko(this.j, continuation, obj2, (byte) 17);
            case 18:
                return new xko(this.j, continuation, obj2, (byte) 18);
            case 19:
                return new xko(this.j, continuation, obj2, (byte) 19);
            case 20:
                return new xko(this.j, continuation, obj2, (byte) 20);
            case 21:
                return new xko(this.j, obj2, continuation, (byte) 21);
            case 22:
                xko xkoVar2 = new xko((bqp) obj2, continuation, (byte) 22);
                xkoVar2.j = obj;
                return xkoVar2;
            case 23:
                return new xko(this.j, obj2, continuation, (byte) 23);
            case 24:
                return new xko(this.i, (dzp) this.j, (dyz) obj2, continuation);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                xko xkoVar3 = new xko((dzp) obj2, continuation, (byte) 25);
                xkoVar3.j = obj;
                return xkoVar3;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new xko(this.j, obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new xko(this.j, obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new xko(this.j, obj2, continuation, (byte) 28);
            default:
                return new xko(this.j, obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((xko) create((vkp) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((xko) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((xko) create((u0q) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((xko) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [y9a] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.util.ArrayList] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objN;
        Object objA;
        ?? arrayList;
        Object objK0;
        byte b = this.h;
        byte b2 = 9;
        Object obj2 = this.k;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.i = true;
                    if (((yko) this.j).a.b((j7k) obj2, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                ipo ipoVar = (ipo) this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    dgn dgnVar = ipoVar.c;
                    this.i = true;
                    objN = dgnVar.n(this);
                    if (objN == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objN = obj;
                }
                List list = (List) obj2;
                ((pyi) objN).a(new mno(ipoVar, list), new mno(list, ipoVar));
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (z3) {
                    if (z3) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                m930 m930Var = ((ipo) this.j).q;
                long j = ((emo) ((jmo) obj2)).a;
                this.i = true;
                Object objK = m930Var.k(j, this);
                return objK == vo6Var3 ? vo6Var3 : objK;
            case 3:
                Object obj3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    ArrayList arrayList2 = (ArrayList) this.j;
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        Long lQ0 = StringsKt.q0(((kfo) it.next()).e.a);
                        if (lQ0 != null) {
                            arrayList3.add(lQ0);
                        }
                    }
                    wr10 wr10Var = ((ipo) obj2).o;
                    this.i = true;
                    Object objK1 = ln1.K0(wr10Var.e, new lhy((Object) wr10Var, (Object) arrayList3, continuation, (byte) 23), this);
                    if (objK1 != vo6.COROUTINE_SUSPENDED) {
                        objK1 = Unit.a;
                    }
                    if (objK1 == obj3) {
                        return obj3;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    eh4 eh4VarT = j740.t(((sto) this.j).k);
                    ato atoVar = new ato((qcw) obj2, (byte) 1);
                    this.i = true;
                    if (eh4VarT.collect(atoVar, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    ku5 ku5Var = ((sto) this.j).d;
                    vkm vkmVar = new vkm((sm3) obj2, (byte) 7);
                    this.i = true;
                    if (ku5Var.collect(vkmVar, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    ycd ycdVar = (ycd) this.j;
                    rhm rhmVar = new rhm(continuation, (Fragment) obj2, (byte) 22);
                    this.i = true;
                    if (uq50.r(ycdVar, rhmVar, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 7:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    ParkActivity parkActivity = (ParkActivity) this.j;
                    har harVar = parkActivity.A;
                    if (harVar == null) {
                        Intrinsics.l("processBackpackingDownloadUpsell");
                        throw null;
                    }
                    this.i = true;
                    if (harVar.a(parkActivity, (Long) obj2, this) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 8:
                Object obj4 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    k6p k6pVar = (k6p) this.j;
                    y830 y830Var = k6pVar.k;
                    ov9 ov9Var = k6pVar.i;
                    pi9 pi9Var = pi9.a;
                    yn8 yn8Var = yn8.b;
                    euw euwVar = new euw(y830Var, ov9Var, k6pVar.j, yn8Var);
                    z5p z5pVar = (z5p) obj2;
                    n12 n12Var = new n12("Provincetown", z5pVar.a, new m22(10106838L, z5pVar.b, z5pVar.c, z5pVar.d), 0);
                    this.i = true;
                    Object objK2 = ln1.K0(yn8Var, new b1w(euwVar, n12Var, null), this);
                    if (objK2 != obj4) {
                        objK2 = Unit.a;
                    }
                    if (objK2 == obj4) {
                        return obj4;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 9:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    ParkDetailsActivity parkDetailsActivity = (ParkDetailsActivity) this.j;
                    har harVar2 = parkDetailsActivity.s;
                    if (harVar2 == null) {
                        Intrinsics.l("processBackpackingDownloadUpsell");
                        throw null;
                    }
                    this.i = true;
                    if (harVar2.a(parkDetailsActivity, (Long) obj2, this) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 10:
                ParkDownloadContentWorker parkDownloadContentWorker = (ParkDownloadContentWorker) this.j;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    php phpVar = (php) obj2;
                    n4x n4xVar = (n4x) parkDownloadContentWorker.j;
                    n4xVar.getClass();
                    oed oedVar = new oed(ued.c(new cgu(new i4x(n4xVar, phpVar, null)), new jz(continuation, n4xVar, phpVar, (byte) 18)), new ibd(parkDownloadContentWorker, continuation, (byte) 24), (byte) 0);
                    hol holVar = hol.d;
                    this.i = true;
                    if (oedVar.collect(holVar, this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 11:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    eh4 eh4VarS = j740.S((sm3) this.j);
                    vkm vkmVar2 = new vkm((ParkDownloadContentWorker) obj2, (byte) 8);
                    this.i = true;
                    if (eh4VarS.collect(vkmVar2, this) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 12:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    this.i = true;
                    if (((oap) this.j).a.send((nap) obj2, this) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 13:
                UiAlert$Parameters uiAlert$Parameters = (UiAlert$Parameters) obj2;
                a aVar = (a) this.j;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    ybp ybpVar = aVar.b;
                    php phpVarF = ((ParkDownloadUiAlertParameters) uiAlert$Parameters).getB();
                    this.i = true;
                    if (ybpVar.j(phpVarF, this) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                Unit unit = Unit.a;
                tfj.i(aVar.a.a(), "ParkDownloadUiAlertConsumer", d6e.i(((ParkDownloadUiAlertParameters) uiAlert$Parameters).getB().a, "UI Alert retry tapped, retrying park download for "), null, 12);
                return Unit.a;
            case 14:
                ov9 ov9Var2 = (ov9) this.j;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    yza yzaVar = (yza) ov9Var2.c;
                    f4k f4kVar = new f4k(ov9Var2, (vie) obj2, continuation, b2);
                    lpn lpnVar = new lpn(2, continuation, (byte) 4);
                    this.i = true;
                    objA = yzaVar.a(f4kVar, lpnVar, this);
                    if (objA == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objA = ((gct) obj).b;
                }
                Throwable thB = gct.b(objA);
                if (thB == null) {
                    vkl vklVar = (vkl) objA;
                    return vklVar != null ? new hll(vklVar) : gll.a;
                }
                tfj.k(((ofy) ov9Var2.g).a(), "ParkPassportRepositoryImpl", "error occurred while setting national park visit", thB, null, null, 24);
                return new fll(thB);
            case 15:
                vkp vkpVar = (vkp) this.j;
                Object obj5 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    List<ykp> list2 = vkpVar.a;
                    int i = 10;
                    ArrayList arrayList4 = new ArrayList(jz4.q(10, list2));
                    for (ykp ykpVar : list2) {
                        ykpVar.getClass();
                        Long l = ykpVar.a;
                        if (l == null) {
                            k530.f("stamp missing park id");
                            return null;
                        }
                        long jLongValue = l.longValue();
                        String str = ykpVar.b;
                        if (str == null) {
                            k530.f("stamp missing park name");
                            return null;
                        }
                        String str2 = ykpVar.c;
                        if (str2 == null) {
                            k530.f("stamp missing asset name");
                            return null;
                        }
                        Boolean bool = ykpVar.e;
                        Long l2 = l;
                        yqa yqaVar = new yqa(0L, jLongValue, str, str2, bool != null ? bool.booleanValue() : false, ykpVar.f);
                        List list3 = ykpVar.d;
                        if (list3 != null) {
                            List list4 = list3;
                            arrayList = new ArrayList(jz4.q(i, list4));
                            Iterator it2 = list4.iterator();
                            while (it2.hasNext()) {
                                Long l3 = l2;
                                arrayList.add(new zqa(l3.longValue(), ((Number) it2.next()).longValue()));
                                l2 = l3;
                            }
                        } else {
                            arrayList = y9a.b;
                        }
                        arrayList4.add(new f8h(yqaVar, arrayList));
                        i = 10;
                    }
                    dc8 dc8Var = (dc8) ((ov9) obj2).d;
                    this.j = null;
                    this.i = true;
                    Object objY0 = khg.y0(dc8Var.a, new bc8(dc8Var, arrayList4, continuation, (byte) 0), this);
                    if (objY0 != vo6.COROUTINE_SUSPENDED) {
                        objY0 = Unit.a;
                    }
                    if (objY0 == obj5) {
                        return obj5;
                    }
                } else {
                    if (!z16) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 16:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    eh4 eh4Var = ((nip) this.j).h;
                    l37 l37Var = new l37((Context) obj2, (byte) 5);
                    this.i = true;
                    if (eh4Var.collect(l37Var, this) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z17) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 17:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    sm3 sm3Var = ((b) this.j).x;
                    nlp nlpVar = new nlp(((e9p) ((h9p) obj2)).a);
                    this.i = true;
                    if (sm3Var.send(nlpVar, this) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (!z18) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 18:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    sm3 sm3Var2 = ((b) this.j).x;
                    g9f g9fVar = (g9f) obj2;
                    klp klpVar = new klp(g9fVar.a, g9fVar.d);
                    this.i = true;
                    if (sm3Var2.send(klpVar, this) == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (!z19) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 19:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (!z20) {
                    hzg.W(obj);
                    sm3 sm3Var3 = ((b) this.j).x;
                    olp olpVar = new olp((String) obj2);
                    this.i = true;
                    if (sm3Var3.send(olpVar, this) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (!z20) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 20:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    sm3 sm3Var4 = ((b) this.j).x;
                    mlp mlpVar = new mlp((g7p) obj2);
                    this.i = true;
                    if (sm3Var4.send(mlpVar, this) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z21) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 21:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    w8b w8bVar = new w8b(new ucb((g1s) this.j, tos.a.b(nhp.class), b2), (byte) 1);
                    vkm vkmVar3 = new vkm((Function2) obj2, b2);
                    this.i = true;
                    if (w8bVar.collect(vkmVar3, this) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (!z22) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 22:
                add addVar = (add) this.j;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    ((bqp) obj2).f.getClass();
                    this.j = null;
                    this.i = true;
                    if (addVar.emit(wpp.b, this) == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 23:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    this.i = true;
                    Object objInvoke = ((Function2) this.j).invoke((hqp) obj2, this);
                    return objInvoke == vo6Var21 ? vo6Var21 : objInvoke;
                }
                if (z24) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 24:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (this.i) {
                    dzp dzpVar = (dzp) this.j;
                    dyz dyzVar = (dyz) obj2;
                    dyzVar.getClass();
                    qd4 qd4Var = dzpVar.f;
                    long j2 = dzpVar.h;
                    qd4Var.getClass();
                    qd4Var.a.b(new eyz(j2, dyzVar));
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                dzp dzpVar2 = (dzp) obj2;
                u0q u0qVar = (u0q) this.j;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    if (u0qVar != null && ((u0qVar instanceof t0q) || (u0qVar instanceof r0q))) {
                        this.j = u0qVar;
                        this.i = true;
                        if (dzpVar2.J6(this) == vo6Var23) {
                            return vo6Var23;
                        }
                    }
                } else {
                    if (!z25) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                dzpVar2.q.l(u0qVar);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (!z26) {
                    hzg.W(obj);
                    y1q y1qVar = (y1q) this.j;
                    this.i = true;
                    if (y1qVar.e(10036599L, this) == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (!z26) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                ((uhl) obj2).setValue(Boolean.TRUE);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                List list5 = (List) obj2;
                a8q a8qVar = (a8q) this.j;
                tfj tfjVar = a8qVar.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    jo4 jo4Var = a8qVar.q;
                    this.i = true;
                    objK0 = ln1.K0(jo4Var.b, new fl(list5, jo4Var, continuation, (byte) 19), this);
                    if (objK0 == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objK0 = obj;
                }
                mp20 mp20Var = (mp20) objK0;
                int size = list5.size();
                List list6 = mp20Var.a;
                List list7 = mp20Var.c;
                List list8 = mp20Var.b;
                int size2 = list6.size();
                int size3 = list8.size();
                int size4 = list7.size();
                Object objFirstOrNull = CollectionsKt.firstOrNull(list5);
                StringBuilder sbS = d6e.s(size, size2, "addPickedMedia: picked ", " -> ", " image(s), ");
                h18.o(size3, size4, " video(s), ", " unsupported; first=", sbS);
                sbS.append(objFirstOrNull);
                tfj.i(tfjVar, "PhotoGalleryViewModel", sbS.toString(), null, 12);
                if (!list8.isEmpty() || !list7.isEmpty()) {
                    tfj.i(tfjVar, "PhotoGalleryViewModel", fbu.e(list8.size(), list7.size(), "addPickedMedia: dropping ", " video(s) and ", " unsupported item(s); no video consumer yet"), null, 12);
                }
                a8qVar.B6(mp20Var.a, false);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (z28) {
                    if (z28) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                TextClassifier textClassifier = (TextClassifier) this.j;
                if (textClassifier == null) {
                    return null;
                }
                this.i = true;
                Object objInvoke2 = ((Function2) obj2).invoke(textClassifier, this);
                return objInvoke2 == vo6Var26 ? vo6Var26 : objInvoke2;
            default:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                if (!z29) {
                    hzg.W(obj);
                    this.i = true;
                    if (((mgq) this.j).j((ArrayList) obj2, this) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (!z29) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xko(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xko(Object obj, Continuation continuation, Object obj2, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xko(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }
}
