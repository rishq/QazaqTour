package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kf10 {
    public final hm2 a;
    public final phm b;
    public final to6 c;
    public final io6 d;
    public final oil e = uq50.f();
    public final LinkedHashMap f = new LinkedHashMap();
    public final m4w g;
    public final bps h;

    public kf10(hm2 hm2Var, phm phmVar, to6 to6Var, io6 io6Var) {
        this.a = hm2Var;
        this.b = phmVar;
        this.c = to6Var;
        this.d = io6Var;
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.g = m4wVarC;
        this.h = new bps();
        uq50.O(new ced(o41.t(m4wVarC, 1000L), new j5z(this, null, (byte) 12), (byte) 2), to6Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Map map, yk6 yk6Var) {
        df10 df10Var;
        w9n w9nVar;
        if (yk6Var instanceof df10) {
            df10Var = (df10) yk6Var;
            int i = df10Var.k;
            if ((i & Level.ALL_INT) != 0) {
                df10Var.k = i - Level.ALL_INT;
            } else {
                df10Var = new df10(this, yk6Var);
            }
        } else {
            df10Var = new df10(this, yk6Var);
        }
        Object objK = df10Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = df10Var.k;
        if (i2 == 0) {
            hzg.W(objK);
            df10Var.h = map;
            df10Var.k = 1;
            objK = this.b.K(this.a.k.p(), df10Var);
            if (objK == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            map = df10Var.h;
            hzg.W(objK);
        }
        ban banVar = objK instanceof ban ? (ban) objK : null;
        if (banVar == null || (w9nVar = banVar.a) == null) {
            return null;
        }
        List<mcn> list = w9nVar.b;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        for (mcn mcnVar : list) {
            arrayList.add(new mcn(mcnVar.a, ((Boolean) map.getOrDefault(mcnVar.a, Boolean.valueOf(mcnVar.b))).booleanValue()));
        }
        List list2 = w9nVar.a;
        list2.getClass();
        return new w9n(list2, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0073, code lost:
    
        if (r8.g.emit(r9, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.mcn r9, defpackage.yk6 r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.jf10
            if (r0 == 0) goto L13
            r0 = r10
            jf10 r0 = (defpackage.jf10) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            jf10 r0 = new jf10
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L35
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r10)
            goto L76
        L2b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r5
        L31:
            defpackage.hzg.W(r10)
            goto L69
        L35:
            defpackage.hzg.W(r10)
            ocn r10 = r9.a
            boolean r2 = r9.b
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Requested update of notification setting "
            r6.<init>(r7)
            r6.append(r10)
            java.lang.String r10 = " to enabled: "
            r6.append(r10)
            r6.append(r2)
            java.lang.String r10 = r6.toString()
            java.lang.String r2 = "UpdateNotificationSettings"
            defpackage.y.a(r2, r10)
            wxo r10 = new wxo
            r2 = 18
            r10.<init>(r8, r9, r5, r2)
            r0.j = r4
            io6 r9 = r8.d
            java.lang.Object r9 = defpackage.ln1.K0(r9, r10, r0)
            if (r9 != r1) goto L69
            goto L75
        L69:
            kotlin.Unit r9 = kotlin.Unit.a
            r0.j = r3
            m4w r8 = r8.g
            java.lang.Object r8 = r8.emit(r9, r0)
            if (r8 != r1) goto L76
        L75:
            return r1
        L76:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf10.b(mcn, yk6):java.lang.Object");
    }
}
