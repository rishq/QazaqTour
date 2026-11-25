package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qd6 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ re6 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qd6(re6 re6Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = re6Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        re6 re6Var = this.i;
        switch (b) {
            case 0:
                return new qd6(re6Var, continuation, (byte) 0);
            case 1:
                return new qd6(re6Var, continuation, (byte) 1);
            case 2:
                return new qd6(re6Var, continuation, (byte) 2);
            case 3:
                return new qd6(re6Var, continuation, (byte) 3);
            case 4:
                return new qd6(re6Var, continuation, (byte) 4);
            case 5:
                return new qd6(re6Var, continuation, (byte) 5);
            default:
                return new qd6(re6Var, continuation, (byte) 6);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((qd6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((qd6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((qd6) create((t1r) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((qd6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((qd6) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                long j = ((l40) obj).a;
                return new qd6(this.i, (Continuation) obj2, (byte) 5).invokeSuspend(Unit.a);
            default:
                return ((qd6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v13, types: [y9a] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        ?? arrayList;
        Object value;
        byte b = this.h;
        re6 re6Var = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                re6Var.L6();
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                qzi qziVar = re6Var.h;
                if ((qziVar instanceof fzi) || Intrinsics.f(qziVar, pzi.INSTANCE)) {
                    IntRange intRange = new IntRange(1, 3, 1);
                    arrayList = new ArrayList(jz4.q(10, intRange));
                    Iterator it = intRange.iterator();
                    while (((oug) it).d) {
                        ((hug) it).nextInt();
                        arrayList.add(bg6.b);
                    }
                } else if ((qziVar instanceof hzi) || (qziVar instanceof kzi) || (qziVar instanceof czi)) {
                    IntRange intRange2 = new IntRange(1, 3, 1);
                    arrayList = new ArrayList(jz4.q(10, intRange2));
                    Iterator it2 = intRange2.iterator();
                    while (((oug) it2).d) {
                        arrayList.add(new gg6(((hug) it2).nextInt()));
                    }
                } else if (qziVar instanceof yyi) {
                    IntRange intRange3 = new IntRange(1, 3, 1);
                    arrayList = new ArrayList(jz4.q(10, intRange3));
                    Iterator it3 = intRange3.iterator();
                    while (((oug) it3).d) {
                        ((hug) it3).nextInt();
                        arrayList.add(hf6.b);
                    }
                } else {
                    arrayList = y9a.b;
                }
                ?? r3 = arrayList;
                if (!((Collection) r3).isEmpty()) {
                    e6x e6xVar = re6Var.T;
                    do {
                        value = e6xVar.getValue();
                    } while (!e6xVar.k(value, lg6.a((lg6) value, r3, null, false, false, false, false, null, null, false, 4094)));
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                re6Var.W.g(new k5o((u8h) re6Var.j.f));
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (re6Var.h instanceof kzi) {
                    re6Var.W.g(new r6o(((qx4) re6Var.t.c).e(re6Var.E.a.k.p()) != null));
                }
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                x46 x46Var = re6Var.A1;
                if (x46Var.b) {
                    ((e6x) x46Var.g).m(null, l2t.a);
                    x46Var.b = false;
                }
                tnt tntVar = re6Var.z1;
                if (((Boolean) ((veu) tntVar.d).invoke()).booleanValue()) {
                    ((ofy) tntVar.b).c((eaz) tntVar.c);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                hpr hprVar = re6Var.Y;
                Unit unit = Unit.a;
                hprVar.g(unit);
                if (j740.H(re6Var.h)) {
                    re6Var.Q.K(a930.G(re6Var));
                }
                return unit;
            default:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                re6Var.c.b(new w7u());
                hpr hprVar2 = re6Var.W;
                re6Var.j.getClass();
                hprVar2.g(new v4o((byte) 5));
                return Unit.a;
        }
    }
}
