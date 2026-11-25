package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dd30 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ fd30 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dd30(fd30 fd30Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = fd30Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                dd30 dd30Var = new dd30(this.j, continuation, (byte) 0);
                dd30Var.i = obj;
                return dd30Var;
            default:
                dd30 dd30Var2 = new dd30(this.j, continuation, (byte) 1);
                dd30Var2.i = obj;
                return dd30Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((dd30) create((tja) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((dd30) create((rla) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0220  */
    /* JADX WARN: Code duplicated, block: B:79:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:82:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:89:0x0223 A[SYNTHETIC] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object next;
        fc30 fc30Var;
        fc30 fc30Var2;
        String lowerCase;
        Object obj2;
        Iterator it;
        Object kd30Var;
        Object ld30Var;
        byte b = this.h;
        fd30 fd30Var = this.j;
        switch (b) {
            case 0:
                tja tjaVar = (tja) this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                fd30Var.b.getClass();
                tjaVar.getClass();
                sja sjaVar = tjaVar.a;
                mja mjaVar = sjaVar.b;
                String str = sjaVar.a;
                str.getClass();
                String str2 = mjaVar.a;
                String str3 = mjaVar.b;
                String str4 = mjaVar.c;
                pja pjaVar = mjaVar.d;
                sc30 sc30Var = new sc30(pjaVar.a, pjaVar.b);
                pja pjaVar2 = mjaVar.e;
                sc30 sc30Var2 = new sc30(pjaVar2.a, pjaVar2.b);
                ec30 ec30Var = fc30.Companion;
                String str5 = mjaVar.f;
                ec30Var.getClass();
                Iterator<E> it2 = fc30.getEntries().iterator();
                do {
                    if (it2.hasNext()) {
                        next = it2.next();
                        fc30Var2 = (fc30) next;
                        if (str5 != null) {
                            lowerCase = str5.toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                        } else {
                            lowerCase = null;
                        }
                    } else {
                        next = null;
                    }
                    fc30Var = (fc30) next;
                    if (fc30Var == null) {
                        fc30Var = fc30.Unknown;
                    }
                    pja pjaVar3 = mjaVar.g;
                    return new gc30(str, str2, str3, str4, sc30Var, sc30Var2, fc30Var, pjaVar3 != null ? new sc30(pjaVar3.a, pjaVar3.b) : null);
                } while (!Intrinsics.f(lowerCase, fc30Var2.b));
                fc30Var = (fc30) next;
                if (fc30Var == null) {
                    fc30Var = fc30.Unknown;
                }
                pja pjaVar4 = mjaVar.g;
                return new gc30(str, str2, str3, str4, sc30Var, sc30Var2, fc30Var, pjaVar4 != null ? new sc30(pjaVar4.a, pjaVar4.b) : null);
            default:
                rla rlaVar = (rla) this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                fd30Var.c.getClass();
                rlaVar.getClass();
                String str6 = rlaVar.a;
                str6.getClass();
                String str7 = rlaVar.b;
                zja zjaVar = rlaVar.c;
                String str8 = zjaVar != null ? zjaVar.a : null;
                List list = rlaVar.d;
                ArrayList arrayList = new ArrayList();
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    nla nlaVar = (nla) it3.next();
                    if (nlaVar != null) {
                        if (nlaVar instanceof gka) {
                            gka gkaVar = (gka) nlaVar;
                            String str9 = gkaVar.a;
                            str9.getClass();
                            qiw qiwVarA = fe30.a(gkaVar.c);
                            String str10 = gkaVar.d;
                            String str11 = gkaVar.e;
                            cka ckaVar = gkaVar.f;
                            kd30Var = new id30(str9, qiwVarA, str10, str11, new sc30(ckaVar.a, ckaVar.b));
                            it = it3;
                        } else {
                            if (nlaVar instanceof gla) {
                                gla glaVar = (gla) nlaVar;
                                String str12 = glaVar.a;
                                str12.getClass();
                                qiw qiwVarA2 = fe30.a(glaVar.c);
                                String str13 = glaVar.d;
                                List list2 = glaVar.e;
                                ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                                Iterator it4 = list2.iterator();
                                while (it4.hasNext()) {
                                    cla claVar = (cla) it4.next();
                                    String str14 = claVar.b;
                                    List<fla> list3 = claVar.a;
                                    ArrayList arrayList3 = new ArrayList();
                                    for (fla flaVar : list3) {
                                        oiw oiwVar = (oiw) CollectionsKt.f0(arrayList3);
                                        Iterator it5 = it3;
                                        String str15 = flaVar.b;
                                        String str16 = flaVar.a;
                                        Iterator it6 = it4;
                                        if (Intrinsics.f(str15, "unit") && oiwVar != null && oiwVar.b == null) {
                                            int size = arrayList3.size() - 1;
                                            String str17 = oiwVar.a;
                                            str17.getClass();
                                            arrayList3.set(size, new oiw(str17, str16));
                                        } else {
                                            arrayList3.add(new oiw(str16, null));
                                        }
                                        it3 = it5;
                                        it4 = it6;
                                    }
                                    arrayList2.add(new piw(str14, arrayList3));
                                }
                                it = it3;
                                kd30Var = new md30(str12, qiwVarA2, str13, arrayList2);
                            } else {
                                it = it3;
                                if (nlaVar instanceof rka) {
                                    rka rkaVar = (rka) nlaVar;
                                    String str18 = rkaVar.a;
                                    str18.getClass();
                                    qiw qiwVarA3 = fe30.a(rkaVar.c);
                                    String str19 = rkaVar.d;
                                    String str20 = rkaVar.e;
                                    cka ckaVar2 = rkaVar.f;
                                    sc30 sc30Var3 = new sc30(ckaVar2.a, ckaVar2.b);
                                    String str21 = rkaVar.g;
                                    String str22 = rkaVar.h;
                                    List<qka> list4 = rkaVar.i;
                                    ArrayList arrayList4 = new ArrayList(jz4.q(10, list4));
                                    for (qka qkaVar : list4) {
                                        String str23 = qkaVar.b;
                                        String str24 = qkaVar.a;
                                        str24.getClass();
                                        arrayList4.add(new piw(str23, a.c(new oiw(str24, null))));
                                        str19 = str19;
                                    }
                                    kd30Var = new kd30(str18, qiwVarA3, str19, str20, sc30Var3, str21, str22, arrayList4);
                                } else {
                                    obj2 = null;
                                    if (nlaVar instanceof jla) {
                                        jla jlaVar = (jla) nlaVar;
                                        String str25 = jlaVar.a;
                                        str25.getClass();
                                        ld30Var = new nd30(str25, fe30.a(jlaVar.c), jlaVar.d, jlaVar.e, jlaVar.f);
                                    } else if (nlaVar instanceof jka) {
                                        jka jkaVar = (jka) nlaVar;
                                        String str26 = jkaVar.a;
                                        str26.getClass();
                                        qiw qiwVarA4 = fe30.a(jkaVar.c);
                                        cka ckaVar3 = jkaVar.d;
                                        ld30Var = new jd30(str26, qiwVarA4, new sc30(ckaVar3.a, ckaVar3.b), jkaVar.e, jkaVar.f, jkaVar.g);
                                    } else if (nlaVar instanceof xka) {
                                        xka xkaVar = (xka) nlaVar;
                                        String str27 = xkaVar.a;
                                        str27.getClass();
                                        qiw qiwVarA5 = fe30.a(xkaVar.c);
                                        String str28 = xkaVar.d;
                                        String str29 = xkaVar.e;
                                        List list5 = xkaVar.f;
                                        ArrayList arrayList5 = new ArrayList(jz4.q(10, list5));
                                        Iterator it7 = list5.iterator();
                                        while (it7.hasNext()) {
                                            cka ckaVar4 = ((wka) it7.next()).a;
                                            arrayList5.add(new sc30(ckaVar4.a, ckaVar4.b));
                                        }
                                        ld30Var = new ld30(str27, qiwVarA5, str28, str29, arrayList5);
                                    } else if (nlaVar instanceof mla) {
                                        kd30Var = null;
                                    }
                                    kd30Var = ld30Var;
                                }
                            }
                            if (kd30Var != null) {
                                arrayList.add(kd30Var);
                            }
                            it3 = it;
                        }
                        if (kd30Var != null) {
                            arrayList.add(kd30Var);
                        }
                        it3 = it;
                    } else {
                        obj2 = null;
                    }
                    k530.a();
                    return obj2;
                }
                return new ee30(str6, str7, str8, arrayList);
        }
    }
}
