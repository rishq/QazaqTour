package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oe6 extends lwx implements a4e {
    public String h;
    public d4y i;
    public dhb j;
    public re6 k;
    public qzi l;
    public List m;
    public q4i n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public byte s;
    public /* synthetic */ List t;
    public /* synthetic */ ld6 u;
    public /* synthetic */ z620 v;
    public final /* synthetic */ re6 w;
    public final /* synthetic */ Context x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe6(re6 re6Var, Context context, Continuation continuation) {
        super(4, continuation);
        this.w = re6Var;
        this.x = context;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        oe6 oe6Var = new oe6(this.w, this.x, (Continuation) obj4);
        oe6Var.t = (List) obj;
        oe6Var.u = (ld6) obj2;
        oe6Var.v = (z620) obj3;
        return oe6Var.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:116:0x029d  */
    /* JADX WARN: Code duplicated, block: B:118:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:119:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:123:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:127:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:136:0x0317  */
    /* JADX WARN: Code duplicated, block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0153  */
    /* JADX WARN: Code duplicated, block: B:97:0x01d5  */
    /* JADX WARN: Type inference failed for: r2v10, types: [d4y, dhb, java.util.List, ld6] */
    /* JADX WARN: Type inference failed for: r2v16, types: [d4y, dhb, java.util.List, ld6] */
    /* JADX WARN: Type inference failed for: r2v17, types: [d4y, dhb, java.util.List, ld6, q4i, qzi, re6, z620] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        String str;
        dhb dhbVar;
        boolean z;
        Object objT6;
        boolean z2;
        d4y d4yVar;
        boolean z3;
        boolean z4;
        int i;
        Object objA;
        List list;
        re6 re6Var;
        boolean zL;
        String str2;
        ?? r2;
        q4i q4iVar;
        Object objM6;
        q4i q4iVar2;
        String str3;
        re6 re6Var2;
        boolean z5;
        boolean z6;
        ?? r3;
        boolean z7;
        Object objF6;
        boolean z8;
        String str4;
        ArrayList arrayList;
        ArrayList arrayList2;
        e6x e6xVar;
        Object value;
        kg6 kg6Var;
        kg6 kg6Var2;
        re6 re6Var3 = this.w;
        ene eneVar = re6Var3.H;
        qzi qziVar = re6Var3.h;
        List list2 = this.t;
        ld6 ld6Var = this.u;
        z620 z620Var = this.v;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.s;
        Object obj2 = null;
        if (b == 0) {
            hzg.W(obj);
            ksw kswVar = ld6Var.a;
            str = ld6Var.b;
            boolean z9 = ld6Var.c;
            d4y d4yVar2 = ld6Var.d;
            dhbVar = ld6Var.e;
            z = ld6Var.f;
            if (qziVar != null) {
                if (qziVar instanceof nzi) {
                    kswVar = ksw.ORDER;
                } else if (qziVar instanceof pzi) {
                    if (kswVar == ksw.RECENTLY_ADDED) {
                        kswVar = ksw.NONE;
                    }
                } else if (!(qziVar instanceof czi) && !(qziVar instanceof yyi) && !(qziVar instanceof hzi) && !(qziVar instanceof fzi) && !(qziVar instanceof ozi) && !(qziVar instanceof kzi)) {
                    if (qziVar instanceof gzi) {
                        kswVar = ksw.NAME;
                    }
                }
                list2.getClass();
                this.t = null;
                this.u = null;
                this.v = z620Var;
                this.h = str;
                this.i = d4yVar2;
                this.j = dhbVar;
                this.o = z9;
                this.p = z;
                this.s = (byte) 1;
                objT6 = re6Var3.T6(list2, kswVar, this);
                if (objT6 != vo6Var) {
                    z2 = z9;
                    d4yVar = d4yVar2;
                }
                return vo6Var;
            }
            k530.a();
            return null;
        }
        if (b == 1) {
            boolean z10 = this.p;
            boolean z11 = this.o;
            dhb dhbVar2 = this.j;
            d4y d4yVar3 = this.i;
            String str5 = this.h;
            hzg.W(obj);
            dhbVar = dhbVar2;
            d4yVar = d4yVar3;
            str = str5;
            z2 = z11;
            z = z10;
            objT6 = obj;
        } else {
            if (b == 2) {
                int i2 = this.r;
                boolean z12 = this.p;
                boolean z13 = this.o;
                List list3 = this.m;
                qzi qziVar2 = this.l;
                re6Var = this.k;
                String str6 = this.h;
                hzg.W(obj);
                objA = obj;
                eneVar = eneVar;
                i = i2;
                qziVar = qziVar2;
                str = str6;
                z4 = true;
                list = list3;
                z2 = z13;
                z = z12;
                r2 = 0;
                q4iVar = (q4i) objA;
                hy10 hy10Var = re6Var3.s;
                this.t = r2;
                this.u = r2;
                this.v = z620Var;
                this.h = str;
                this.i = r2;
                this.j = r2;
                this.k = re6Var;
                this.l = qziVar;
                this.m = list;
                this.n = q4iVar;
                this.o = z2;
                this.p = z;
                this.r = i;
                this.q = z;
                this.s = (byte) 3;
                objM6 = re6Var3.M6(hy10Var, this);
                if (objM6 != vo6Var) {
                    q4iVar2 = q4iVar;
                    str3 = str;
                    re6Var2 = re6Var;
                    z5 = z2;
                    z6 = z;
                    r3 = r2;
                    if (i != 0) {
                        z7 = z4;
                    } else {
                        z7 = false;
                    }
                    boolean zBooleanValue = ((Boolean) objM6).booleanValue();
                    this.t = r3;
                    this.u = r3;
                    this.v = r3;
                    this.h = str3;
                    this.i = r3;
                    this.j = r3;
                    this.k = r3;
                    this.l = r3;
                    this.m = r3;
                    this.n = r3;
                    this.o = z5;
                    this.p = z;
                    this.s = (byte) 4;
                    objF6 = re6Var2.F6(qziVar, list, z7, q4iVar2, z6, zBooleanValue, z620Var, this);
                    if (objF6 == vo6Var) {
                        return vo6Var;
                    }
                    z8 = z5;
                    str4 = str3;
                }
                return vo6Var;
            }
            if (b == 3) {
                boolean z14 = this.q;
                int i3 = this.r;
                z = this.p;
                boolean z15 = this.o;
                q4i q4iVar3 = this.n;
                list = this.m;
                qzi qziVar3 = this.l;
                re6Var2 = this.k;
                String str7 = this.h;
                hzg.W(obj);
                eneVar = eneVar;
                i = i3;
                z4 = true;
                r3 = 0;
                objM6 = obj;
                q4iVar2 = q4iVar3;
                str3 = str7;
                z5 = z15;
                z6 = z14;
                qziVar = qziVar3;
                if (i != 0) {
                    z7 = z4;
                } else {
                    z7 = false;
                }
                boolean zBooleanValue2 = ((Boolean) objM6).booleanValue();
                this.t = r3;
                this.u = r3;
                this.v = r3;
                this.h = str3;
                this.i = r3;
                this.j = r3;
                this.k = r3;
                this.l = r3;
                this.m = r3;
                this.n = r3;
                this.o = z5;
                this.p = z;
                this.s = (byte) 4;
                objF6 = re6Var2.F6(qziVar, list, z7, q4iVar2, z6, zBooleanValue2, z620Var, this);
                if (objF6 == vo6Var) {
                    return vo6Var;
                }
                z8 = z5;
                str4 = str3;
            } else {
                if (b != 4) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                boolean z16 = this.o;
                String str8 = this.h;
                hzg.W(obj);
                eneVar = eneVar;
                z8 = z16;
                str4 = str8;
                objF6 = obj;
            }
        }
        List list4 = (List) objF6;
        arrayList = new ArrayList();
        for (Object obj3 : list4) {
            kg6Var2 = (kg6) obj3;
            kg6Var2.getClass();
            if ((kg6Var2 instanceof zf6) || !(((zf6) kg6Var2).b instanceof doi)) {
                arrayList.add(obj3);
            }
        }
        arrayList2 = new ArrayList();
        for (Object obj4 : list4) {
            kg6Var = (kg6) obj4;
            kg6Var.getClass();
            if (!(kg6Var instanceof zf6) && (((zf6) kg6Var).b instanceof doi)) {
                arrayList2.add(obj4);
            }
        }
        e6xVar = re6Var3.T;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, lg6.a((lg6) value, arrayList, arrayList2, false, false, z8, !StringsKt.T(str4), re6Var3.h, eneVar.a(), false, 2500)));
        return Unit.a;
        List list5 = (List) objT6;
        if (!StringsKt.T(str)) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj5 : list5) {
                Object obj6 = obj2;
                rg6 rg6Var = (rg6) obj5;
                if (rg6Var != null) {
                    if (rg6Var instanceof qg6) {
                        t60 t60Var = ((qg6) rg6Var).a;
                        if (t60Var == null || (str2 = t60Var.c.c) == null) {
                            str2 = "";
                        }
                        zL = StringsKt.L(str2, str, true);
                    } else if (rg6Var instanceof pg6) {
                        String name = ((pg6) rg6Var).a.getName();
                        if (name != null) {
                            zL = StringsKt.L(name, str, true);
                        } else {
                            zL = false;
                        }
                    } else if (rg6Var instanceof ng6) {
                        zL = StringsKt.L(((ng6) rg6Var).d.c.c, str, true);
                    } else if (rg6Var instanceof mg6) {
                        String name2 = ((mg6) rg6Var).d.getName();
                        if (name2 != null) {
                            zL = StringsKt.L(name2, str, true);
                        } else {
                            zL = false;
                        }
                    } else if (rg6Var instanceof og6) {
                        zL = StringsKt.L(((og6) rg6Var).a.g(), str, true);
                    }
                    if (zL) {
                        arrayList3.add(obj5);
                    }
                    obj2 = obj6;
                }
                k530.a();
                return obj6;
            }
            list5 = arrayList3;
        }
        Object obj7 = obj2;
        bf6 bf6Var = re6Var3.I;
        if (bf6Var.h || Intrinsics.f(bf6Var.g, ((cf6) bf6Var.e.getValue()).b)) {
            z3 = true;
        } else {
            wd0 wd0Var = (wd0) bf6Var.j.getValue();
            yt0 yt0VarB = bf6Var.b();
            if (wd0Var == null || yt0VarB == null) {
                z3 = true;
            } else {
                bf6Var.b.b(new k5v(yt0VarB, wd0Var));
                z3 = true;
                bf6Var.h = true;
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it = list5.iterator();
        while (it.hasNext()) {
            rg6 rg6Var2 = (rg6) it.next();
            dhb dhbVar3 = dhbVar;
            boolean z17 = z3;
            Iterator it2 = it;
            Object obj8 = obj7;
            ji6 ji6VarV6 = re6Var3.V6(rg6Var2, re6Var3.d, d4yVar, dhbVar3, this.x, re6Var3.h, re6Var3.K6(rg6Var2), eneVar.a());
            if (ji6VarV6 != null) {
                arrayList4.add(ji6VarV6);
            }
            obj7 = obj8;
            dhbVar = dhbVar3;
            z3 = z17;
            it = it2;
        }
        z4 = z3;
        ?? r4 = obj7;
        ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            arrayList5.add(j740.Y((ji6) it3.next(), z2, qziVar instanceof pzi));
        }
        i = !StringsKt.T(str) ? 1 : 0;
        j4i j4iVar = re6Var3.e;
        this.t = r4;
        this.u = r4;
        this.v = z620Var;
        this.h = str;
        this.i = r4;
        this.j = r4;
        this.k = re6Var3;
        this.l = qziVar;
        this.m = arrayList5;
        this.o = z2;
        this.p = z;
        this.r = i;
        this.s = (byte) 2;
        objA = j4iVar.a(this);
        if (objA != vo6Var) {
            list = arrayList5;
            re6Var = re6Var3;
            r2 = r4;
            q4iVar = (q4i) objA;
            hy10 hy10Var2 = re6Var3.s;
            this.t = r2;
            this.u = r2;
            this.v = z620Var;
            this.h = str;
            this.i = r2;
            this.j = r2;
            this.k = re6Var;
            this.l = qziVar;
            this.m = list;
            this.n = q4iVar;
            this.o = z2;
            this.p = z;
            this.r = i;
            this.q = z;
            this.s = (byte) 3;
            objM6 = re6Var3.M6(hy10Var2, this);
            if (objM6 != vo6Var) {
                q4iVar2 = q4iVar;
                str3 = str;
                re6Var2 = re6Var;
                z5 = z2;
                z6 = z;
                r3 = r2;
                if (i != 0) {
                    z7 = z4;
                } else {
                    z7 = false;
                }
                boolean zBooleanValue3 = ((Boolean) objM6).booleanValue();
                this.t = r3;
                this.u = r3;
                this.v = r3;
                this.h = str3;
                this.i = r3;
                this.j = r3;
                this.k = r3;
                this.l = r3;
                this.m = r3;
                this.n = r3;
                this.o = z5;
                this.p = z;
                this.s = (byte) 4;
                objF6 = re6Var2.F6(qziVar, list, z7, q4iVar2, z6, zBooleanValue3, z620Var, this);
                if (objF6 == vo6Var) {
                    return vo6Var;
                }
                z8 = z5;
                str4 = str3;
                List list6 = (List) objF6;
                arrayList = new ArrayList();
                while (r2.hasNext()) {
                    kg6Var2 = (kg6) obj3;
                    kg6Var2.getClass();
                    if (kg6Var2 instanceof zf6) {
                    }
                    arrayList.add(obj3);
                }
                arrayList2 = new ArrayList();
                while (r0.hasNext()) {
                    kg6Var = (kg6) obj4;
                    kg6Var.getClass();
                    if (!(kg6Var instanceof zf6)) {
                    }
                }
                e6xVar = re6Var3.T;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, lg6.a((lg6) value, arrayList, arrayList2, false, false, z8, !StringsKt.T(str4), re6Var3.h, eneVar.a(), false, 2500)));
                return Unit.a;
            }
        }
        return vo6Var;
    }
}
