package defpackage;

import android.net.Uri;
import ch.qos.logback.classic.Level;
import java.io.File;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tsk extends bl20 {
    public final jo4 c;
    public final vm6 d;
    public final lm6 e;
    public final hze f;
    public final bpe g;
    public final e6x h;
    public final g1s i;

    public tsk(jo4 jo4Var, vm6 vm6Var, lm6 lm6Var, hze hzeVar, bpe bpeVar) {
        jo4Var.getClass();
        vm6Var.getClass();
        hzeVar.getClass();
        bpeVar.getClass();
        this.c = jo4Var;
        this.d = vm6Var;
        this.e = lm6Var;
        this.f = hzeVar;
        this.g = bpeVar;
        e6x e6xVarO = al6.O(new lsk(false, y9a.b));
        this.h = e6xVarO;
        this.i = oo3.s(e6xVarO);
    }

    public static kqk B6(Uri uri, String str, Throwable th, String str2) {
        String string = uri.toString();
        string.getClass();
        String strA = tos.a.b(th.getClass()).A();
        String message = th.getMessage();
        if (message == null) {
            message = "no message";
        }
        return new kqk(string, str, d6e.o(strA, ": ", message), str2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0070, code lost:
    
        if (r9 == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C6(android.net.Uri r8, defpackage.yk6 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.psk
            if (r0 == 0) goto L13
            r0 = r9
            psk r0 = (defpackage.psk) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            psk r0 = new psk
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L41
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r9)
            goto L73
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r5
        L31:
            java.lang.String r8 = r0.i
            android.net.Uri r2 = r0.h
            defpackage.hzg.W(r9)
            gct r9 = (defpackage.gct) r9
            java.lang.Object r9 = r9.b
            r6 = r9
            r9 = r8
            r8 = r2
            r2 = r6
            goto L5e
        L41:
            defpackage.hzg.W(r9)
            java.util.UUID r9 = java.util.UUID.randomUUID()
            java.lang.String r9 = r9.toString()
            r9.getClass()
            r0.h = r8
            r0.i = r9
            r0.l = r4
            lm6 r2 = r7.e
            java.lang.Object r2 = r2.c(r8, r9, r0)
            if (r2 != r1) goto L5e
            goto L72
        L5e:
            java.lang.Throwable r4 = defpackage.gct.b(r2)
            if (r4 != 0) goto L76
            im6 r2 = (defpackage.im6) r2
            r0.h = r5
            r0.i = r5
            r0.l = r3
            java.lang.Object r9 = r7.E6(r8, r9, r2, r0)
            if (r9 != r1) goto L73
        L72:
            return r1
        L73:
            oqk r9 = (defpackage.oqk) r9
            return r9
        L76:
            kqk r7 = B6(r8, r9, r4, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tsk.C6(android.net.Uri, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0070, code lost:
    
        if (r9 == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D6(android.net.Uri r8, defpackage.yk6 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.qsk
            if (r0 == 0) goto L13
            r0 = r9
            qsk r0 = (defpackage.qsk) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            qsk r0 = new qsk
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L41
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r9)
            goto L73
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r5
        L31:
            java.lang.String r8 = r0.i
            android.net.Uri r2 = r0.h
            defpackage.hzg.W(r9)
            gct r9 = (defpackage.gct) r9
            java.lang.Object r9 = r9.b
            r6 = r9
            r9 = r8
            r8 = r2
            r2 = r6
            goto L5e
        L41:
            defpackage.hzg.W(r9)
            java.util.UUID r9 = java.util.UUID.randomUUID()
            java.lang.String r9 = r9.toString()
            r9.getClass()
            r0.h = r8
            r0.i = r9
            r0.l = r4
            vm6 r2 = r7.d
            java.lang.Object r2 = r2.b(r8, r9, r0)
            if (r2 != r1) goto L5e
            goto L72
        L5e:
            java.lang.Throwable r4 = defpackage.gct.b(r2)
            if (r4 != 0) goto L76
            java.io.File r2 = (java.io.File) r2
            r0.h = r5
            r0.i = r5
            r0.l = r3
            java.lang.Object r9 = r7.F6(r8, r9, r2, r0)
            if (r9 != r1) goto L73
        L72:
            return r1
        L73:
            oqk r9 = (defpackage.oqk) r9
            return r9
        L76:
            kqk r7 = B6(r8, r9, r4, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tsk.D6(android.net.Uri, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object E6(Uri uri, String str, im6 im6Var, yk6 yk6Var) {
        rsk rskVar;
        boolean z;
        String str2;
        String str3;
        long j;
        boolean z2;
        String str4;
        if (yk6Var instanceof rsk) {
            rskVar = (rsk) yk6Var;
            int i = rskVar.p;
            if ((i & Level.ALL_INT) != 0) {
                rskVar.p = i - Level.ALL_INT;
            } else {
                rskVar = new rsk(this, yk6Var);
            }
        } else {
            rskVar = new rsk(this, yk6Var);
        }
        Object obj = rskVar.n;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = rskVar.p;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            String string = uri.toString();
            string.getClass();
            File file = im6Var.a;
            String path = file.getPath();
            path.getClass();
            long length = file.length();
            boolean z3 = im6Var.b;
            boolean z4 = im6Var.c;
            rskVar.h = string;
            rskVar.i = str;
            rskVar.j = path;
            rskVar.k = length;
            rskVar.l = z3;
            rskVar.m = z4;
            rskVar.p = 1;
            bpe bpeVar = this.g;
            Object objK0 = ln1.K0(bpeVar.b, new hkd(file, bpeVar, continuation, (byte) 16), rskVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
            z = z4;
            str2 = string;
            str3 = path;
            j = length;
            z2 = z3;
            str4 = str;
            obj = objK0;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z5 = rskVar.m;
            boolean z6 = rskVar.l;
            long j2 = rskVar.k;
            String str5 = rskVar.j;
            String str6 = rskVar.i;
            String str7 = rskVar.h;
            hzg.W(obj);
            z = z5;
            z2 = z6;
            str2 = str7;
            j = j2;
            str3 = str5;
            str4 = str6;
        }
        return new lqk(str2, str4, str3, j, z2, z, (ape) obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object F6(Uri uri, String str, File file, yk6 yk6Var) {
        ssk sskVar;
        Object objB;
        if (yk6Var instanceof ssk) {
            sskVar = (ssk) yk6Var;
            int i = sskVar.m;
            if ((i & Level.ALL_INT) != 0) {
                sskVar.m = i - Level.ALL_INT;
            } else {
                sskVar = new ssk(this, yk6Var);
            }
        } else {
            sskVar = new ssk(this, yk6Var);
        }
        Object obj = sskVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = sskVar.m;
        if (i2 == 0) {
            hzg.W(obj);
            sskVar.h = uri;
            sskVar.i = str;
            sskVar.j = file;
            sskVar.m = 1;
            objB = this.f.b(file, sskVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            file = sskVar.j;
            str = sskVar.i;
            uri = sskVar.h;
            hzg.W(obj);
            objB = ((gct) obj).b;
        }
        String str2 = str;
        Throwable thB = gct.b(objB);
        if (thB != null) {
            return B6(uri, str2, thB, file.getPath());
        }
        String string = uri.toString();
        string.getClass();
        String path = file.getPath();
        path.getClass();
        return new nqk(string, str2, path, file.length(), (wh20) objB);
    }
}
