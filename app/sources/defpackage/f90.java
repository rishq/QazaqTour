package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f90 implements hhm, eum {
    public final grf b;
    public final x7s c;
    public final fgr d;
    public final yif e;
    public final zoe f;
    public final e6x g;
    public final g1s h;
    public final e6x i;

    public f90(grf grfVar, x7s x7sVar, fgr fgrVar, yif yifVar, zoe zoeVar, io6 io6Var, mr4 mr4Var) {
        x7sVar.getClass();
        fgrVar.getClass();
        yifVar.getClass();
        zoeVar.getClass();
        io6Var.getClass();
        this.b = grfVar;
        this.c = x7sVar;
        this.d = fgrVar;
        this.e = yifVar;
        this.f = zoeVar;
        e6x e6xVarO = al6.O(new p90());
        this.g = e6xVarO;
        this.h = oo3.s(e6xVarO);
        this.i = al6.O(y9a.b);
        Continuation continuation = null;
        ln1.f0(mr4Var, null, null, new w80(this, continuation, (byte) 0), 3);
        ln1.f0(mr4Var, null, null, new w80(this, continuation, (byte) 1), 3);
        ln1.f0(mr4Var, null, null, new w80(this, continuation, (byte) 2), 3);
        ln1.f0(mr4Var, io6Var, null, new w80(this, continuation, (byte) 3), 2);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        e6x e6xVar;
        Object value;
        fhmVar.getClass();
        if (fhmVar instanceof b68) {
            List list = ((b68) fhmVar).b;
            do {
                e6xVar = this.g;
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, p90.a((p90) value, isg.c0(list), null, false, false, false, null, 62)));
            return;
        }
        boolean z = fhmVar instanceof f68;
        e6x e6xVar2 = this.i;
        if (z) {
            e6xVar2.l(((f68) fhmVar).b);
        } else if (fhmVar.equals(vjm.b)) {
            e6xVar2.l(y9a.b);
        }
    }

    @Override // defpackage.eum
    public final bum a(bum bumVar, Object obj) {
        p90 p90Var = (p90) obj;
        p90Var.getClass();
        return bum.a(bumVar, p90Var, null, null, false, null, 30);
    }

    @Override // defpackage.eum
    public final ycd b() {
        return this.h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00bd, code lost:
    
        if (((defpackage.ycd) r1).collect(r4, r2) == r3) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.yk6 r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            boolean r2 = r1 instanceof defpackage.e90
            if (r2 == 0) goto L17
            r2 = r1
            e90 r2 = (defpackage.e90) r2
            int r3 = r2.j
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.j = r3
            goto L1c
        L17:
            e90 r2 = new e90
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.h
            vo6 r3 = defpackage.vo6.COROUTINE_SUSPENDED
            int r4 = r2.j
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L3a
            if (r4 == r6) goto L36
            if (r4 != r5) goto L2f
            defpackage.hzg.W(r1)
            goto Lc0
        L2f:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            r0 = 0
            return r0
        L36:
            defpackage.hzg.W(r1)
            goto Lae
        L3a:
            defpackage.hzg.W(r1)
            com.qazaqtour.shared.premium.upsell.ui.embedded.NavigatorAlongTheTrailUpsell$Type r1 = com.qazaqtour.shared.premium.upsell.ui.embedded.NavigatorAlongTheTrailUpsell$Type.a
            r2.j = r6
            zoe r4 = r0.f
            r4.getClass()
            r1.getClass()
            u2m r1 = r4.c
            yif r4 = r1.a
            uee r7 = defpackage.uee.b
            zif r4 = (defpackage.zif) r4
            oh4 r7 = r4.a(r7)
            dfe r8 = defpackage.dfe.b
            oh4 r4 = r4.a(r8)
            dte r8 = r1.c
            oh4 r8 = r8.a()
            j6b r11 = r1.d
            jaw r12 = defpackage.jaw.i
            r11.getClass()
            r12.getClass()
            a6b r10 = new a6b
            r13 = 0
            r10.<init>(r6, r13, r5)
            g1s r15 = r11.d
            swy r9 = r11.c
            ycd r9 = r9.a(r12)
            r14 = r9
            fo7 r9 = new fo7
            r16 = r14
            r14 = 3
            r5 = r16
            r9.<init>(r10, r11, r12, r13, r14)
            nfd r10 = new nfd
            r10.<init>(r15, r5, r9)
            ycd r5 = defpackage.j740.v(r10)
            io6 r9 = r11.a
            ycd r5 = defpackage.p45.G(r5, r9)
            hwl r9 = new hwl
            r10 = 5
            r9.<init>(r10, r13, r6)
            t23 r4 = defpackage.ut3.f0(r7, r4, r8, r5, r9)
            ycd r4 = defpackage.j740.v(r4)
            w8l r5 = new w8l
            r6 = 7
            r5.<init>(r1, r13, r6)
            oh4 r1 = defpackage.ued.a(r4, r5)
            if (r1 != r3) goto Lae
            goto Lbf
        Lae:
            ycd r1 = (defpackage.ycd) r1
            b90 r4 = new b90
            r5 = 3
            r4.<init>(r0, r5)
            r0 = 2
            r2.j = r0
            java.lang.Object r0 = r1.collect(r4, r2)
            if (r0 != r3) goto Lc0
        Lbf:
            return r3
        Lc0:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f90.c(yk6):java.lang.Object");
    }

    public final cpy d(double d) {
        n3l n3lVar = new n3l(d);
        if (d < 0.0d) {
            n3lVar = null;
        }
        return this.d.a(new n3l(n3lVar != null ? n3lVar.a : 0.0d), true, dgr.a);
    }
}
