package defpackage;

import android.content.Context;
import android.os.Bundle;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ltv {
    public static final jtv c = new jtv();
    public static final izq d = ut3.K0(irv.b, new vn2(bro.m), 12);
    public final c6j a;
    public final g0t b;

    public ltv(a3d a3dVar, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, n3d n3dVar) {
        a3dVar.getClass();
        coroutineContext.getClass();
        coroutineContext2.getClass();
        n3dVar.getClass();
        a3dVar.a();
        Context context = a3dVar.a;
        context.getClass();
        rrv rrvVar = rrv.a;
        wp1 wp1VarA = rrv.a(a3dVar);
        c6j c6jVar = new c6j(context);
        c9j c9jVar = new c9j(wp1VarA, coroutineContext);
        dgh[] dghVarArr = jtv.a;
        c.getClass();
        g0t g0tVar = new g0t(coroutineContext2, n3dVar, wp1VarA, c9jVar, (k98) d.getValue(context, jtv.a[0]));
        this.a = c6jVar;
        this.b = g0tVar;
    }

    public final double a() {
        Bundle bundle = (Bundle) this.a.c;
        Double dValueOf = bundle.containsKey("firebase_sessions_sampling_rate") ? Double.valueOf(bundle.getDouble("firebase_sessions_sampling_rate")) : null;
        if (dValueOf != null) {
            double dDoubleValue = dValueOf.doubleValue();
            if (0.0d <= dDoubleValue && dDoubleValue <= 1.0d) {
                return dDoubleValue;
            }
        }
        hqv hqvVar = this.b.b().b;
        if (hqvVar == null) {
            Intrinsics.l("sessionConfigs");
            throw null;
        }
        Double d2 = hqvVar.b;
        if (d2 != null) {
            double dDoubleValue2 = d2.doubleValue();
            if (0.0d <= dDoubleValue2 && dDoubleValue2 <= 1.0d) {
                return dDoubleValue2;
            }
        }
        return 1.0d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        if (r6.c(r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.yk6 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.ktv
            if (r0 == 0) goto L13
            r0 = r7
            ktv r0 = (defpackage.ktv) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            ktv r0 = new ktv
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r7)
            goto L52
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L31:
            ltv r6 = r0.h
            defpackage.hzg.W(r7)
            goto L45
        L37:
            defpackage.hzg.W(r7)
            r0.h = r6
            r0.k = r5
            kotlin.Unit r7 = defpackage.szi.e0()
            if (r7 != r1) goto L45
            goto L51
        L45:
            g0t r6 = r6.b
            r0.h = r3
            r0.k = r4
            java.lang.Object r6 = r6.c(r0)
            if (r6 != r1) goto L52
        L51:
            return r1
        L52:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ltv.b(yk6):java.lang.Object");
    }
}
