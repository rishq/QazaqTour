package defpackage;

import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00022\u00020\u00022\u00020\u00032\u00020\u0002¨\u0006\u0004"}, d2 = {"Lztd;", "Lbl20;", "", "Lhso;", "feature-for-you-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ztd extends bl20 implements bsd, hso {
    public final /* synthetic */ pxm c;
    public final /* synthetic */ ctd d;
    public final /* synthetic */ urd e;
    public final /* synthetic */ dz2 f;
    public final zt9 g;
    public boolean h;
    public final Set i;

    public ztd(s9 s9Var, pxm pxmVar, ctd ctdVar, ktd ktdVar, zt9 zt9Var, dz2 dz2Var, urd urdVar) {
        ctd ctdVar2;
        s9Var.getClass();
        this.c = pxmVar;
        this.d = ctdVar;
        this.e = urdVar;
        this.f = dz2Var;
        this.g = zt9Var;
        ws10 ws10Var = s9Var.a.k;
        ws10Var.getClass();
        long jP = ws10Var.p();
        byte b = 1;
        this.i = w52.a0(new bsd[]{ctdVar, ktdVar});
        mr4 mr4VarG = a930.G(this);
        byte b2 = 3;
        if (ctdVar.o) {
            ctdVar2 = ctdVar;
        } else {
            ctdVar.o = true;
            Continuation continuation = null;
            ctdVar2 = ctdVar;
            uq50.O(new ced(j740.v(ued.c(ctdVar.l, new zsd(jP, ctdVar2, continuation, (byte) 0))), new hkd(ctdVar2, continuation, b2), (byte) 2), mr4VarG);
        }
        if (!ktdVar.f) {
            ktdVar.f = true;
            Continuation continuation2 = null;
            uq50.O(new ced(j740.v(new nfd(j740.v(new p2d(ktdVar.b.a(), (byte) 4)), ktdVar.c.l(), new f75(b2, continuation2, b))), new hkd((Object) ktdVar, continuation2, (byte) 4), (byte) 2), mr4VarG);
        }
        mr4 mr4VarG2 = a930.G(this);
        C6(mr4VarG2, ctdVar2.i, new iqc((byte) 10));
        C6(mr4VarG2, ktdVar.e, new iqc((byte) 11));
        C6(mr4VarG2, ctdVar2.k, new iqc((byte) 12));
    }

    public final void B6(asd asdVar) {
        ln1.f0(a930.G(this), null, null, new lfc((Object) this, (Object) asdVar, (Continuation) null, (byte) 19), 3);
    }

    public final m7h C6(mr4 mr4Var, c6x c6xVar, Function2 function2) {
        c6xVar.getClass();
        pxm pxmVar = this.c;
        pxmVar.getClass();
        return uq50.O(new ced(c6xVar, new snc((Object) pxmVar, (Object) function2, (Continuation) null, (byte) 5), (byte) 2), mr4Var);
    }

    @Override // defpackage.hso
    public final void R2(p3h p3hVar) {
        this.e.R2(p3hVar);
    }

    @Override // defpackage.hso
    public final void g2(long j) {
        this.e.g2(j);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    /* JADX WARN: Code duplicated, block: B:35:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:? A[LOOP:0: B:27:0x0063->B:37:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0055, code lost:
    
        if (r6 == r1) goto L31;
     */
    @Override // defpackage.bsd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r4(defpackage.asd r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.ytd
            if (r0 == 0) goto L13
            r0 = r8
            ytd r0 = (defpackage.ytd) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L1a
        L13:
            ytd r0 = new ytd
            yk6 r8 = (defpackage.yk6) r8
            r0.<init>(r6, r8)
        L1a:
            java.lang.Object r8 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3b
            if (r2 == r4) goto L37
            if (r2 != r3) goto L31
            java.util.Iterator r6 = r0.i
            asd r7 = r0.h
            defpackage.hzg.W(r8)
            goto L63
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r5
        L37:
            defpackage.hzg.W(r8)
            goto L58
        L3b:
            defpackage.hzg.W(r8)
            boolean r8 = r7 instanceof defpackage.ai6
            if (r8 == 0) goto L5b
            r0.h = r5
            r0.l = r4
            ctd r7 = r6.d
            java.util.List r7 = r7.m
            dz2 r6 = r6.f
            java.lang.Object r6 = r6.b(r7, r0)
            if (r6 != r1) goto L53
            goto L55
        L53:
            kotlin.Unit r6 = kotlin.Unit.a
        L55:
            if (r6 != r1) goto L58
            goto L7b
        L58:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L5b:
            java.util.Set r6 = r6.i
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L63:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L7c
            java.lang.Object r8 = r6.next()
            bsd r8 = (defpackage.bsd) r8
            r0.h = r7
            r0.i = r6
            r0.l = r3
            java.lang.Object r8 = r8.r4(r7, r0)
            if (r8 != r1) goto L63
        L7b:
            return r1
        L7c:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ztd.r4(asd, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.hso
    public final void t6(long j) {
        this.e.t6(j);
    }
}
