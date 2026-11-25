package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jn6 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ jn6(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object b(c84 c84Var, Continuation continuation) {
        aqh aqhVar;
        ky1 ky1Var = (ky1) this.d;
        if (continuation instanceof aqh) {
            aqhVar = (aqh) continuation;
            int i = aqhVar.k;
            if ((i & Level.ALL_INT) != 0) {
                aqhVar.k = i - Level.ALL_INT;
            } else {
                aqhVar = new aqh(this, continuation);
            }
        } else {
            aqhVar = new aqh(this, continuation);
        }
        Object objA = aqhVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = aqhVar.k;
        try {
            if (i2 == 0) {
                hzg.W(objA);
                if (c84Var instanceof a84) {
                    y.e("LandmarkLensScreen", "MergeImages - Share image event received:");
                    ((Function1) this.c).invoke(((a84) c84Var).a);
                    ky1Var.D6(xt1.a);
                } else if (Intrinsics.f(c84Var, b84.a)) {
                    dbg dbgVar = (dbg) this.f;
                    ect ectVar = gct.c;
                    aqhVar.h = ky1Var;
                    aqhVar.k = 1;
                    bgu bguVar = new bgu(ozg.b(aqhVar));
                    dbgVar.G(pg9.d, new bqh(bguVar));
                    objA = bguVar.a();
                    if (objA == vo6Var) {
                        return vo6Var;
                    }
                } else if (!Intrinsics.f(c84Var, z74.a)) {
                    k530.a();
                    return null;
                }
                return Unit.a;
            }
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ky1Var = aqhVar.h;
            hzg.W(objA);
            Pair pair = (Pair) objA;
            icg icgVar = (icg) pair.b;
            int iIntValue = ((Number) pair.c).intValue();
            icgVar.getClass();
            ky1Var.D6(new ss1(khg.s(icgVar), iIntValue));
            icgVar.close();
            Unit unit = Unit.a;
            ect ectVar2 = gct.c;
        } catch (Throwable unused) {
            ect ectVar3 = gct.c;
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0117  */
    /* JADX WARN: Code duplicated, block: B:56:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:99:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:9:0x0032  */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x02c0, code lost:
    
        if (r0.emit(r2, r9) == r1) goto L102;
     */
    @Override // defpackage.add
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r24, kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instruction units count: 910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jn6.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
