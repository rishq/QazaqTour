package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wph {
    public final ofy a;
    public final yza b;
    public final kda c;
    public final nv5 d;
    public final dc8 e;
    public final dc8 f;
    public final vs5 g;
    public final io6 h;

    public wph(ofy ofyVar, yza yzaVar, kda kdaVar, nv5 nv5Var, dc8 dc8Var, dc8 dc8Var2, vs5 vs5Var, io6 io6Var) {
        this.a = ofyVar;
        this.b = yzaVar;
        this.c = kdaVar;
        this.d = nv5Var;
        this.e = dc8Var;
        this.f = dc8Var2;
        this.g = vs5Var;
        this.h = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(List list, yk6 yk6Var) {
        tph tphVar;
        Object fctVar;
        if (yk6Var instanceof tph) {
            tphVar = (tph) yk6Var;
            int i = tphVar.k;
            if ((i & Level.ALL_INT) != 0) {
                tphVar.k = i - Level.ALL_INT;
            } else {
                tphVar = new tph(this, yk6Var);
            }
        } else {
            tphVar = new tph(this, yk6Var);
        }
        Object obj = tphVar.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = tphVar.k;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                ect ectVar = gct.c;
                tphVar.h = list;
                tphVar.k = 1;
                if (c(list, tphVar) == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                list = tphVar.h;
                hzg.W(obj);
            }
            fctVar = Unit.a;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            tfj.k(this.a.a(), "LandMarkLensPoisRepositoryImpl", "Error inserting on DB poi: " + list, thB, null, null, 24);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009f, code lost:
    
        if (a((java.util.List) r15, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.vie r14, defpackage.yk6 r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof defpackage.uph
            if (r0 == 0) goto L13
            r0 = r15
            uph r0 = (defpackage.uph) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            uph r0 = new uph
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2c
            defpackage.hzg.W(r15)
            goto La2
        L2c:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r13)
            return r5
        L32:
            vie r14 = r0.h
            defpackage.hzg.W(r15)
            gct r15 = (defpackage.gct) r15
            java.lang.Object r15 = r15.b
            goto L6c
        L3c:
            defpackage.hzg.W(r15)
            jda r15 = new jda
            gda r2 = new gda
            double r6 = r14.b
            double r8 = r14.c
            r2.<init>(r6, r8)
            ida r6 = new ida
            r6.<init>(r2)
            r15.<init>(r6)
            g60 r2 = new g60
            r6 = 27
            r2.<init>(r13, r15, r5, r6)
            tzf r15 = new tzf
            r6 = 7
            r15.<init>(r13, r5, r6)
            r0.h = r14
            r0.l = r4
            yza r4 = r13.b
            java.lang.Object r15 = r4.a(r2, r15, r0)
            if (r15 != r1) goto L6c
            goto La1
        L6c:
            java.lang.Throwable r9 = defpackage.gct.b(r15)
            if (r9 != 0) goto L73
            goto L92
        L73:
            ofy r15 = r13.a
            tfj r6 = r15.a()
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r2 = "Error searching for POIs at "
            r15.<init>(r2)
            r15.append(r14)
            java.lang.String r8 = r15.toString()
            r11 = 0
            r12 = 24
            java.lang.String r7 = "LandMarkLensPoisRepositoryImpl"
            r10 = 0
            defpackage.tfj.k(r6, r7, r8, r9, r10, r11, r12)
            y9a r15 = defpackage.y9a.b
        L92:
            r14 = r15
            java.util.List r14 = (java.util.List) r14
            r0.h = r5
            r0.i = r15
            r0.l = r3
            java.lang.Object r13 = r13.a(r14, r0)
            if (r13 != r1) goto La2
        La1:
            return r1
        La2:
            kotlin.Unit r13 = kotlin.Unit.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wph.b(vie, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(List list, yk6 yk6Var) {
        vph vphVar;
        Iterator it;
        if (yk6Var instanceof vph) {
            vphVar = (vph) yk6Var;
            int i = vphVar.k;
            if ((i & Level.ALL_INT) != 0) {
                vphVar.k = i - Level.ALL_INT;
            } else {
                vphVar = new vph(this, yk6Var);
            }
        } else {
            vphVar = new vph(this, yk6Var);
        }
        Object obj = vphVar.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = vphVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            it = list.iterator();
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = vphVar.h;
            hzg.W(obj);
        }
        while (it.hasNext()) {
            ypa[] ypaVarArr = {(ypa) it.next()};
            vphVar.h = it;
            vphVar.k = 1;
            dc8 dc8Var = this.e;
            Object objZ0 = khg.z0(dc8Var.a, false, true, new ob8(dc8Var, ypaVarArr, (byte) 8), vphVar);
            if (objZ0 != vo6.COROUTINE_SUSPENDED) {
                objZ0 = Unit.a;
            }
            if (objZ0 == obj2) {
                return obj2;
            }
        }
        return Unit.a;
    }
}
