package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vvm extends n7l implements fr00, nvm {
    public nvm p;
    public qvm q;
    public vvm r;
    public final String s;

    public vvm(nvm nvmVar, qvm qvmVar) {
        this.p = nvmVar;
        this.q = qvmVar == null ? new qvm() : qvmVar;
        this.s = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    @Override // defpackage.nvm
    public final long A(int i, long j) {
        vvm vvmVarD1 = this.o ? d1() : null;
        long jA = vvmVarD1 != null ? vvmVarD1.A(i, j) : 0L;
        return z1o.i(jA, this.p.A(i, z1o.h(j, jA)));
    }

    @Override // defpackage.n7l
    public final void U0() {
        qvm qvmVar = this.q;
        qvmVar.a = this;
        qvmVar.b = null;
        this.r = null;
        qvmVar.c = new v91(this, HttpConstants.CR);
        qvmVar.d = Q0();
    }

    @Override // defpackage.n7l
    public final void V0() {
        els elsVar = new els();
        gr00.e(this, new ta0(elsVar, (byte) 3));
        vvm vvmVar = (vvm) ((fr00) elsVar.b);
        this.r = vvmVar;
        qvm qvmVar = this.q;
        qvmVar.b = vvmVar;
        if (qvmVar.a == this) {
            qvmVar.a = null;
        }
    }

    public final to6 c1() {
        vvm vvmVarD1 = d1();
        to6 to6VarC1 = vvmVarD1 != null ? vvmVarD1.c1() : null;
        if (to6VarC1 != null && al6.t0(to6VarC1)) {
            return to6VarC1;
        }
        to6 to6Var = this.q.d;
        if (to6Var != null) {
            return to6Var;
        }
        k530.f("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        return null;
    }

    public final vvm d1() {
        xs2 xs2Var;
        fr00 fr00Var = null;
        if (!this.o) {
            return null;
        }
        if (!this.b.o) {
            gmg.b("visitAncestors called on an unattached node");
        }
        n7l n7lVar = this.b.f;
        bvh bvhVarY0 = ln1.y0(this);
        loop0: while (bvhVarY0 != null) {
            if ((((n7l) bvhVarY0.G.g).e & 262144) != 0) {
                while (n7lVar != null) {
                    if ((n7lVar.d & 262144) != 0) {
                        n7l n7lVarT0 = n7lVar;
                        cil cilVar = null;
                        while (n7lVarT0 != null) {
                            if (n7lVarT0 instanceof fr00) {
                                fr00 fr00Var2 = (fr00) n7lVarT0;
                                if (Intrinsics.f(this.s, fr00Var2.i()) && nie.p(this, fr00Var2)) {
                                    fr00Var = fr00Var2;
                                    break loop0;
                                }
                            }
                            if ((n7lVarT0.d & 262144) != 0 && (n7lVarT0 instanceof du8)) {
                                int i = 0;
                                for (n7l n7lVar2 = ((du8) n7lVarT0).q; n7lVar2 != null; n7lVar2 = n7lVar2.g) {
                                    if ((n7lVar2.d & 262144) != 0) {
                                        i++;
                                        if (i == 1) {
                                            n7lVarT0 = n7lVar2;
                                        } else {
                                            if (cilVar == null) {
                                                cilVar = new cil(new n7l[16]);
                                            }
                                            if (n7lVarT0 != null) {
                                                cilVar.c(n7lVarT0);
                                                n7lVarT0 = null;
                                            }
                                            cilVar.c(n7lVar2);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            n7lVarT0 = ln1.t0(cilVar);
                        }
                    }
                    n7lVar = n7lVar.f;
                }
            }
            bvhVarY0 = bvhVarY0.w();
            n7lVar = (bvhVarY0 == null || (xs2Var = bvhVarY0.G) == null) ? null : (h9y) xs2Var.f;
        }
        return (vvm) fr00Var;
    }

    @Override // defpackage.nvm
    public final long h0(long j, int i, long j2) {
        long jH0 = this.p.h0(j, i, j2);
        vvm vvmVarD1 = this.o ? d1() : null;
        return z1o.i(jH0, vvmVarD1 != null ? vvmVarD1.h0(z1o.i(j, jH0), i, z1o.h(j2, jH0)) : 0L);
    }

    @Override // defpackage.fr00
    public final Object i() {
        return this.s;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // defpackage.nvm
    public final Object n(long j, long j2, Continuation continuation) {
        tvm tvmVar;
        long j3;
        long j4;
        long j5;
        long j6;
        if (continuation instanceof tvm) {
            tvmVar = (tvm) continuation;
            int i = tvmVar.l;
            if ((i & Level.ALL_INT) != 0) {
                tvmVar.l = i - Level.ALL_INT;
            } else {
                tvmVar = new tvm(this, (yk6) continuation);
            }
        } else {
            tvmVar = new tvm(this, (yk6) continuation);
        }
        tvm tvmVar2 = tvmVar;
        Object objN = tvmVar2.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tvmVar2.l;
        vvm vvmVarD1 = null;
        if (i2 == 0) {
            hzg.W(objN);
            nvm nvmVar = this.p;
            tvmVar2.h = j;
            tvmVar2.i = j2;
            tvmVar2.l = 1;
            objN = nvmVar.n(j, j2, tvmVar2);
            if (objN != vo6Var) {
                j3 = j2;
            }
            return vo6Var;
        }
        if (i2 == 1) {
            long j7 = tvmVar2.i;
            long j8 = tvmVar2.h;
            hzg.W(objN);
            j3 = j7;
            j = j8;
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j6 = tvmVar2.h;
            hzg.W(objN);
        }
        j5 = ((ge20) objN).j();
        j4 = j6;
        return ge20.a(ge20.g(j4, j5));
        j4 = ((ge20) objN).j();
        boolean z = this.o;
        if (!z) {
            vvmVarD1 = this.r;
        } else if (z) {
            vvmVarD1 = d1();
        }
        nvm nvmVar2 = vvmVarD1;
        if (nvmVar2 != null) {
            long jG = ge20.g(j, j4);
            long jF = ge20.f(j3, j4);
            tvmVar2.h = j4;
            tvmVar2.l = 2;
            objN = nvmVar2.n(jG, jF, tvmVar2);
            if (objN != vo6Var) {
                j6 = j4;
                j5 = ((ge20) objN).j();
                j4 = j6;
            }
            return vo6Var;
        }
        j5 = 0;
        return ge20.a(ge20.g(j4, j5));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
    
        if (r9 == r1) goto L27;
     */
    @Override // defpackage.nvm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v0(long r7, defpackage.yk6 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.uvm
            if (r0 == 0) goto L13
            r0 = r9
            uvm r0 = (defpackage.uvm) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            uvm r0 = new uvm
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L39
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            long r6 = r0.h
            defpackage.hzg.W(r9)
            goto L6c
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L33:
            long r7 = r0.h
            defpackage.hzg.W(r9)
            goto L51
        L39:
            defpackage.hzg.W(r9)
            boolean r9 = r6.o
            if (r9 == 0) goto L44
            vvm r3 = r6.d1()
        L44:
            if (r3 == 0) goto L58
            r0.h = r7
            r0.k = r5
            java.lang.Object r9 = r3.v0(r7, r0)
            if (r9 != r1) goto L51
            goto L6a
        L51:
            ge20 r9 = (defpackage.ge20) r9
            long r2 = r9.j()
            goto L5a
        L58:
            r2 = 0
        L5a:
            nvm r6 = r6.p
            long r7 = defpackage.ge20.f(r7, r2)
            r0.h = r2
            r0.k = r4
            java.lang.Object r9 = r6.v0(r7, r0)
            if (r9 != r1) goto L6b
        L6a:
            return r1
        L6b:
            r6 = r2
        L6c:
            ge20 r9 = (defpackage.ge20) r9
            long r8 = r9.j()
            long r6 = defpackage.ge20.g(r6, r8)
            ge20 r6 = defpackage.ge20.a(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vvm.v0(long, yk6):java.lang.Object");
    }
}
