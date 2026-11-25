package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jil extends lwx implements Function2 {
    public mil h;
    public Object i;
    public Object j;
    public kil k;
    public byte l;
    public /* synthetic */ Object m;
    public final /* synthetic */ fil n;
    public final /* synthetic */ kil o;
    public final /* synthetic */ Function2 p;
    public final /* synthetic */ Object q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jil(fil filVar, kil kilVar, Function2 function2, Object obj, Continuation continuation) {
        super(2, continuation);
        this.n = filVar;
        this.o = kilVar;
        this.p = function2;
        this.q = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        jil jilVar = new jil(this.n, this.o, this.p, this.q, continuation);
        jilVar.m = obj;
        return jilVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((jil) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [byte, mil] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        hil hilVar;
        kil kilVar;
        mil milVar;
        Function2 function2;
        Object obj2;
        kil kilVar2;
        Throwable th;
        hil hilVar2;
        mil milVar2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        ?? r1 = this.l;
        try {
            try {
                if (r1 == 0) {
                    hzg.W(obj);
                    CoroutineContext.Element element = ((to6) this.m).getCoroutineContext().get(hct.j);
                    element.getClass();
                    hilVar = new hil(this.n, (m7h) element);
                    kilVar = this.o;
                    kilVar.b(hilVar);
                    milVar = kilVar.b;
                    this.m = hilVar;
                    this.h = milVar;
                    function2 = this.p;
                    this.i = function2;
                    Object obj3 = this.q;
                    this.j = obj3;
                    this.k = kilVar;
                    this.l = (byte) 1;
                    if (milVar.a(this) != vo6Var) {
                        obj2 = obj3;
                    }
                    return vo6Var;
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kilVar2 = (kil) this.i;
                    milVar2 = this.h;
                    hilVar2 = (hil) this.m;
                    try {
                        hzg.W(obj);
                        atomicReference2 = kilVar2.a;
                        while (!atomicReference2.compareAndSet(hilVar2, null) && atomicReference2.get() == hilVar2) {
                        }
                        milVar2.c(null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        atomicReference = kilVar2.a;
                        while (!atomicReference.compareAndSet(hilVar2, null)) {
                        }
                        throw th;
                    }
                }
                kil kilVar3 = this.k;
                obj2 = this.j;
                Function2 function3 = (Function2) this.i;
                mil milVar3 = this.h;
                hil hilVar3 = (hil) this.m;
                hzg.W(obj);
                function2 = function3;
                milVar = milVar3;
                kilVar = kilVar3;
                hilVar = hilVar3;
                this.m = hilVar;
                this.h = milVar;
                this.i = kilVar;
                this.j = null;
                this.k = null;
                this.l = (byte) 2;
                Object objInvoke = function2.invoke(obj2, this);
                if (objInvoke != vo6Var) {
                    kilVar2 = kilVar;
                    obj = objInvoke;
                    hilVar2 = hilVar;
                    milVar2 = milVar;
                    atomicReference2 = kilVar2.a;
                    while (!atomicReference2.compareAndSet(hilVar2, null)) {
                    }
                    milVar2.c(null);
                    return obj;
                }
                return vo6Var;
            } catch (Throwable th3) {
                kilVar2 = kilVar;
                th = th3;
                hilVar2 = hilVar;
                atomicReference = kilVar2.a;
                while (!atomicReference.compareAndSet(hilVar2, null) && atomicReference.get() == hilVar2) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            r1.c(null);
            throw th4;
        }
    }
}
