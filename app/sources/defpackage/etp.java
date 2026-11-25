package defpackage;

import android.content.Context;
import ch.qos.logback.classic.Level;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class etp implements osp {
    public final hzq b;
    public final e6x c = al6.O(jaa.b);
    public final z340 d = new z340((byte) 29);

    public etp(Context context) {
        this.b = ofj.x(new zs4(context, (byte) 9));
    }

    public static d0r h(String str) {
        return new d0r(rr4.l("custom_variants:", str));
    }

    public static List i(ghl ghlVar, String str) {
        Object fctVar;
        String str2 = (String) ghlVar.c(h(str));
        if (str2 == null) {
            return y9a.b;
        }
        try {
            ect ectVar = gct.c;
            t8h t8hVar = u8h.d;
            t8hVar.getClass();
            fctVar = (List) t8hVar.b(new a52(nsp.Companion.serializer(), (byte) 0), str2);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (fctVar instanceof fct) {
            fctVar = null;
        }
        List list = (List) fctVar;
        return list == null ? y9a.b : list;
    }

    @Override // defpackage.osp
    public final ycd a() {
        return j740.v(new xsp(this.b.a.getData(), this, (byte) 1));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0091, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0092, code lost:
    
        r10 = r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [isp, x3b] */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v5 */
    @Override // defpackage.osp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.isp r10, kotlin.coroutines.Continuation r11) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.ctp
            if (r0 == 0) goto L13
            r0 = r11
            ctp r0 = (defpackage.ctp) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L1a
        L13:
            ctp r0 = new ctp
            yk6 r11 = (defpackage.yk6) r11
            r0.<init>(r9, r11)
        L1a:
            java.lang.Object r11 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 2
            r4 = 1
            e6x r5 = r9.c
            r6 = 0
            if (r2 == 0) goto L49
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L36
            java.lang.Object r9 = r0.i
            java.lang.String r10 = r0.h
            defpackage.hzg.W(r11)     // Catch: java.lang.Throwable -> L33
            goto L8d
        L33:
            r9 = move-exception
            goto La7
        L36:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            return r6
        L3c:
            java.lang.String r10 = r0.h
            defpackage.hzg.W(r11)     // Catch: java.lang.Throwable -> L33
            gct r11 = (defpackage.gct) r11     // Catch: java.lang.Throwable -> L33
            java.lang.Object r11 = r11.b     // Catch: java.lang.Throwable -> L33
            r8 = r11
            r11 = r10
            r10 = r8
            goto L6c
        L49:
            defpackage.hzg.W(r11)
            java.lang.String r11 = r10.a
        L4e:
            java.lang.Object r2 = r5.getValue()
            r7 = r2
            java.util.Set r7 = (java.util.Set) r7
            java.util.LinkedHashSet r7 = defpackage.nuv.g(r11, r7)
            boolean r2 = r5.k(r2, r7)
            if (r2 == 0) goto L4e
            z340 r2 = r9.d     // Catch: java.lang.Throwable -> L91
            r0.h = r11     // Catch: java.lang.Throwable -> L91
            r0.l = r4     // Catch: java.lang.Throwable -> L91
            java.lang.Object r10 = r2.x(r10, r0)     // Catch: java.lang.Throwable -> L91
            if (r10 != r1) goto L6c
            goto L8a
        L6c:
            ect r2 = defpackage.gct.c     // Catch: java.lang.Throwable -> L91
            boolean r2 = r10 instanceof defpackage.fct     // Catch: java.lang.Throwable -> L91
            if (r2 != 0) goto L94
            r2 = r10
            d4b r2 = (defpackage.d4b) r2     // Catch: java.lang.Throwable -> L91
            hzq r9 = r9.b     // Catch: java.lang.Throwable -> L91
            n4l r4 = new n4l     // Catch: java.lang.Throwable -> L91
            r7 = 11
            r4.<init>(r11, r2, r6, r7)     // Catch: java.lang.Throwable -> L91
            r0.h = r11     // Catch: java.lang.Throwable -> L91
            r0.i = r10     // Catch: java.lang.Throwable -> L91
            r0.l = r3     // Catch: java.lang.Throwable -> L91
            java.lang.Object r9 = defpackage.jq6.x(r9, r4, r0)     // Catch: java.lang.Throwable -> L91
            if (r9 != r1) goto L8b
        L8a:
            return r1
        L8b:
            r9 = r10
            r10 = r11
        L8d:
            r8 = r10
            r10 = r9
            r9 = r8
            goto L95
        L91:
            r9 = move-exception
            r10 = r11
            goto La7
        L94:
            r9 = r11
        L95:
            java.lang.Object r11 = r5.getValue()
            r0 = r11
            java.util.Set r0 = (java.util.Set) r0
            java.util.LinkedHashSet r0 = defpackage.nuv.e(r9, r0)
            boolean r11 = r5.k(r11, r0)
            if (r11 == 0) goto L95
            return r10
        La7:
            java.lang.Object r11 = r5.getValue()
            r0 = r11
            java.util.Set r0 = (java.util.Set) r0
            java.util.LinkedHashSet r0 = defpackage.nuv.e(r10, r0)
            boolean r11 = r5.k(r11, r0)
            if (r11 != 0) goto Lb9
            goto La7
        Lb9:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.etp.b(isp, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.osp
    public final ycd c() {
        return new nfd(new xsp(this.b.a.getData(), this, (byte) 0), this.c, new e6m(3, (Continuation) null, (byte) 12));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.osp
    public final Object d(String str, String str2, Continuation continuation) {
        psp pspVar;
        if (continuation instanceof psp) {
            pspVar = (psp) continuation;
            int i = pspVar.j;
            if ((i & Level.ALL_INT) != 0) {
                pspVar.j = i - Level.ALL_INT;
            } else {
                pspVar = new psp(this, (yk6) continuation);
            }
        } else {
            pspVar = new psp(this, (yk6) continuation);
        }
        Object obj = pspVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = pspVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            zx5 zx5Var = new zx5((Object) this, (Object) str, (Object) str2, (Continuation) null, (byte) 16);
            pspVar.j = 1;
            if (jq6.x(this.b, zx5Var, pspVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    @Override // defpackage.osp
    public final ycd e(String str) {
        return j740.v(new nfd(new ssp(this.b.a.getData(), this, str, (byte) 0), new d1o(this.c, str, (byte) 16), new v61(3, (Continuation) null, (byte) 14)));
    }

    @Override // defpackage.osp
    public final ycd f(String str) {
        return j740.v(new ssp(this.b.a.getData(), this, str, (byte) 1));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.osp
    public final Object g(String str, String str2, nsp nspVar, Continuation continuation) {
        dtp dtpVar;
        if (continuation instanceof dtp) {
            dtpVar = (dtp) continuation;
            int i = dtpVar.j;
            if ((i & Level.ALL_INT) != 0) {
                dtpVar.j = i - Level.ALL_INT;
            } else {
                dtpVar = new dtp(this, (yk6) continuation);
            }
        } else {
            dtpVar = new dtp(this, (yk6) continuation);
        }
        Object obj = dtpVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = dtpVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            mc2 mc2Var = new mc2(this, str, str2, nspVar, null, (byte) 10);
            dtpVar.j = 1;
            if (jq6.x(this.b, mc2Var, dtpVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }
}
