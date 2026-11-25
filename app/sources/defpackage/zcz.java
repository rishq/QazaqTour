package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zcz implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ odz c;

    public /* synthetic */ zcz(odz odzVar, byte b) {
        this.b = b;
        this.c = odzVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0087, code lost:
    
        if (r8.k(r2, r0) == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(defpackage.nx20 r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.adz
            if (r0 == 0) goto L13
            r0 = r10
            adz r0 = (defpackage.adz) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            adz r0 = new adz
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.k
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.m
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2f
            odz r8 = r0.j
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            defpackage.hzg.W(r10)
            goto L8a
        L2f:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r5
        L35:
            odz r8 = r0.j
            odz r9 = r0.i
            nx20 r2 = r0.h
            defpackage.hzg.W(r10)
            goto L69
        L3f:
            defpackage.hzg.W(r10)
            odz r8 = r8.c
            java.util.concurrent.atomic.AtomicReference r10 = r8.r
            r10.set(r9)
            g650 r10 = r8.c()
            s74 r2 = r8.b()
            k1f[] r6 = new defpackage.k1f[r3]
            r7 = 0
            r6[r7] = r10
            r6[r4] = r2
            r0.h = r9
            r0.i = r8
            r0.j = r8
            r0.m = r4
            java.lang.Object r10 = defpackage.syi.B(r6, r0)
            if (r10 != r1) goto L67
            goto L89
        L67:
            r2 = r9
            r9 = r8
        L69:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L8a
            java.lang.String r10 = "TrackRecorderClient"
            java.lang.String r4 = "Wearable APIs ready"
            defpackage.y.a(r10, r4)
            r9.a()
            r0.h = r5
            r0.i = r5
            r0.j = r5
            r0.m = r3
            java.lang.Object r8 = r8.k(r2, r0)
            if (r8 != r1) goto L8a
        L89:
            return r1
        L8a:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zcz.b(nx20, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object d(Pair pair, Continuation continuation) {
        ycz yczVar;
        dez dezVar;
        odz odzVar;
        boolean z;
        odz odzVar2;
        if (continuation instanceof ycz) {
            yczVar = (ycz) continuation;
            int i = yczVar.n;
            if ((i & Level.ALL_INT) != 0) {
                yczVar.n = i - Level.ALL_INT;
            } else {
                yczVar = new ycz(this, continuation);
            }
        } else {
            yczVar = new ycz(this, continuation);
        }
        Object obj = yczVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = yczVar.n;
        if (i2 == 0) {
            hzg.W(obj);
            dez dezVar2 = (dez) pair.b;
            boolean zBooleanValue = ((Boolean) pair.c).booleanValue();
            odz odzVar3 = this.c;
            k1f[] k1fVarArr = {odzVar3.c(), odzVar3.b()};
            yczVar.h = dezVar2;
            yczVar.i = odzVar3;
            yczVar.j = odzVar3;
            yczVar.k = zBooleanValue;
            yczVar.n = 1;
            Object objB = syi.B(k1fVarArr, yczVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
            dezVar = dezVar2;
            obj = objB;
            odzVar = odzVar3;
            z = zBooleanValue;
            odzVar2 = odzVar;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = yczVar.k;
            odzVar2 = yczVar.j;
            odzVar = yczVar.i;
            dezVar = yczVar.h;
            hzg.W(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            y.a("TrackRecorderClient", "Wearable APIs ready");
            odzVar.a();
            if (odzVar2.s.get()) {
                ln1.f0(odzVar2.b, odzVar2.c, null, new kdz(odzVar2, dezVar, z, null), 2);
            }
        }
        return Unit.a;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        odz odzVar = this.c;
        switch (b) {
            case 0:
                return d((Pair) obj, continuation);
            case 1:
                return b((nx20) obj, continuation);
            case 2:
                ((Boolean) obj).getClass();
                Object objD = odzVar.d(continuation);
                return objD == vo6.COROUTINE_SUSPENDED ? objD : Unit.a;
            case 3:
                odzVar.h(((Boolean) obj).booleanValue());
                return Unit.a;
            default:
                String str = (String) obj;
                str.getClass();
                Object objJ = odzVar.j(str, continuation);
                return objJ == vo6.COROUTINE_SUSPENDED ? objJ : Unit.a;
        }
    }
}
