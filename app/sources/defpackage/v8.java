package defpackage;

import android.content.Context;
import android.location.Location;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.homepage.c;
import com.qazaqtour.qazaqtour.ui.homepage.hybrid.compose.ExploreFragment;
import com.qazaqtour.qazaqtour.ui.map.MapPageContext;
import com.qazaqtour.model.MapIdentifier;
import com.qazaqtour.model.filter.Filter;
import com.appsflyer.AdRevenueScheme;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v8 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v8(Object obj, Object obj2, Continuation continuation, byte b) {
        super(3, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
    }

    private final Object b(Object obj) {
        bad badVar = (bad) this.l;
        add addVar = (add) this.j;
        Object obj2 = this.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            i43 i43Var = (i43) obj2;
            tfj.i(badVar.b.a(), "FlexMapLayerStateContainer", "base layer style: " + i43Var, null, 12);
            nw3 nw3VarI = cn1.i(badVar.c.c(i43Var, null).w(badVar.d));
            this.j = null;
            this.k = null;
            this.i = true;
            if (uq50.B(addVar, nw3VarI, this) == vo6Var) {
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
    }

    private final Object e(Object obj) {
        add addVar = (add) this.j;
        Object obj2 = this.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        Continuation continuation = null;
        if (!z) {
            hzg.W(obj);
            ycd cguVar = ((Boolean) obj2).booleanValue() ? new cgu(new ia(this.l, continuation, (byte) 22)) : new gv6(nac.e.a, (byte) 2);
            this.j = null;
            this.k = null;
            this.i = true;
            if (uq50.B(addVar, cguVar, this) == vo6Var) {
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
    }

    private final Object f(Object obj) {
        add addVar = (add) this.j;
        Object obj2 = this.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            ycd gv6Var = ((Boolean) obj2).booleanValue() ? (ycd) ((s7c) this.l).invoke() : new gv6(null, (byte) 2);
            this.j = null;
            this.k = null;
            this.i = true;
            if (uq50.B(addVar, gv6Var, this) == vo6Var) {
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
    }

    private final Object g(Object obj) {
        ycd s4jVar;
        hoe hoeVar = (hoe) this.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            add addVar = (add) this.j;
            int i = eoe.a[((opa) this.k).ordinal()];
            if (i == 1) {
                q5l q5lVar = hoeVar.d;
                s4jVar = new s4j(q5lVar.a.getData(), q5lVar, (byte) 8);
            } else {
                if (i != 2) {
                    k530.a();
                    return null;
                }
                s4jVar = new ucb(hoeVar.c.a(), hoeVar, (byte) 16);
            }
            this.j = null;
            this.k = null;
            this.i = true;
            if (uq50.B(addVar, s4jVar, this) == vo6Var) {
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
    }

    private final Object h(Object obj) {
        add addVar = (add) this.j;
        Object obj2 = this.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            nw3 nw3VarI = cn1.i(((azj) ((skd) this.l).c).b((MapIdentifier) obj2));
            this.j = null;
            this.k = null;
            this.i = true;
            if (uq50.B(addVar, nw3VarI, this) == vo6Var) {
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
    }

    private final Object j(Object obj) {
        ycd ycdVarC;
        vhi vhiVar = (vhi) this.l;
        add addVar = (add) this.j;
        Object obj2 = this.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        byte b = 1;
        Continuation continuation = null;
        if (!z) {
            hzg.W(obj);
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            if (!zBooleanValue) {
                ycdVarC = new gv6(null, (byte) 2);
            } else {
                if (!zBooleanValue) {
                    k530.a();
                    return null;
                }
                ycdVarC = ued.c(new ced(new qm(((faj) vhiVar.c).a((io6) vhiVar.g, "GpsStatusStateContainer"), vhiVar, new xi50((byte) 2), (byte) 10), new c2f(vhiVar, continuation, b)), new y2f(3, null));
            }
            this.j = null;
            this.k = null;
            this.i = true;
            if (uq50.B(addVar, ycdVarC, this) == vo6Var) {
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
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        Object obj4 = this.l;
        switch (b) {
            case 0:
                v8 v8Var = new v8((Continuation) obj3, obj4, (byte) 0);
                v8Var.j = (add) obj;
                v8Var.k = obj2;
                return v8Var.invokeSuspend(Unit.a);
            case 1:
                v8 v8Var2 = new v8((Continuation) obj3, obj4, (byte) 1);
                v8Var2.j = (add) obj;
                v8Var2.k = obj2;
                return v8Var2.invokeSuspend(Unit.a);
            case 2:
                v8 v8Var3 = new v8((Continuation) obj3, obj4, (byte) 2);
                v8Var3.j = (add) obj;
                v8Var3.k = obj2;
                return v8Var3.invokeSuspend(Unit.a);
            case 3:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                v8 v8Var4 = new v8((ppy) this.k, (bv) obj4, (Continuation) obj3, (byte) 3);
                v8Var4.i = zBooleanValue;
                v8Var4.j = (t60) obj2;
                return v8Var4.invokeSuspend(Unit.a);
            case 4:
                v8 v8Var5 = new v8((Continuation) obj3, obj4, (byte) 4);
                v8Var5.j = (add) obj;
                v8Var5.k = obj2;
                return v8Var5.invokeSuspend(Unit.a);
            case 5:
                v8 v8Var6 = new v8((Continuation) obj3, obj4, (byte) 5);
                v8Var6.j = (add) obj;
                v8Var6.k = obj2;
                return v8Var6.invokeSuspend(Unit.a);
            case 6:
                v8 v8Var7 = new v8((s36) this.k, (q11) obj4, (Continuation) obj3, (byte) 6);
                v8Var7.j = (z11) obj;
                return v8Var7.invokeSuspend(Unit.a);
            case 7:
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                v8 v8Var8 = new v8((zq1) this.k, (MapPageContext) obj4, (Continuation) obj3, (byte) 7);
                v8Var8.j = (p7k) obj;
                v8Var8.i = zBooleanValue2;
                return v8Var8.invokeSuspend(Unit.a);
            case 8:
                v8 v8Var9 = new v8((Continuation) obj3, obj4, (byte) 8);
                v8Var9.j = (add) obj;
                v8Var9.k = obj2;
                return v8Var9.invokeSuspend(Unit.a);
            case 9:
                v8 v8Var10 = new v8((Continuation) obj3, obj4, (byte) 9);
                v8Var10.j = (add) obj;
                v8Var10.k = (Object[]) obj2;
                return v8Var10.invokeSuspend(Unit.a);
            case 10:
                v8 v8Var11 = new v8((Continuation) obj3, obj4, (byte) 10);
                v8Var11.j = (add) obj;
                v8Var11.k = obj2;
                return v8Var11.invokeSuspend(Unit.a);
            case 11:
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                v8 v8Var12 = new v8((ho3) this.k, (lg4) obj4, (Continuation) obj3, (byte) 11);
                v8Var12.j = (ed) obj;
                v8Var12.i = zBooleanValue3;
                return v8Var12.invokeSuspend(Unit.a);
            case 12:
                v8 v8Var13 = new v8(obj4, (Continuation) obj3, (byte) 12);
                v8Var13.j = (add) obj;
                v8Var13.k = (Throwable) obj2;
                return v8Var13.invokeSuspend(Unit.a);
            case 13:
                v8 v8Var14 = new v8((Continuation) obj3, (la5) obj4, HttpConstants.CR);
                v8Var14.j = (add) obj;
                v8Var14.k = obj2;
                return v8Var14.invokeSuspend(Unit.a);
            case 14:
                v8 v8Var15 = new v8((Continuation) obj3, obj4, (byte) 14);
                v8Var15.j = (add) obj;
                v8Var15.k = obj2;
                return v8Var15.invokeSuspend(Unit.a);
            case 15:
                v8 v8Var16 = new v8(obj4, (Continuation) obj3, (byte) 15);
                v8Var16.j = (bg7) obj;
                v8Var16.k = (lqq) obj2;
                return v8Var16.invokeSuspend(Unit.a);
            case 16:
                v8 v8Var17 = new v8(obj4, (Continuation) obj3, (byte) 16);
                v8Var17.j = (p1a) obj;
                v8Var17.k = (n3l) obj2;
                return v8Var17.invokeSuspend(Unit.a);
            case 17:
                v8 v8Var18 = new v8((Continuation) obj3, obj4, (byte) 17);
                v8Var18.j = (add) obj;
                v8Var18.k = obj2;
                return v8Var18.invokeSuspend(Unit.a);
            case 18:
                v8 v8Var19 = new v8((Continuation) obj3, obj4, (byte) 18);
                v8Var19.j = (add) obj;
                v8Var19.k = obj2;
                return v8Var19.invokeSuspend(Unit.a);
            case 19:
                v8 v8Var20 = new v8((Continuation) obj3, obj4, (byte) 19);
                v8Var20.j = (add) obj;
                v8Var20.k = obj2;
                return v8Var20.invokeSuspend(Unit.a);
            case 20:
                v8 v8Var21 = new v8(obj4, (Continuation) obj3, (byte) 20);
                v8Var21.j = (add) obj;
                v8Var21.k = (Throwable) obj2;
                return v8Var21.invokeSuspend(Unit.a);
            case 21:
                v8 v8Var22 = new v8((Continuation) obj3, obj4, (byte) 21);
                v8Var22.j = (add) obj;
                v8Var22.k = (Object[]) obj2;
                return v8Var22.invokeSuspend(Unit.a);
            case 22:
                v8 v8Var23 = new v8((Continuation) obj3, obj4, (byte) 22);
                v8Var23.j = (add) obj;
                v8Var23.k = obj2;
                return v8Var23.invokeSuspend(Unit.a);
            case 23:
                v8 v8Var24 = new v8((Continuation) obj3, obj4, (byte) 23);
                v8Var24.j = (add) obj;
                v8Var24.k = obj2;
                return v8Var24.invokeSuspend(Unit.a);
            case 24:
                v8 v8Var25 = new v8((Continuation) obj3, obj4, (byte) 24);
                v8Var25.j = (add) obj;
                v8Var25.k = obj2;
                return v8Var25.invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                v8 v8Var26 = new v8((Continuation) obj3, obj4, (byte) 25);
                v8Var26.j = (add) obj;
                v8Var26.k = obj2;
                return v8Var26.invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                v8 v8Var27 = new v8((Continuation) obj3, obj4, (byte) 26);
                v8Var27.j = (add) obj;
                v8Var27.k = obj2;
                return v8Var27.invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                v8 v8Var28 = new v8((Continuation) obj3, obj4, (byte) 27);
                v8Var28.j = (add) obj;
                v8Var28.k = obj2;
                return v8Var28.invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                v8 v8Var29 = new v8((Continuation) obj3, obj4, (byte) 28);
                v8Var29.j = (add) obj;
                v8Var29.k = obj2;
                return v8Var29.invokeSuspend(Unit.a);
            default:
                v8 v8Var30 = new v8(obj4, (Continuation) obj3, (byte) 29);
                v8Var30.j = (List) obj;
                v8Var30.k = (Pair) obj2;
                return v8Var30.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:338:0x0887  */
    /* JADX WARN: Code duplicated, block: B:556:0x088a A[SYNTHETIC] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        ycd dmVar;
        Continuation continuation;
        ycd gv6Var;
        tfg tfgVarC0;
        ho3 ho3Var;
        ArrayList arrayList;
        String strL;
        int i;
        tg4 qg4Var;
        List listJ;
        Object objY;
        int i2;
        ycd gv6Var2;
        Object objB;
        byte b = this.h;
        byte b2 = 5;
        byte b3 = 7;
        byte b4 = 19;
        char c = 16;
        byte b5 = 8;
        boolean z = false;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                b9 b9Var = (b9) obj2;
                add addVar = (add) this.j;
                Object obj3 = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ((Number) obj3).intValue();
                    ced cedVar = new ced(new a9(b9Var.e.a(((Number) b9Var.g.getValue()).longValue(), tmp.Accessibility), b9Var, (byte) 0), new e0(b9Var, null, (byte) 3));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar, cedVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                add addVar2 = (add) this.j;
                Object obj4 = this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    dd ddVar = (dd) obj4;
                    a9 a9Var = new a9(new tr(new cgu(new a47(ddVar.a.e + ddVar.b.e > 0, ((id) obj2).c, (Continuation) null)), (byte) 12), ddVar, (byte) 1);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar2, a9Var, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                add addVar3 = (add) this.j;
                Object obj5 = this.k;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    yrj yrjVar = (yrj) obj5;
                    asj asjVar = ((of) obj2).j;
                    if (asjVar != null) {
                        yrjVar.getClass();
                        dmVar = cn1.i(((jb6) asjVar).b(yrjVar.b()));
                    } else {
                        dmVar = new dm(new nsy[0], c);
                    }
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar3, dmVar, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                ppy ppyVar = (ppy) this.k;
                boolean z5 = this.i;
                t60 t60Var = (t60) this.j;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!z5) {
                    return new cv(ppyVar, 1);
                }
                IntRange intRangeL = ixr.l(0, 2);
                bv bvVar = (bv) obj2;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, intRangeL));
                Iterator it = intRangeL.iterator();
                while (((oug) it).d) {
                    ((hug) it).nextInt();
                    bvVar.d.getClass();
                    t60Var.getClass();
                    no noVar = new no((byte) 0);
                    h70 h70Var = t60Var.g.a;
                    String str = h70Var.d;
                    if (str != null) {
                        noVar.e1(AdRevenueScheme.COUNTRY, chg.H(str));
                    }
                    String str2 = h70Var.b;
                    if (str2 != null) {
                        noVar.e1("city", chg.H(str2));
                    }
                    String str3 = h70Var.f;
                    if (str3 != null) {
                        noVar.e1("state", chg.H(str3));
                    }
                    noVar.e1("is_nps", "0");
                    a80 a80VarG = t60Var.g();
                    List list = a80VarG.a;
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((z60) it2.next()).g);
                    }
                    noVar.f1(ggz.ACTIVITY, arrayList3);
                    List list2 = a80VarG.b;
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        arrayList4.add(((b70) it3.next()).g);
                    }
                    noVar.f1(ggz.FEATURE, arrayList4);
                    arrayList2.add(new oo(noVar));
                }
                return new cv(isg.c0(arrayList2), ppyVar);
            case 4:
                ty tyVar = (ty) obj2;
                add addVar4 = (add) this.j;
                Object obj6 = this.k;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    ((Number) obj6).intValue();
                    iop iopVar = tyVar.e;
                    long jLongValue = ((Number) tyVar.i.getValue()).longValue();
                    Continuation continuation2 = null;
                    ced cedVar2 = new ced(new a9(iopVar.a.q(jLongValue, new xtf(iopVar, jLongValue, continuation2, (byte) 1), new ynp(iopVar, jLongValue, null), new znp(iopVar, jLongValue, continuation2, (byte) 0)), tyVar, (byte) 4), new e0(tyVar, continuation2, (byte) 15));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar4, cedVar2, this) == vo6Var5) {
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
            case 5:
                f90 f90Var = (f90) obj2;
                add addVar5 = (add) this.j;
                Object obj7 = this.k;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    if (((Boolean) obj7).booleanValue()) {
                        byte b6 = 0;
                        continuation = null;
                        gv6Var = new nfd(f90Var.i, new qm(new x80(), j740.v(new a90(oo3.r(((pcz) f90Var.c).H), b6)), new fd(3, continuation, (byte) 2), b2), new d90(f90Var, continuation, b6));
                    } else {
                        continuation = null;
                        gv6Var = new gv6(y9a.b, (byte) 2);
                    }
                    this.j = continuation;
                    this.k = continuation;
                    this.i = true;
                    if (uq50.B(addVar5, gv6Var, this) == vo6Var6) {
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
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    z11 z11Var = (z11) this.j;
                    s36 s36Var = (s36) this.k;
                    o1 o1Var = new o1((q11) obj2, z11Var, b5);
                    this.i = true;
                    if (s36Var.invoke(o1Var, this) == vo6Var7) {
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
            case 7:
                p7k p7kVar = (p7k) this.j;
                boolean z9 = this.i;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((zq1) this.k).U5(p7kVar, z9, (MapPageContext) obj2);
                return Unit.a;
            case 8:
                add addVar6 = (add) this.j;
                Object obj8 = this.k;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    pph pphVar = (pph) obj8;
                    ycd gv6Var3 = pphVar != null ? new gv6(new zy1(pphVar), (byte) 2) : ((ky1) obj2).L;
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar6, gv6Var3, this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 9:
                ky1 ky1Var = (ky1) obj2;
                add addVar7 = (add) this.j;
                Object[] objArr = (Object[]) this.k;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    Object obj9 = objArr[0];
                    Object obj10 = objArr[1];
                    Object obj11 = objArr[2];
                    Object obj12 = objArr[3];
                    Object obj13 = objArr[4];
                    Object obj14 = objArr[5];
                    Object obj15 = objArr[6];
                    Object obj16 = objArr[7];
                    Object obj17 = objArr[8];
                    boolean zBooleanValue = ((Boolean) objArr[9]).booleanValue();
                    jph jphVar = (jph) obj17;
                    Pair pair = (Pair) obj16;
                    rio rioVar = (rio) obj15;
                    n3l n3lVar = (n3l) obj14;
                    boolean zBooleanValue2 = ((Boolean) obj12).booleanValue();
                    tfg tfgVar = (tfg) obj11;
                    double d = ((qt8) obj9).a;
                    cw8 cw8Var = (cw8) pair.b;
                    bw8 bw8Var = (bw8) pair.c;
                    cz1 cz1Var = ky1Var.d;
                    ax1 ax1Var = (ax1) ky1Var.w.getValue();
                    ycd ycdVar = ky1Var.H;
                    cz1Var.getClass();
                    tfgVar.getClass();
                    ax1Var.getClass();
                    rioVar.getClass();
                    ycdVar.getClass();
                    yy1 yy1Var = new yy1((float) d, tfgVar, ax1Var, zBooleanValue2, !zBooleanValue, (wy1) obj13, (rs1) obj10, n3lVar, rioVar, cw8Var, bw8Var, jphVar, ycdVar);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar7.emit(yy1Var, this) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    add addVar8 = (add) this.j;
                    ufl uflVar = new ufl((mr4) obj2, (p0p) this.k);
                    this.i = true;
                    if (addVar8.emit(uflVar, this) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 11:
                lg4 lg4Var = (lg4) obj2;
                ed edVar = (ed) this.j;
                boolean z13 = this.i;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ho3 ho3Var2 = (ho3) this.k;
                List listJ2 = z13 ? iz4.j(edVar.c, edVar.a, edVar.b) : iz4.j(edVar.c, edVar.b, edVar.a);
                ws10 ws10Var = lg4Var.f.a.k;
                ws10Var.getClass();
                long jP = ws10Var.p();
                d7s d7sVarG = ((r7s) lg4Var.d).g();
                boolean z14 = (d7sVarG == null || (d7sVarG.b == 0 && d7sVarG.a == 0)) ? false : true;
                listJ2.getClass();
                List list3 = listJ2;
                Iterator it4 = list3.iterator();
                int i3 = 0;
                while (it4.hasNext()) {
                    i3 += ((ad) it4.next()).e;
                }
                boolean z15 = i3 == 0;
                if (z15) {
                    tfgVarC0 = isg.H(new wg4[0]);
                } else {
                    ArrayList arrayList5 = new ArrayList(jz4.q(10, list3));
                    Iterator it5 = list3.iterator();
                    while (it5.hasNext()) {
                        ad adVar = (ad) it5.next();
                        z8v z8vVar = adVar.b;
                        bpy bpyVar = new bpy(adVar.a);
                        List<cd> list4 = adVar.c;
                        ArrayList arrayList6 = new ArrayList();
                        for (cd cdVar : list4) {
                            Context context = ho3Var2.c;
                            if (cdVar instanceof bd) {
                                bd bdVar = (bd) cdVar;
                                bhv bhvVar = bdVar.c;
                                apy apyVarF = dpy.f(bdVar.a);
                                String str4 = bdVar.b;
                                if (str4.length() <= 0) {
                                    str4 = null;
                                }
                                ho3Var = ho3Var2;
                                apy apyVar = str4 != null ? new apy(str4) : null;
                                if (bhvVar instanceof zgv) {
                                    long j = ((zgv) bhvVar).b;
                                    listJ = iz4.j(obq.d(j, context), obq.f(context, Long.valueOf(j)));
                                } else {
                                    if (!(bhvVar instanceof ahv)) {
                                        k530.a();
                                        return null;
                                    }
                                    long j2 = ((ahv) bhvVar).b;
                                    ydg ydgVar = obq.a;
                                    heg hegVar = heg.c;
                                    ri1.a.getClass();
                                    listJ = iz4.j(obq.j(j2, hegVar, ri1.a(context), z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=")), obq.f(context, Long.valueOf(j2)));
                                }
                                sg4 sg4Var = new sg4(apyVarF, apyVar, ho3.e(listJ), bhvVar);
                                arrayList = arrayList6;
                                qg4Var = sg4Var;
                                if (qg4Var != null) {
                                    arrayList.add(qg4Var);
                                }
                                arrayList6 = arrayList;
                                it5 = it5;
                                z8vVar = z8vVar;
                                bpyVar = bpyVar;
                                ho3Var2 = ho3Var;
                            } else {
                                ho3Var = ho3Var2;
                                it5 = it5;
                                ArrayList arrayList7 = arrayList6;
                                z8vVar = z8vVar;
                                bpyVar = bpyVar;
                                if (cdVar instanceof xc) {
                                    xc xcVar = (xc) cdVar;
                                    ngv ngvVar = xcVar.c;
                                    apy apyVarF2 = dpy.f(xcVar.a);
                                    String str5 = xcVar.b;
                                    if (str5.length() <= 0) {
                                        str5 = null;
                                    }
                                    apy apyVar2 = str5 != null ? new apy(str5) : null;
                                    boolean z16 = ngvVar instanceof lgv;
                                    if (z16) {
                                        strL = hj30.L(context, ((lgv) ngvVar).b, jP);
                                    } else {
                                        if (!(ngvVar instanceof kgv)) {
                                            if (ngvVar instanceof mgv) {
                                                strL = null;
                                            } else {
                                                k530.a();
                                            }
                                            return null;
                                        }
                                        strL = hj30.L(context, 1000L, jP);
                                    }
                                    tfg tfgVarE = ho3.e(a.c(strL));
                                    if (ngvVar instanceof kgv) {
                                        i = R.drawable.ic_heart_with_background_gray;
                                    } else if (z16) {
                                        i = R.drawable.ic_list_with_background_gray;
                                    } else {
                                        if (!(ngvVar instanceof mgv)) {
                                            k530.a();
                                            return null;
                                        }
                                        i = R.drawable.ic_map_with_background_gray;
                                    }
                                    arrayList = arrayList7;
                                    qg4Var = new qg4(apyVarF2, apyVar2, tfgVarE, Integer.valueOf(i), ngvVar, jP);
                                } else {
                                    arrayList = arrayList7;
                                    qg4Var = Intrinsics.f(cdVar, yc.a) ? rg4.a : null;
                                }
                                if (qg4Var != null) {
                                    arrayList.add(qg4Var);
                                }
                                arrayList6 = arrayList;
                                it5 = it5;
                                z8vVar = z8vVar;
                                bpyVar = bpyVar;
                                ho3Var2 = ho3Var;
                            }
                        }
                        ho3 ho3Var3 = ho3Var2;
                        Iterator it6 = it5;
                        z8v z8vVar2 = z8vVar;
                        bpy bpyVar2 = bpyVar;
                        tfg tfgVarC1 = isg.c0(arrayList6);
                        boolean z17 = adVar.d;
                        ArrayList arrayList8 = new ArrayList();
                        for (Object obj18 : list4) {
                            if (obj18 instanceof zc) {
                                arrayList8.add(obj18);
                            }
                        }
                        zc zcVar = (zc) CollectionsKt.firstOrNull(arrayList8);
                        arrayList5.add(new wg4(z8vVar2, bpyVar2, tfgVarC1, z17, zcVar != null ? zcVar.a : null));
                        ho3Var2 = ho3Var3;
                        it5 = it6;
                    }
                    ArrayList arrayList9 = new ArrayList();
                    for (Object obj19 : arrayList5) {
                        wg4 wg4Var = (wg4) obj19;
                        if (!wg4Var.c.b.isEmpty() || wg4Var.e != null) {
                            arrayList9.add(obj19);
                        }
                    }
                    tfgVarC0 = isg.c0(arrayList9);
                }
                return new xg4(tfgVarC0, z15, z14);
            case 12:
                add addVar9 = (add) this.j;
                Throwable th = (Throwable) this.k;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    tfj.k(((ofy) ((ov9) obj2).e).a(), "CheckFor1pProfileContent", "Error checking for 1P profile content", th, null, null, 24);
                    Boolean bool = Boolean.TRUE;
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar9.emit(bool, this) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z18) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 13:
                la5 la5Var = (la5) obj2;
                add addVar10 = (add) this.j;
                Object obj20 = this.k;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    i710 i710Var = la5Var.h;
                    w2l w2lVar = w2l.h;
                    ox50 ox50Var = la5Var.g;
                    sb60 sb60Var = la5Var.m;
                    ox50Var.getClass();
                    sb60Var.getClass();
                    m35 m35Var = new m35((e35) obj20, (u35) ((kx7) ox50Var.c).get(), sb60Var);
                    mr4 mr4VarG = a930.G(la5Var);
                    o0p o0pVar = m35.d;
                    in3 in3Var = new in3(m35Var, b5);
                    o0pVar.getClass();
                    nfd nfdVarJ = r9j.J(i710Var, w2lVar, nw4.r(new eto(new gb1(in3Var, null, b3), o0pVar, null).e, mr4VarG));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar10, nfdVarJ, this) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z19) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 14:
                add addVar11 = (add) this.j;
                Object obj21 = this.k;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (!z20) {
                    hzg.W(obj);
                    a9 a9Var2 = new a9(((i27) obj2).c, (Location) obj21, b4);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar11, a9Var2, this) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (!z20) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 15:
                bg7 bg7Var = (bg7) this.j;
                lqq lqqVar = (lqq) this.k;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    int i4 = dh7.g;
                    if (((dh7) obj2).b(bg7Var, lqqVar, this) == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (!z21) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 16:
                p1a p1aVar = (p1a) this.j;
                n3l n3lVar2 = (n3l) this.k;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    if (n3lVar2 == null) {
                        return p1aVar;
                    }
                    ko40 ko40Var = (ko40) ((w07) obj2).i;
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    objY = ko40Var.y(p1aVar, n3lVar2, this);
                    if (objY == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (!z22) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objY = obj;
                }
                return (p1a) objY;
            case 17:
                ExploreFragment exploreFragment = (ExploreFragment) obj2;
                add addVar12 = (add) this.j;
                Object obj22 = this.k;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    ((Boolean) obj22).getClass();
                    dgh[] dghVarArr = ExploreFragment.O;
                    wn7 wn7Var = new wn7(exploreFragment.X().d.c, b4);
                    m7i lifecycle = exploreFragment.getLifecycle();
                    lifecycle.getClass();
                    k7i k7iVar = k7i.STARTED;
                    k7iVar.getClass();
                    nw3 nw3VarP = a930.p(new s36(lifecycle, k7iVar, wn7Var, null));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar12, nw3VarP, this) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 18:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    add addVar13 = (add) this.j;
                    v30 v30Var = (v30) this.k;
                    ycd cguVar = v30Var != null ? new cgu(new q1((lgb) obj2, v30Var.a, null, (byte) 3)) : new gv6(null, (byte) 2);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar13, cguVar, this) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (!z24) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 19:
                add addVar14 = (add) this.j;
                Object obj23 = this.k;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    List list5 = (List) obj23;
                    anc ancVar = ((ekb) obj2).m;
                    ancVar.getClass();
                    vxe vxeVar = (vxe) ancVar.c;
                    list5.getClass();
                    List list6 = list5;
                    ArrayList arrayList10 = new ArrayList();
                    for (Object obj24 : list6) {
                        if (obj24 instanceof s1o) {
                            arrayList10.add(obj24);
                        }
                    }
                    ArrayList arrayList11 = new ArrayList(jz4.q(10, arrayList10));
                    Iterator it7 = arrayList10.iterator();
                    while (it7.hasNext()) {
                        arrayList11.add(((s1o) it7.next()).a);
                    }
                    ArrayList arrayList12 = new ArrayList();
                    for (Object obj25 : list6) {
                        boolean z26 = z;
                        if (obj25 instanceof r1o) {
                            arrayList12.add(obj25);
                        }
                        z = z26;
                    }
                    boolean z27 = z;
                    ArrayList arrayList13 = new ArrayList(jz4.q(10, arrayList12));
                    Iterator it8 = arrayList12.iterator();
                    while (it8.hasNext()) {
                        arrayList13.add(((r1o) it8.next()).a);
                    }
                    ArrayList arrayList14 = new ArrayList();
                    for (Object obj26 : list6) {
                        if (obj26 instanceof q1o) {
                            arrayList14.add(obj26);
                        }
                    }
                    ArrayList arrayList15 = new ArrayList(jz4.q(10, arrayList14));
                    for (Iterator it9 = arrayList14.iterator(); it9.hasNext(); it9 = it9) {
                        e60 e60Var = ((q1o) it9.next()).a;
                        d00 d00Var = e60Var.a;
                        long j3 = d00Var.a;
                        String strB = ((i51) ancVar.d).b(j3);
                        String str6 = d00Var.b;
                        int i5 = d00Var.c;
                        String str7 = d00Var.d;
                        i9p i9pVar = e60Var.b;
                        anc ancVar2 = ancVar;
                        nn9 nn9Var = i9pVar.b;
                        arrayList15.add(new u0o(new v6p(j3, strB, str6, i5, null, null, str7, false, t6p.c, new zcp(new pm9(yg8.e0(nn9Var), yg8.e0(nn9Var))), i9pVar.c, false)));
                        arrayList13 = arrayList13;
                        list6 = list6;
                        ancVar = ancVar2;
                    }
                    List list7 = list6;
                    ArrayList arrayList16 = arrayList13;
                    ArrayList arrayList17 = new ArrayList();
                    for (Object obj27 : list7) {
                        if (obj27 instanceof p1o) {
                            arrayList17.add(obj27);
                        }
                    }
                    ArrayList arrayList18 = new ArrayList(jz4.q(10, arrayList17));
                    for (Iterator it10 = arrayList17.iterator(); it10.hasNext(); it10 = it10) {
                        l22 l22Var = ((p1o) it10.next()).a;
                        k22 k22Var = l22Var.a;
                        long j4 = k22Var.a;
                        String str8 = k22Var.b;
                        String str9 = k22Var.c;
                        int i6 = k22Var.d;
                        nn9 nn9Var2 = l22Var.b;
                        arrayList18.add(new t0o(new qz1(j4, str8, str9, i6, new pm9(yg8.e0(nn9Var2), yg8.e0(nn9Var2)))));
                    }
                    ycd ycdVarA = !arrayList11.isEmpty() ? vxe.a(vxeVar, arrayList11, null, null, true, 14) : new gv6(y9a.b, (byte) 2);
                    if (arrayList16.isEmpty()) {
                        i2 = 2;
                        gv6Var2 = new gv6(y9a.b, (byte) 2);
                    } else {
                        gv6Var2 = vxe.a(vxeVar, arrayList16, null, null, true, 14);
                        i2 = 2;
                    }
                    Continuation continuation3 = null;
                    ay5 ay5Var = new ay5((Object) arrayList15, (Object) arrayList18, continuation3, (byte) 3);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    cn1.L(addVar14);
                    ycd[] ycdVarArr = new ycd[i2];
                    ycdVarArr[z27 ? 1 : 0] = ycdVarA;
                    ycdVarArr[1] = gv6Var2;
                    Object objH = ln1.H(addVar14, new ted((b4e) ay5Var, continuation3, (byte) 4), this, va6.e, ycdVarArr);
                    Object obj28 = objH;
                    if (objH != vo6.COROUTINE_SUSPENDED) {
                        obj28 = Unit.a;
                    }
                    Object obj29 = obj28;
                    if (obj28 != vo6.COROUTINE_SUSPENDED) {
                        obj29 = Unit.a;
                    }
                    if (obj29 == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (!z25) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 20:
                add addVar15 = (add) this.j;
                Throwable th2 = (Throwable) this.k;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (!z28) {
                    hzg.W(obj);
                    tfj.k(((laz) obj2).d, "ExploreOfflineSheetViewModel", "Error fetching offline results", th2, null, null, 24);
                    y9a y9aVar = y9a.b;
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar15.emit(y9aVar, this) == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (!z28) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 21:
                add addVar16 = (add) this.j;
                Object[] objArr2 = (Object[]) this.k;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                if (!z29) {
                    hzg.W(obj);
                    Object obj30 = objArr2[0];
                    Object obj31 = objArr2[1];
                    obj30.getClass();
                    boolean zIsFacebookConnected = ((wq10) obj30).isFacebookConnected();
                    obj31.getClass();
                    l36 l36Var = (l36) obj31;
                    dvg status = l36Var.getStatus();
                    n8c n8cVar = (n8c) obj2;
                    dvg status2 = l36Var.getStatus();
                    if (n8cVar.v) {
                        boolean z30 = status2 == dvg.DONE || status2 == dvg.IN_PROGRESS;
                        n8cVar.v = false;
                        if (z30) {
                            z = true;
                        }
                    }
                    sx10 sx10Var = new sx10(zIsFacebookConnected, status, z);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar16.emit(sx10Var, this) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (!z29) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 22:
                add addVar17 = (add) this.j;
                Object obj32 = this.k;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z31 = this.i;
                if (!z31) {
                    hzg.W(obj);
                    ((Number) obj32).intValue();
                    xdd xddVar = ((n8c) obj2).w;
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar17, xddVar, this) == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (!z31) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 23:
                return b(obj);
            case 24:
                return e(obj);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return f(obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return g(obj);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return h(obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return j(obj);
            default:
                List list8 = (List) this.j;
                Pair pair2 = (Pair) this.k;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z32 = this.i;
                if (!z32) {
                    hzg.W(obj);
                    sbb sbbVar = (sbb) pair2.b;
                    if (!((Boolean) pair2.c).booleanValue()) {
                        return y9a.b;
                    }
                    k1d k1dVar = ((c) obj2).u;
                    Filter filter = sbbVar.a;
                    this.j = list8;
                    this.k = null;
                    this.i = true;
                    objB = k1dVar.b(filter, this);
                    if (objB == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (!z32) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB = obj;
                }
                List list9 = (List) objB;
                list9.getClass();
                ArrayList<kw2> arrayList19 = new ArrayList();
                for (Object obj33 : list9) {
                    if (!((kw2) obj33).e().isEmpty()) {
                        arrayList19.add(obj33);
                    }
                }
                ArrayList arrayList20 = new ArrayList();
                for (kw2 kw2Var : arrayList19) {
                    ArrayList arrayListE = kw2Var.e();
                    ArrayList arrayList21 = new ArrayList(jz4.q(10, arrayListE));
                    Iterator it11 = arrayListE.iterator();
                    while (it11.hasNext()) {
                        arrayList21.add(new uq1(kw2Var, (vzc) it11.next()));
                    }
                    oz4.w(arrayList20, arrayList21);
                }
                tfg tfgVarC2 = isg.c0(CollectionsKt.B0(arrayList20, new lff((byte) 20)));
                List list10 = tfgVarC2.b;
                int iA = rjk.a(jz4.q(10, tfgVarC2));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA >= 16 ? iA : 16);
                for (Object obj34 : list10) {
                    linkedHashMap.put(((uq1) obj34).b.b(), obj34);
                }
                ArrayList arrayList22 = new ArrayList();
                Iterator it12 = list8.iterator();
                while (it12.hasNext()) {
                    uq1 uq1Var = (uq1) linkedHashMap.get(((uq1) it12.next()).b.b());
                    if (uq1Var != null) {
                        arrayList22.add(uq1Var);
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it13 = arrayList22.iterator();
                while (it13.hasNext()) {
                    linkedHashSet.add(((uq1) it13.next()).b.b());
                }
                ArrayList arrayList23 = new ArrayList();
                for (Object obj35 : list10) {
                    if (!linkedHashSet.contains(((uq1) obj35).b.b())) {
                        arrayList23.add(obj35);
                    }
                }
                return CollectionsKt.s0(arrayList22, arrayList23);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v8(Object obj, Continuation continuation, byte b) {
        super(3, continuation);
        this.h = b;
        this.l = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v8(Continuation continuation, Object obj, byte b) {
        super(3, continuation);
        this.h = b;
        this.l = obj;
    }
}
