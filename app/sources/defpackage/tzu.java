package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tzu extends lwx implements Function2 {
    public long h;
    public byte i;
    public /* synthetic */ long j;
    public final /* synthetic */ uzu k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tzu(uzu uzuVar, Continuation continuation) {
        super(2, continuation);
        this.k = uzuVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        tzu tzuVar = new tzu(this.k, continuation);
        tzuVar.j = ((ge20) obj).a;
        return tzuVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long j = ((ge20) obj).a;
        tzu tzuVar = new tzu(this.k, (Continuation) obj2);
        tzuVar.j = j;
        return tzuVar.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.i;
        uzu uzuVar = this.k;
        if (b == 0) {
            hzg.W(obj);
            j = this.j;
            qvm qvmVar = uzuVar.f;
            this.j = j;
            this.i = (byte) 1;
            obj = qvmVar.b(j, this);
            if (obj != vo6Var) {
            }
            return vo6Var;
        }
        if (b == 1) {
            j = this.j;
            hzg.W(obj);
        } else {
            if (b == 2) {
                j2 = this.h;
                j = this.j;
                hzg.W(obj);
                j3 = ((ge20) obj).a;
                qvm qvmVar2 = uzuVar.f;
                long jF = ge20.f(j2, j3);
                this.j = j;
                this.h = j3;
                this.i = (byte) 3;
                obj = qvmVar2.a(jF, j3, this);
                if (obj != vo6Var) {
                    j4 = j;
                    j5 = j3;
                }
                return vo6Var;
            }
            if (b != 3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j5 = this.h;
            j4 = this.j;
            hzg.W(obj);
        }
        return new ge20(ge20.f(j4, ge20.f(j5, ((ge20) obj).a)));
        long jF2 = ge20.f(j, ((ge20) obj).a);
        this.j = j;
        this.h = jF2;
        this.i = (byte) 2;
        obj = uzuVar.a(jF2, this);
        if (obj != vo6Var) {
            j2 = jF2;
            j3 = ((ge20) obj).a;
            qvm qvmVar3 = uzuVar.f;
            long jF3 = ge20.f(j2, j3);
            this.j = j;
            this.h = j3;
            this.i = (byte) 3;
            obj = qvmVar3.a(jF3, j3, this);
            if (obj != vo6Var) {
                j4 = j;
                j5 = j3;
                return new ge20(ge20.f(j4, ge20.f(j5, ((ge20) obj).a)));
            }
        }
        return vo6Var;
    }
}
