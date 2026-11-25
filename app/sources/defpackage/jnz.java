package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jnz extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ add j;
    public /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jnz(Object obj, Continuation continuation, byte b) {
        super(3, continuation);
        this.h = b;
        this.l = obj;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        Object obj4 = this.l;
        add addVar = (add) obj;
        switch (b) {
            case 0:
                jnz jnzVar = new jnz((Continuation) obj3, obj4, (byte) 0);
                jnzVar.j = addVar;
                jnzVar.k = obj2;
                return jnzVar.invokeSuspend(Unit.a);
            case 1:
                jnz jnzVar2 = new jnz((Continuation) obj3, obj4, (byte) 1);
                jnzVar2.j = addVar;
                jnzVar2.k = obj2;
                return jnzVar2.invokeSuspend(Unit.a);
            case 2:
                jnz jnzVar3 = new jnz((Continuation) obj3, obj4, (byte) 2);
                jnzVar3.j = addVar;
                jnzVar3.k = obj2;
                return jnzVar3.invokeSuspend(Unit.a);
            case 3:
                jnz jnzVar4 = new jnz(obj4, (Continuation) obj3, (byte) 3);
                jnzVar4.j = addVar;
                jnzVar4.k = (Throwable) obj2;
                return jnzVar4.invokeSuspend(Unit.a);
            case 4:
                jnz jnzVar5 = new jnz(obj4, (Continuation) obj3, (byte) 4);
                jnzVar5.j = addVar;
                jnzVar5.k = (Throwable) obj2;
                return jnzVar5.invokeSuspend(Unit.a);
            case 5:
                jnz jnzVar6 = new jnz((Continuation) obj3, obj4, (byte) 5);
                jnzVar6.j = addVar;
                jnzVar6.k = obj2;
                return jnzVar6.invokeSuspend(Unit.a);
            case 6:
                jnz jnzVar7 = new jnz((Continuation) obj3, obj4, (byte) 6);
                jnzVar7.j = addVar;
                jnzVar7.k = obj2;
                return jnzVar7.invokeSuspend(Unit.a);
            case 7:
                jnz jnzVar8 = new jnz((Continuation) obj3, obj4, (byte) 7);
                jnzVar8.j = addVar;
                jnzVar8.k = obj2;
                return jnzVar8.invokeSuspend(Unit.a);
            case 8:
                jnz jnzVar9 = new jnz((Continuation) obj3, obj4, (byte) 8);
                jnzVar9.j = addVar;
                jnzVar9.k = (Object[]) obj2;
                return jnzVar9.invokeSuspend(Unit.a);
            default:
                jnz jnzVar10 = new jnz((Continuation) obj3, obj4, (byte) 9);
                jnzVar10.j = addVar;
                jnzVar10.k = obj2;
                return jnzVar10.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:132:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc A[LOOP:2: B:32:0x00c6->B:34:0x00cc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ef  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        sxz sxzVar;
        ArrayList arrayList;
        LinkedHashSet linkedHashSet;
        Iterator it;
        byte b = this.h;
        int i = 0;
        Object[] objArr = 0;
        Object obj2 = this.l;
        byte b2 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                add addVar = this.j;
                Object obj3 = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    snz snzVar = (snz) obj2;
                    nf nfVarA = snzVar.c.a(snzVar.k, ((Number) obj3).longValue());
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar, nfVarA, this) == vo6Var) {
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
                zxm zxmVar = (zxm) obj2;
                j6b j6bVar = (j6b) zxmVar.d;
                add addVar2 = this.j;
                Object obj4 = this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    int i2 = pxz.a[((o9i) obj4).ordinal()];
                    byte b3 = 2;
                    if (i2 == 1) {
                        sxzVar = new sxz(new ced(j6bVar.g(afy.h), new txz(zxmVar, continuation, objArr == true ? 1 : 0), b3), zxmVar, (byte) 0);
                    } else if (i2 == 2) {
                        sxzVar = new sxz(new ced(j6bVar.g(ffy.h), new txz(zxmVar, continuation, b3), b3), zxmVar, (byte) 2);
                    } else {
                        if (i2 != 3) {
                            k530.a();
                            return null;
                        }
                        sxzVar = new sxz(new ced(j6bVar.g(ffy.h), new txz(zxmVar, continuation, b2), b3), zxmVar, (byte) 1);
                    }
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar2, sxzVar, this) == vo6Var2) {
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
                add addVar3 = this.j;
                Object obj5 = this.k;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    cgu cguVar = new cgu(new a47(obj2, ((Boolean) obj5).booleanValue(), continuation, (byte) 12));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar3, cguVar, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                add addVar4 = this.j;
                Throwable th = (Throwable) this.k;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    tfj.h(((ofy) ((x46) obj2).f).a(), "TripAssistantCompletedTrails", "Completed trails flow failed; rendering itinerary with no completed state", th, null, null, 24);
                    aaa aaaVar = aaa.b;
                    aaaVar.getClass();
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar4.emit(aaaVar, this) == vo6Var4) {
                        return vo6Var4;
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
                add addVar5 = this.j;
                Throwable th2 = (Throwable) this.k;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    tfj.h(((zv00) obj2).c.a(), "TripAssistantSavedTrails", "Saved trails flow failed; rendering itinerary with no saved state", th2, null, null, 24);
                    jaa jaaVar = jaa.b;
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar5.emit(jaaVar, this) == vo6Var5) {
                        return vo6Var5;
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
                add addVar6 = this.j;
                Object obj6 = this.k;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar6, (nfd) obj2, this) == vo6Var6) {
                        return vo6Var6;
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
                tnt tntVar = (tnt) obj2;
                add addVar7 = this.j;
                Object obj7 = this.k;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    long j = ((v30) obj7).a;
                    ycd ycdVarG = p45.G(j740.v(new qm(wmq.a, ((euw) tntVar.d).n(j, new lqc(300.0d), yd10.a), new td10(j, null), (byte) 5)), (io6) tntVar.b);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar7, ycdVarG, this) == vo6Var7) {
                        return vo6Var7;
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
                add addVar8 = this.j;
                Object obj8 = this.k;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    yt10 yt10Var = (yt10) obj8;
                    zt9 zt9Var = (zt9) obj2;
                    zt9Var.getClass();
                    yt10Var.getClass();
                    cgu cguVar2 = new cgu(new tqg(zt9Var, yt10Var, continuation, (byte) 7));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar8, cguVar2, this) == vo6Var8) {
                        return vo6Var8;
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
                add addVar9 = this.j;
                Object[] objArr2 = (Object[]) this.k;
                Object obj9 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    pm9[] pm9VarArr = (pm9[]) objArr2;
                    List list = (List) obj2;
                    pm9VarArr.getClass();
                    int length = pm9VarArr.length;
                    ArrayList arrayList2 = new ArrayList(Math.min(jz4.q(10, list), length));
                    for (Object obj10 : list) {
                        if (i < length) {
                            arrayList2.add(new Pair(obj10, pm9VarArr[i]));
                            i++;
                        } else {
                            arrayList = new ArrayList();
                            for (Object obj11 : arrayList2) {
                                if (((pm9) ((Pair) obj11).c).b instanceof pn9) {
                                    arrayList.add(obj11);
                                }
                            }
                            linkedHashSet = new LinkedHashSet();
                            it = arrayList.iterator();
                            while (it.hasNext()) {
                                linkedHashSet.add(new Long(((b220) ((Pair) it.next()).b).d.a));
                            }
                            this.j = null;
                            this.k = null;
                            this.i = true;
                            if (addVar9.emit(linkedHashSet, this) == obj9) {
                                return obj9;
                            }
                        }
                    }
                    arrayList = new ArrayList();
                    while (r1.hasNext()) {
                        if (((pm9) ((Pair) obj11).c).b instanceof pn9) {
                            arrayList.add(obj11);
                        }
                    }
                    linkedHashSet = new LinkedHashSet();
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        linkedHashSet.add(new Long(((b220) ((Pair) it.next()).b).d.a));
                    }
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar9.emit(linkedHashSet, this) == obj9) {
                        return obj9;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                add addVar10 = this.j;
                Object obj12 = this.k;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    ((Number) obj12).intValue();
                    cgu cguVar3 = new cgu(new zz0(obj2, continuation, (byte) 25));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar10, cguVar3, this) == vo6Var9) {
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
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jnz(Continuation continuation, Object obj, byte b) {
        super(3, continuation);
        this.h = b;
        this.l = obj;
    }
}
