package defpackage;

import com.userleap.internal.data.ReplayRequest;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f0j extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public long i;
    public long j;
    public boolean k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0j(long j, long j2, o0j o0jVar, Continuation continuation) {
        super(2, continuation);
        this.m = o0jVar;
        this.i = j;
        this.j = j2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                f0j f0jVar = new f0j(this.i, this.j, (o0j) obj2, continuation);
                f0jVar.l = obj;
                return f0jVar;
            default:
                return new f0j((tg30) this.l, (Function1) obj2, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                break;
        }
        return ((f0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x010c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [tg30] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13, types: [tg30] */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v9, types: [tg30] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v3, types: [tg30] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r6v2, types: [tg30] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        Object objD;
        ?? r15;
        String message;
        long j;
        long j2;
        ?? r16;
        byte b = this.h;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.k;
                try {
                    if (!z) {
                        hzg.W(obj);
                        o0j o0jVar = (o0j) obj2;
                        long j3 = this.i;
                        long j4 = this.j;
                        ect ectVar = gct.c;
                        this.l = null;
                        this.k = true;
                        objD = o0jVar.d(j3, j4, null, this);
                        if (objD == vo6Var) {
                            return vo6Var;
                        }
                    } else {
                        if (!z) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                        objD = obj;
                    }
                    fctVar = (h220) objD;
                    ect ectVar2 = gct.c;
                    break;
                } catch (Throwable th) {
                    ect ectVar3 = gct.c;
                    fctVar = new fct(th);
                }
                return new gct(fctVar);
            default:
                Function1 function1 = (Function1) obj2;
                ?? r3 = (tg30) this.l;
                dl30 dl30Var = r3.u;
                ReplayRequest replayRequest = r3.a;
                Object obj3 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.k;
                try {
                    if (!z2) {
                        hzg.W(obj);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long lookBackSeconds = replayRequest.getLookBackSeconds();
                        long j5 = 0;
                        if (lookBackSeconds < 0) {
                            lookBackSeconds = 0;
                        }
                        long j6 = jCurrentTimeMillis - ((lookBackSeconds * 1000) + r3.p);
                        long lookAheadSeconds = replayRequest.getLookAheadSeconds();
                        if (lookAheadSeconds < 0) {
                            lookAheadSeconds = 0;
                        }
                        long j7 = jCurrentTimeMillis + (lookAheadSeconds * 1000);
                        r15 = r3;
                        try {
                            dl30.f(dl30Var, "Starting waitForCompletion - startTime: " + j6 + ", stopTime: " + j7 + ", lookAhead: " + replayRequest.getLookAheadSeconds(), null, 62);
                            long lookAheadSeconds2 = replayRequest.getLookAheadSeconds();
                            if (lookAheadSeconds2 >= 0) {
                                j5 = lookAheadSeconds2;
                            }
                            this.i = j6;
                            this.j = j7;
                            this.k = true;
                            fg30 fg30Var = new fg30(r15, null, (byte) 0);
                            Object objZ = isi.Z(j5 * 1000, fg30Var, this);
                            if (objZ != obj3) {
                                objZ = Unit.a;
                            }
                            if (objZ == obj3) {
                                return obj3;
                            }
                            j = j6;
                            j2 = j7;
                            r3 = fg30Var;
                            r16 = r15;
                        } catch (Exception e) {
                            e = e;
                            dl30 dl30Var2 = r15.u;
                            message = e.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            dl30.i(dl30Var2, "Error in waitForCompletion", null, message, lza.b(e), 50);
                            function1.invoke(new uh30(e));
                            return Unit.a;
                        }
                    } else {
                        if (!z2) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        long j8 = this.j;
                        long j9 = this.i;
                        hzg.W(obj);
                        j2 = j8;
                        r16 = r3;
                        j = j9;
                        r3 = r3;
                    }
                    r16.t.b();
                    dl30.f(dl30Var, "Calling fileManager.copyFiles with " + r16.v.size() + " touch events", null, 62);
                    sb60 sb60VarZ = r16.z();
                    ?? r6 = r16;
                    long j10 = j;
                    try {
                        r15 = r6;
                        ln1.f0((mj6) sb60VarZ.e, null, null, new f830(sb60VarZ, j10, j2, new xf30(r6, j10, j2, function1), (Continuation) null), 3);
                    } catch (Exception e2) {
                        e = e2;
                        r15 = r6;
                        dl30 dl30Var3 = r15.u;
                        message = e.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        dl30.i(dl30Var3, "Error in waitForCompletion", null, message, lza.b(e), 50);
                        function1.invoke(new uh30(e));
                    }
                    break;
                } catch (Exception e3) {
                    e = e3;
                    r15 = r3;
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0j(tg30 tg30Var, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.l = tg30Var;
        this.m = function1;
    }
}
