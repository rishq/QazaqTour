package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q98 extends lwx implements Function1 {
    public Object h;
    public Serializable i;
    public Object j;
    public Object k;
    public Iterator l;
    public int m;
    public byte n;
    public final /* synthetic */ ca8 o;
    public final /* synthetic */ gw7 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q98(ca8 ca8Var, gw7 gw7Var, Continuation continuation) {
        super(1, continuation);
        this.o = ca8Var;
        this.p = gw7Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new q98(this.o, this.p, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((q98) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    /* JADX WARN: Code duplicated, block: B:49:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[LOOP:0: B:21:0x00a0->B:51:?, LOOP_END, SYNTHETIC] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        mil milVarF;
        zks zksVar;
        els elsVar;
        els elsVar2;
        mil milVar;
        Iterator it;
        mil milVar2;
        zks zksVar2;
        els elsVar3;
        p98 p98Var;
        els elsVar4;
        zks zksVar3;
        Function2 function2;
        Object obj2;
        int iHashCode;
        Integer numA;
        Object obj3;
        int i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.n;
        gw7 gw7Var = this.p;
        ca8 ca8Var = this.o;
        if (b == 0) {
            hzg.W(obj);
            milVarF = uq50.f();
            zksVar = new zks();
            elsVar = new els();
            this.h = milVarF;
            this.i = zksVar;
            this.j = elsVar;
            this.k = elsVar;
            this.n = (byte) 1;
            obj = ca8Var.h(true, this);
            if (obj != vo6Var) {
                elsVar2 = elsVar;
            }
            return vo6Var;
        }
        if (b == 1) {
            elsVar = (els) this.k;
            elsVar2 = (els) this.j;
            zksVar = (zks) this.i;
            milVarF = (mil) this.h;
            hzg.W(obj);
        } else {
            if (b == 2) {
                it = this.l;
                p98Var = (p98) this.k;
                elsVar3 = (els) this.j;
                zksVar2 = (zks) this.i;
                milVar2 = (mil) this.h;
                hzg.W(obj);
                while (it.hasNext()) {
                    function2 = (Function2) it.next();
                    this.h = milVar2;
                    this.i = zksVar2;
                    this.j = elsVar3;
                    this.k = p98Var;
                    this.l = it;
                    this.n = (byte) 2;
                    if (function2.invoke(p98Var, this) == vo6Var) {
                        return vo6Var;
                    }
                }
                elsVar2 = elsVar3;
                zksVar = zksVar2;
                milVar = milVar2;
                gw7Var.e = null;
                this.h = zksVar;
                this.i = elsVar2;
                this.j = milVar;
                this.k = null;
                this.l = null;
                this.n = (byte) 3;
                if (milVar.a(this) != vo6Var) {
                    elsVar4 = elsVar2;
                    zksVar3 = zksVar;
                    zksVar3.b = true;
                    Unit unit = Unit.a;
                    milVar.c(null);
                    obj2 = elsVar4.b;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    rfw rfwVarC = ca8Var.c();
                    this.h = obj2;
                    this.i = null;
                    this.j = null;
                    this.m = iHashCode;
                    this.n = (byte) 4;
                    numA = rfwVarC.a();
                    if (numA != vo6Var) {
                        obj = numA;
                        obj3 = obj2;
                        i = iHashCode;
                    }
                }
                return vo6Var;
            }
            if (b == 3) {
                milVar = (mil) this.j;
                elsVar4 = (els) this.i;
                zksVar3 = (zks) this.h;
                hzg.W(obj);
                try {
                    zksVar3.b = true;
                    Unit unit2 = Unit.a;
                    milVar.c(null);
                    obj2 = elsVar4.b;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    rfw rfwVarC2 = ca8Var.c();
                    this.h = obj2;
                    this.i = null;
                    this.j = null;
                    this.m = iHashCode;
                    this.n = (byte) 4;
                    numA = rfwVarC2.a();
                    if (numA != vo6Var) {
                        obj = numA;
                        obj3 = obj2;
                        i = iHashCode;
                    }
                    return vo6Var;
                } catch (Throwable th) {
                    milVar.c(null);
                    throw th;
                }
            }
            if (b != 4) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.m;
            obj3 = this.h;
            hzg.W(obj);
        }
        return new a68(i, ((Number) obj).intValue(), obj3);
        elsVar.b = ((a68) obj).b;
        p98 p98Var2 = new p98(milVarF, zksVar, elsVar2, ca8Var);
        List list = (List) gw7Var.e;
        if (list != null) {
            it = list.iterator();
            milVar2 = milVarF;
            zksVar2 = zksVar;
            elsVar3 = elsVar2;
            p98Var = p98Var2;
            while (it.hasNext()) {
                function2 = (Function2) it.next();
                this.h = milVar2;
                this.i = zksVar2;
                this.j = elsVar3;
                this.k = p98Var;
                this.l = it;
                this.n = (byte) 2;
                if (function2.invoke(p98Var, this) == vo6Var) {
                    return vo6Var;
                }
            }
            elsVar2 = elsVar3;
            zksVar = zksVar2;
            milVar = milVar2;
        } else {
            milVar = milVarF;
        }
        gw7Var.e = null;
        this.h = zksVar;
        this.i = elsVar2;
        this.j = milVar;
        this.k = null;
        this.l = null;
        this.n = (byte) 3;
        if (milVar.a(this) != vo6Var) {
            elsVar4 = elsVar2;
            zksVar3 = zksVar;
            zksVar3.b = true;
            Unit unit3 = Unit.a;
            milVar.c(null);
            obj2 = elsVar4.b;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            rfw rfwVarC3 = ca8Var.c();
            this.h = obj2;
            this.i = null;
            this.j = null;
            this.m = iHashCode;
            this.n = (byte) 4;
            numA = rfwVarC3.a();
            if (numA != vo6Var) {
                obj = numA;
                obj3 = obj2;
                i = iHashCode;
                return new a68(i, ((Number) obj).intValue(), obj3);
            }
        }
        return vo6Var;
    }
}
