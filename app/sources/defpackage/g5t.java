package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.saved.SavedActivity;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g5t extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g5t(ycd ycdVar, Continuation continuation, Object obj, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ycdVar;
        this.k = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new g5t(this.j, obj2, continuation, (byte) 0);
            case 1:
                return new g5t((zt9) obj2, continuation, (byte) 1);
            case 2:
                return new g5t(this.j, obj2, continuation, (byte) 2);
            case 3:
                return new g5t(this.j, obj2, continuation, (byte) 3);
            case 4:
                return new g5t(this.j, obj2, continuation, (byte) 4);
            case 5:
                return new g5t(this.j, obj2, continuation, (byte) 5);
            case 6:
                return new g5t(this.j, obj2, continuation, (byte) 6);
            case 7:
                return new g5t(this.j, obj2, continuation, (byte) 7);
            case 8:
                return new g5t(this.j, obj2, continuation, (byte) 8);
            case 9:
                g5t g5tVar = new g5t((ist) obj2, continuation, (byte) 9);
                g5tVar.j = obj;
                return g5tVar;
            case 10:
                g5t g5tVar2 = new g5t((acr) obj2, continuation, (byte) 10);
                g5tVar2.j = obj;
                return g5tVar2;
            case 11:
                g5t g5tVar3 = new g5t((r81) obj2, continuation, (byte) 11);
                g5tVar3.j = obj;
                return g5tVar3;
            case 12:
                return new g5t(this.j, obj2, continuation, (byte) 12);
            case 13:
                return new g5t((hys) this.j, (List) obj2, continuation, HttpConstants.CR);
            case 14:
                return new g5t((ycd) this.j, continuation, obj2, (byte) 14);
            case 15:
                return new g5t(this.j, obj2, continuation, (byte) 15);
            case 16:
                return new g5t((ycd) this.j, continuation, obj2, (byte) 16);
            case 17:
                g5t g5tVar4 = new g5t((fmu) obj2, continuation, (byte) 17);
                g5tVar4.j = obj;
                return g5tVar4;
            case 18:
                g5t g5tVar5 = new g5t((epu) obj2, continuation, (byte) 18);
                g5tVar5.j = obj;
                return g5tVar5;
            case 19:
                return new g5t(this.j, obj2, continuation, (byte) 19);
            case 20:
                return new g5t(this.j, obj2, continuation, (byte) 20);
            case 21:
                g5t g5tVar6 = new g5t((o6v) obj2, continuation, (byte) 21);
                g5tVar6.j = obj;
                return g5tVar6;
            case 22:
                return new g5t(this.j, obj2, continuation, (byte) 22);
            case 23:
                return new g5t(this.j, obj2, continuation, (byte) 23);
            case 24:
                return new g5t((ycd) this.j, continuation, obj2, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                g5t g5tVar7 = new g5t((vjv) obj2, continuation, (byte) 25);
                g5tVar7.j = obj;
                return g5tVar7;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new g5t((blv) obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new g5t(this.j, obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new g5t(this.j, obj2, continuation, (byte) 28);
            default:
                return new g5t(this.j, obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((g5t) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((g5t) create((jst) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((g5t) create((cst) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((g5t) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((g5t) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((g5t) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((g5t) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0049  */
    /* JADX WARN: Code duplicated, block: B:437:0x0a04  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws q2 {
        Object objD;
        Object value;
        boolean z;
        Object objA;
        e6x e6xVar;
        Object value2;
        Object objA2;
        Object value3;
        e6x e6xVar2;
        Object objA3;
        Object k0dVar;
        boolean z2;
        Collection collection;
        boolean z3;
        Object objA4;
        Object objK0;
        Object value4;
        Object value5;
        ijv ijvVar;
        Object objD2;
        nkv nkvVar;
        Object value6;
        pkv pkvVar;
        Object objB;
        cd20 cd20Var;
        byte b = this.h;
        byte b2 = 12;
        float f = 1.0f;
        byte b3 = 10;
        byte b4 = 0;
        Object obj2 = this.k;
        boolean z4 = true;
        boolean z5 = true;
        boolean z6 = true;
        boolean z7 = true;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        switch (b) {
            case 0:
                h5t h5tVar = (h5t) this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    z3t z3tVar = h5tVar.d;
                    this.i = true;
                    objD = ((k4t) z3tVar).d((v30) obj2, this);
                    if (objD == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objD = obj;
                }
                Iterable<qo5> iterable = (Iterable) objD;
                int iA = rjk.a(jz4.q(10, iterable));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                for (qo5 qo5Var : iterable) {
                    linkedHashMap.put(new jl4(qo5Var.b, d0f.Y0(qo5Var.a)), qo5Var.a);
                }
                b6x b6xVar = h5tVar.c;
                e6x e6xVar3 = b6xVar.c;
                do {
                    value = e6xVar3.getValue();
                } while (!e6xVar3.k(value, i5t.c((i5t) b6xVar.U4(), 0L, null, linkedHashMap, null, false, 27)));
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    zt9 zt9Var = (zt9) obj2;
                    e6x e6xVar4 = (e6x) zt9Var.g;
                    dg10 dg10Var = (dg10) zt9Var.c;
                    zt9Var.v();
                    this.j = e6xVar4;
                    z = true;
                    this.i = true;
                    objA = dg10Var.a(this);
                    if (objA == vo6Var2) {
                        return vo6Var2;
                    }
                    e6xVar = e6xVar4;
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e6xVar = (e6x) this.j;
                    hzg.W(obj);
                    objA = obj;
                    z = true;
                }
                Boolean boolValueOf = Boolean.valueOf(((Boolean) objA).booleanValue() ^ z);
                e6xVar.getClass();
                e6xVar.m(null, boolValueOf);
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    this.i = true;
                    Object objA5 = ((u8t) this.j).a((Long) obj2, this);
                    return objA5 == vo6Var3 ? vo6Var3 : objA5;
                }
                if (z16) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                tgt tgtVar = (tgt) this.j;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    if (tgtVar.c.k.t() && ((Boolean) tgtVar.b.f.b.getValue()).booleanValue()) {
                        this.i = true;
                        Object objK1 = ln1.K0(tgtVar.f, new gmq(obj2, false, (Object) tgtVar, (Continuation) null, (byte) 17), this);
                        Object obj3 = objK1;
                        if (objK1 != vo6Var4) {
                            obj3 = Unit.a;
                        }
                        if (obj3 == vo6Var4) {
                            return vo6Var4;
                        }
                    }
                } else {
                    if (!z17) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    vge vgeVar = ((wlt) this.j).h;
                    alt altVar = (alt) obj2;
                    long j = altVar.a;
                    long j2 = altVar.b;
                    this.i = true;
                    vgeVar.getClass();
                    Object objO = vgeVar.O(j, j2, ay0.Add, new kkk(vgeVar, null, b4), this);
                    if (objO != vo6Var5) {
                        objO = Unit.a;
                    }
                    if (objO == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z18) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (z19) {
                    if (z19) {
                        hzg.W(obj);
                        return Unit.a;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                tqt tqtVar = ((wlt) this.j).f;
                long j3 = ((klt) obj2).a;
                this.i = true;
                e6x e6xVar5 = tqtVar.b;
                j4h j4hVar = (j4h) ((Map) e6xVar5.getValue()).get(new Long(j3));
                j4h h4hVar = j4hVar;
                if (j4hVar == null) {
                    h4hVar = new h4h(null);
                }
                if (h4hVar instanceof h4h) {
                    String str = ((h4h) h4hVar).a;
                    if (str == null) {
                        objA2 = tqtVar.a(j3, this);
                        if (objA2 != vo6Var6) {
                        }
                        if (objA2 == vo6Var6) {
                            return vo6Var6;
                        }
                        return Unit.a;
                    }
                    do {
                        value3 = e6xVar5.getValue();
                    } while (!e6xVar5.k(value3, sjk.i((Map) value3, new Pair(new Long(j3), new i4h(str)))));
                } else if (h4hVar instanceof i4h) {
                    String str2 = ((i4h) h4hVar).a;
                    do {
                        value2 = e6xVar5.getValue();
                    } while (!e6xVar5.k(value2, sjk.i((Map) value2, new Pair(new Long(j3), new h4h(str2)))));
                } else if (!(h4hVar instanceof g4h)) {
                    k530.a();
                    return null;
                }
                objA2 = Unit.a;
                if (objA2 == vo6Var6) {
                    return vo6Var6;
                }
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (!z20) {
                    hzg.W(obj);
                    vge vgeVar2 = ((wlt) this.j).h;
                    llt lltVar = (llt) obj2;
                    long j4 = lltVar.a;
                    long j5 = lltVar.b;
                    this.i = true;
                    vgeVar2.getClass();
                    Object objO2 = vgeVar2.O(j4, j5, ay0.Remove, new kkk(vgeVar2, null, (byte) 1), this);
                    if (objO2 != vo6Var7) {
                        objO2 = Unit.a;
                    }
                    if (objO2 == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z20) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    eh4 eh4Var = ((wlt) this.j).j;
                    jit jitVar = new jit(obj2, (Continuation) null, (byte) 4);
                    this.i = true;
                    if (uq50.r(eh4Var, jitVar, this) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z21) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (z22) {
                    if (z22) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                b7j b7jVar = ((ast) this.j).z;
                long remoteId = ((fet) obj2).getRemoteId();
                this.i = true;
                Object objC = b7jVar.c(remoteId, this);
                return objC == vo6Var9 ? vo6Var9 : objC;
            case 9:
                ist istVar = (ist) obj2;
                e6x e6xVar6 = istVar.i;
                e6x e6xVar7 = istVar.k;
                jst jstVar = (jst) this.j;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    List list = (List) e6xVar7.getValue();
                    list.getClass();
                    e6xVar6.m(null, new l0d(fv5.j(list)));
                    xst xstVar = istVar.f;
                    long j6 = jstVar.a;
                    List list2 = jstVar.b;
                    List list3 = jstVar.c;
                    List list4 = jstVar.d;
                    String str3 = jstVar.e;
                    this.j = null;
                    this.i = true;
                    e6xVar2 = e6xVar6;
                    objA3 = ((gtt) xstVar).c.a(j6, list2, list3, list4, str3, this);
                    if (objA3 == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    e6xVar2 = e6xVar6;
                    objA3 = obj;
                }
                pyi pyiVar = (pyi) objA3;
                if (pyiVar != null) {
                    if (pyiVar instanceof oyi) {
                        mtt mttVar = (mtt) ((oyi) pyiVar).a;
                        while (true) {
                            Object value7 = e6xVar7.getValue();
                            List list5 = (List) value7;
                            if (list5.isEmpty()) {
                                Collection collection2 = (Collection) ((g1s) istVar.d.h).b.getValue();
                                if (collection2.isEmpty()) {
                                    ecf ecfVar = istVar.g;
                                    List list6 = mttVar.a;
                                    list6.getClass();
                                    Resources resources = (Resources) ecfVar.c;
                                    String string = resources.getString(R.string.sort);
                                    string.getClass();
                                    String string2 = resources.getString(R.string.sort_all_trails);
                                    string2.getClass();
                                    yht yhtVar = new yht("QazaqTourSort", string2, z4);
                                    String string3 = resources.getString(R.string.sort_newest);
                                    string3.getClass();
                                    yht yhtVar2 = new yht("NewestFirst", string3, false);
                                    String string4 = resources.getString(R.string.sort_highest_rating);
                                    string4.getClass();
                                    z2 = z4;
                                    yht yhtVar3 = new yht("HighestRated", string4, false);
                                    String string5 = resources.getString(R.string.sort_lowest_rating);
                                    string5.getClass();
                                    zht zhtVar = new zht("sort", string, iz4.j(yhtVar, yhtVar2, yhtVar3, new yht("LowestRated", string5, false)));
                                    String string6 = resources.getString(R.string.filter_rating_title);
                                    string6.getClass();
                                    ait aitVar = new ait(string6, new or4(f, 5.0f));
                                    String string7 = resources.getString(R.string.filter_activities_title);
                                    string7.getClass();
                                    List<jet> list7 = list6;
                                    ArrayList arrayList = new ArrayList(jz4.q(b3, list7));
                                    for (jet jetVar : list7) {
                                        arrayList.add(new wht(jetVar.b, jetVar.a, false));
                                    }
                                    uht uhtVar = new uht("activities", string7, arrayList);
                                    String string8 = resources.getString(R.string.filter_month_title);
                                    string8.getClass();
                                    String[] stringArray = resources.getStringArray(R.array.months);
                                    stringArray.getClass();
                                    ArrayList arrayList2 = new ArrayList(stringArray.length);
                                    int length = stringArray.length;
                                    int i = 0;
                                    int i2 = 0;
                                    while (i < length) {
                                        String str4 = stringArray[i];
                                        i2++;
                                        str4.getClass();
                                        arrayList2.add(new wht(String.valueOf(i2), str4, false));
                                        i++;
                                        stringArray = stringArray;
                                    }
                                    vht vhtVar = new vht("months", string8, arrayList2);
                                    bit[] bitVarArr = new bit[4];
                                    bitVarArr[0] = zhtVar;
                                    bitVarArr[z2 ? 1 : 0] = aitVar;
                                    bitVarArr[2] = uhtVar;
                                    bitVarArr[3] = vhtVar;
                                    List listJ = iz4.j(bitVarArr);
                                    sb60 sb60Var = istVar.e;
                                    sb60Var.getClass();
                                    listJ.getClass();
                                    ((e6x) sb60Var.g).m(null, listJ);
                                    ((e6x) sb60Var.e).l(((g1s) sb60Var.d).b.getValue());
                                    collection = listJ;
                                } else {
                                    z2 = z4;
                                    collection = collection2;
                                }
                                list5 = (List) collection;
                            } else {
                                z2 = z4;
                            }
                            e6x e6xVar8 = e6xVar7;
                            if (e6xVar8.k(value7, list5)) {
                                List list8 = (List) e6xVar8.getValue();
                                int i3 = mttVar.b;
                                list8.getClass();
                                k0dVar = new m0d(i3, fv5.j(list8));
                            } else {
                                e6xVar7 = e6xVar8;
                                z4 = z2;
                                f = 1.0f;
                                b3 = 10;
                            }
                        }
                    } else if (pyiVar instanceof lyi) {
                        List list9 = (List) e6xVar7.getValue();
                        list9.getClass();
                        k0dVar = new k0d(fv5.j(list9));
                    }
                    e6xVar2.m(null, k0dVar);
                    return Unit.a;
                }
                k530.a();
                return null;
            case 10:
                cst cstVar = (cst) this.j;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    oyi oyiVar = new oyi(new cst(cstVar.a, cstVar.b));
                    this.j = null;
                    this.i = true;
                    if (((acr) obj2).send(oyiVar, this) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z24) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    to6 to6Var = (to6) this.j;
                    r81 r81Var = (r81) obj2;
                    m4w m4wVar = r81Var.p.a;
                    zjp zjpVar = new zjp(r81Var, to6Var, b2);
                    this.i = true;
                    if (m4w.m(m4wVar, zjpVar, this) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z25) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (!z26) {
                    hzg.W(obj);
                    bvt bvtVar = (bvt) this.j;
                    xut xutVar = bvtVar.e;
                    if (xutVar == null) {
                        Intrinsics.l("connectionManager");
                        throw null;
                    }
                    tqg tqgVar = new tqg(bvtVar, (String[]) obj2, z8 ? 1 : 0, (byte) 25);
                    this.i = true;
                    if (xutVar.f.j0(false, tqgVar, this) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z26) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 13:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (z27) {
                    if (z27) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                hys hysVar = (hys) this.j;
                this.i = true;
                Object objK2 = ln1.K0((io6) hysVar.d, new jit(hysVar, (List) obj2, z9 ? 1 : 0, b3), this);
                return objK2 == vo6Var14 ? vo6Var14 : objK2;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (!z28) {
                    hzg.W(obj);
                    ycd ycdVar = (ycd) this.j;
                    jit jitVar2 = new jit((Continuation) (z10 ? 1 : 0), obj2, (byte) 11);
                    this.i = true;
                    if (uq50.r(ycdVar, jitVar2, this) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (!z28) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 15:
                bju bjuVar = (bju) obj2;
                Map map = (Map) this.j;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                if (!z29) {
                    hzg.W(obj);
                    Collection collectionValues = map.values();
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj4 : collectionValues) {
                        if (hashSet.add(tos.a.b(((diu) obj4).getClass()))) {
                            arrayList3.add(obj4);
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        z3 = false;
                    } else {
                        Iterator it = arrayList3.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z3 = false;
                            } else if (((diu) it.next()) instanceof ciu) {
                                z3 = true;
                            }
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            if (((diu) it2.next()) instanceof biu) {
                                b4 = 1;
                            }
                        }
                    }
                    diu diuVar = (z3 && b4 == 0 && map.entrySet().size() == 1) ? (diu) ((Map.Entry) CollectionsKt.T(map.entrySet())).getValue() : aiu.a;
                    tfj.i(bjuVar.h, "SaveToListViewModel", "Persisting save action: " + diuVar, null, 12);
                    ky10 ky10Var = bjuVar.j;
                    this.i = true;
                    if (ky10Var.b(diuVar, this) == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (!z29) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 16:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z30 = this.i;
                if (!z30) {
                    hzg.W(obj);
                    e1s e1sVar = (e1s) this.j;
                    uju ujuVar = new uju(z11 ? 1 : 0, (SavedActivity) obj2, z5 ? 1 : 0);
                    this.i = true;
                    if (uq50.r(e1sVar, ujuVar, this) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (!z30) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 17:
                add addVar = (add) this.j;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z31 = this.i;
                if (!z31) {
                    hzg.W(obj);
                    dgd dgdVarC = ((qty) ((fmu) obj2).c).c();
                    this.j = null;
                    this.i = true;
                    if (uq50.B(addVar, dgdVarC, this) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z31) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 18:
                add addVar2 = (add) this.j;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z32 = this.i;
                if (!z32) {
                    hzg.W(obj);
                    String str5 = ((jpu) ((epu) obj2).h.b.getValue()).b;
                    this.j = null;
                    this.i = true;
                    if (addVar2.emit(str5, this) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (!z32) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z33 = this.i;
                if (!z33) {
                    hzg.W(obj);
                    this.i = true;
                    if (((epu) this.j).i.emit((vou) obj2, this) == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (!z33) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 20:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z34 = this.i;
                if (!z34) {
                    hzg.W(obj);
                    bq9 bq9Var = (bq9) this.j;
                    f = bq9Var.b ? -1.0f : 1.0f;
                    uzu uzuVar = ((nzu) obj2).O;
                    long jH = ge20.h(bq9Var.a, f);
                    this.i = true;
                    if (uzuVar.b(jH, false, this) == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (!z34) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 21:
                String str6 = (String) this.j;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z35 = this.i;
                if (!z35) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    r6v r6vVar = o6v.m;
                    if (((o6v) obj2).C6(str6, this) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (!z35) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 22:
                o8v o8vVar = (o8v) this.j;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z36 = this.i;
                if (!z36) {
                    hzg.W(obj);
                    this.i = true;
                    objA4 = o8vVar.d.a((hk8) obj2, this);
                    if (objA4 == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (!z36) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objA4 = obj;
                }
                xj8 xj8Var = (xj8) objA4;
                if (xj8Var instanceof vj8) {
                    o8vVar.e.a((vj8) xj8Var);
                }
                return Unit.a;
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z37 = this.i;
                if (!z37) {
                    hzg.W(obj);
                    tq4 tq4Var = (tq4) this.j;
                    sq4 sq4VarJ = uwm.J((vf1) obj2);
                    this.i = true;
                    i31 i31Var = ((h31) tq4Var).a;
                    if (sq4VarJ == null) {
                        zvz.C(i31Var.a());
                    } else {
                        i31Var.a().setPrimaryClip(sq4VarJ.a());
                    }
                    if (Unit.a == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (!z37) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 24:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z38 = this.i;
                if (!z38) {
                    hzg.W(obj);
                    ycd ycdVar2 = (ycd) this.j;
                    jit jitVar3 = new jit((Continuation) (z12 ? 1 : 0), obj2, (byte) 18);
                    this.i = true;
                    if (uq50.r(ycdVar2, jitVar3, this) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (!z38) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vjv vjvVar = (vjv) obj2;
                e6x e6xVar9 = vjvVar.l;
                e6x e6xVar10 = vjvVar.n;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z39 = this.i;
                Continuation continuation = null;
                if (!z39) {
                    hzg.W(obj);
                    nkv nkvVar2 = (nkv) e6xVar10.getValue();
                    if (nkvVar2 == null) {
                        vjv.F6(vjvVar);
                        return Unit.a;
                    }
                    long jA = nkvVar2.a();
                    ao6 ao6Var = vjvVar.c;
                    this.j = null;
                    this.i = true;
                    objK0 = ln1.K0(ao6Var.e, new wc1(ao6Var, jA, continuation, (byte) 1), this);
                    if (objK0 == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (!z39) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objK0 = obj;
                }
                hjv hjvVar = (hjv) objK0;
                if (hjvVar instanceof gjv) {
                    nkv nkvVar3 = (nkv) e6xVar10.getValue();
                    if (nkvVar3 != null) {
                        long jA2 = nkvVar3.a();
                        xcj xcjVar = vjvVar.h;
                        Object value8 = e6xVar10.getValue();
                        mkv mkvVar = value8 instanceof mkv ? (mkv) value8 : null;
                        xcj.c(xcjVar, mkvVar != null ? Long.valueOf(mkvVar.b) : null, jA2, iy5.Coros);
                        e6xVar10.l(null);
                    }
                    ln1.f0(a930.G(vjvVar), null, null, new tjv(vjvVar, continuation, z6 ? 1 : 0), 3);
                    do {
                        value5 = e6xVar9.getValue();
                        ijvVar = new ijv(ikv.a);
                        ((wjv) value5).getClass();
                    } while (!e6xVar9.k(value5, new wjv(ijvVar)));
                } else if (hjvVar == fjv.BadRequestFromCoros) {
                    do {
                        value4 = e6xVar9.getValue();
                        ((wjv) value4).getClass();
                    } while (!e6xVar9.k(value4, new wjv(njv.b)));
                } else {
                    if (!(hjvVar instanceof fjv)) {
                        k530.a();
                        return null;
                    }
                    vjv.F6(vjvVar);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                blv blvVar = (blv) obj2;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z40 = this.i;
                if (!z40) {
                    hzg.W(obj);
                    nkv nkvVar4 = (nkv) blvVar.o.getValue();
                    if (nkvVar4 == null) {
                        blv.C6(blvVar, "no route captured before auth", null, 5);
                        return Unit.a;
                    }
                    wde wdeVar = blvVar.c;
                    long jA3 = nkvVar4.a();
                    this.j = nkvVar4;
                    this.i = true;
                    objD2 = wdeVar.d(jA3, this);
                    if (objD2 == vo6Var27) {
                        return vo6Var27;
                    }
                    nkvVar = nkvVar4;
                } else {
                    if (!z40) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    nkvVar = (nkv) this.j;
                    hzg.W(obj);
                    objD2 = obj;
                }
                ide ideVar = (ide) objD2;
                if (ideVar != null) {
                    if (ideVar instanceof gde) {
                        xcj xcjVar2 = blvVar.g;
                        mkv mkvVar2 = nkvVar instanceof mkv ? (mkv) nkvVar : null;
                        xcj.c(xcjVar2, mkvVar2 != null ? new Long(mkvVar2.b) : null, nkvVar.a(), iy5.Garmin);
                        blvVar.k.b(ykv.a);
                        e6x e6xVar11 = blvVar.m;
                        do {
                            value6 = e6xVar11.getValue();
                            pkvVar = new pkv(jkv.a);
                            ((clv) value6).getClass();
                        } while (!e6xVar11.k(value6, new clv(pkvVar)));
                    } else if (ideVar instanceof fde) {
                        blv.C6(blvVar, "course upload failed", null, 5);
                    } else if (ideVar instanceof hde) {
                        blv.C6(blvVar, "course upload rejected as too large", null, 4);
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z41 = this.i;
                try {
                    if (!z41) {
                        hzg.W(obj);
                        krv krvVar = orv.e;
                        Context context = ((orv) this.j).a;
                        dgh[] dghVarArr = krv.a;
                        krvVar.getClass();
                        k98 k98Var = (k98) orv.f.getValue(context, krv.a[0]);
                        nui nuiVar = new nui((String) obj2, z13 ? 1 : 0, z7 ? 1 : 0);
                        this.i = true;
                        if (jq6.x(k98Var, nuiVar, this) == vo6Var28) {
                            return vo6Var28;
                        }
                    } else {
                        if (!z41) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    break;
                } catch (IOException e) {
                    Log.w("FirebaseSessionsRepo", "Failed to update session Id: " + e);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ArrayList arrayList4 = (ArrayList) obj2;
                zdk zdkVar = (zdk) this.j;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                boolean z42 = this.i;
                if (!z42) {
                    hzg.W(obj);
                    r4d r4dVar = r4d.a;
                    this.i = true;
                    objB = r4dVar.b(this);
                    if (objB == vo6Var29) {
                        return vo6Var29;
                    }
                } else {
                    if (!z42) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB = obj;
                }
                Map map2 = (Map) objB;
                if (map2.isEmpty()) {
                    Log.d("SessionLifecycleClient", "Sessions SDK did not have any dependent SDKs register as dependencies. Events will not be sent.");
                } else {
                    Collection collectionValues2 = map2.values();
                    if ((collectionValues2 instanceof Collection) && collectionValues2.isEmpty()) {
                        Log.d("SessionLifecycleClient", "Data Collection is disabled for all subscribers. Skipping this Event");
                    } else {
                        Iterator it3 = collectionValues2.iterator();
                        while (it3.hasNext()) {
                            if (((up6) it3.next()).a.p()) {
                                for (Message message : CollectionsKt.B0(CollectionsKt.S(iz4.l(zdk.n(2, arrayList4), zdk.n(1, arrayList4))), new y0o((byte) 27))) {
                                    if (((Messenger) zdkVar.c) != null) {
                                        try {
                                            Log.d("SessionLifecycleClient", "Sending lifecycle " + message.what + " to service");
                                            Messenger messenger = (Messenger) zdkVar.c;
                                            if (messenger != null) {
                                                messenger.send(message);
                                            }
                                        } catch (RemoteException e2) {
                                            Log.w("SessionLifecycleClient", "Unable to deliver message: " + message.what, e2);
                                            zdkVar.E(message);
                                        }
                                    } else {
                                        zdkVar.E(message);
                                    }
                                }
                            }
                        }
                        Log.d("SessionLifecycleClient", "Data Collection is disabled for all subscribers. Skipping this Event");
                    }
                }
                return Unit.a;
            default:
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                boolean z43 = this.i;
                if (!z43) {
                    hzg.W(obj);
                    thc thcVar = ((ntv) this.j).a;
                    x3b x3bVar = (x3b) obj2;
                    x5b x5bVar = x3bVar.d;
                    if (x5bVar != null) {
                        LinkedHashMap linkedHashMap2 = x5bVar.a;
                        nn3.Companion.getClass();
                        cd20Var = (cd20) linkedHashMap2.get(mn3.a());
                        if (cd20Var == null) {
                            cd20Var = x3bVar.c;
                        }
                    } else {
                        cd20Var = x3bVar.c;
                    }
                    this.i = true;
                    if (thcVar.e(x3bVar, cd20Var, this) == vo6Var30) {
                        return vo6Var30;
                    }
                } else {
                    if (!z43) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g5t(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g5t(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }
}
