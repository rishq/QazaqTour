package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.io.FileWalkDirection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p1w extends bl20 {
    public final e6x A;
    public final e6x B;
    public final e6x C;
    public final g1s D;
    public final g1s E;
    public final g1s F;
    public final e6x G;
    public final g1s H;
    public final AtomicReference I;
    public final e6x J;
    public final g1s K;
    public final spu c;
    public final io6 d;
    public final x1w e;
    public final re1 f;
    public final s9 g;
    public final ed3 h;
    public final ub20 i;
    public final ko40 j;
    public final ft3 k;
    public final ijc l;
    public final skd m;
    public final twk n;
    public final ofy o;
    public final w2h p;
    public final qle q;
    public final pl40 r;
    public final xi50 s;
    public final xi50 t;
    public final dz2 u;
    public final vpn v;
    public boolean w;
    public final e6x x;
    public final e6x y;
    public final e6x z;

    public p1w(spu spuVar, io6 io6Var, q0w q0wVar, x1w x1wVar, re1 re1Var, s9 s9Var, ed3 ed3Var, ub20 ub20Var, ko40 ko40Var, ft3 ft3Var, ijc ijcVar, skd skdVar, i1t i1tVar, twk twkVar, ofy ofyVar, w2h w2hVar, qle qleVar, pl40 pl40Var, xi50 xi50Var, xi50 xi50Var2, n4i n4iVar, dz2 dz2Var) {
        io6Var.getClass();
        q0wVar.getClass();
        x1wVar.getClass();
        re1Var.getClass();
        s9Var.getClass();
        ed3Var.getClass();
        ub20Var.getClass();
        ft3Var.getClass();
        i1tVar.getClass();
        twkVar.getClass();
        ofyVar.getClass();
        qleVar.getClass();
        n4iVar.getClass();
        this.c = spuVar;
        this.d = io6Var;
        this.e = x1wVar;
        this.f = re1Var;
        this.g = s9Var;
        this.h = ed3Var;
        this.i = ub20Var;
        this.j = ko40Var;
        this.k = ft3Var;
        this.l = ijcVar;
        this.m = skdVar;
        this.n = twkVar;
        this.o = ofyVar;
        this.p = w2hVar;
        this.q = qleVar;
        this.r = pl40Var;
        this.s = xi50Var;
        this.t = xi50Var2;
        this.u = dz2Var;
        byte b = 2;
        Continuation continuation = null;
        byte b2 = 8;
        ycd ycdVarG = p45.G(new ced(new ucb(new efb(cn1.i(q0wVar.a.f0(H6())), (byte) 11), new cb9(b, continuation, (byte) 29), b2), new p0w(b, continuation, (byte) 0)), q0wVar.b);
        mr4 mr4VarG = a930.G(this);
        c56 c56Var = i5w.a;
        e1s e1sVarT = oo3.T(ycdVarG, mr4VarG, c56Var);
        vpn vpnVar = new vpn(new a90(e1sVarT, (byte) 20), b2);
        this.v = vpnVar;
        byte b3 = 1;
        nfd nfdVar = new nfd(vpnVar, new ced(new nrv(j740.v(new vpn(vpnVar, (byte) 9)), this, b), new p0w(b, continuation, b3)), new e6m(3, continuation, (byte) 18));
        oh4 oh4VarC = ued.c(j740.v(new cgu(new tqg(n4iVar, continuation, b3))), new m4i(n4iVar, null));
        nrv nrvVar = new nrv(vpnVar, this, b3);
        e6x e6xVarO = al6.O(E6().getPlayRecap() ? new k27(false) : new j27());
        this.x = e6xVarO;
        e6x e6xVarO2 = al6.O(null);
        this.y = e6xVarO2;
        Boolean bool = Boolean.FALSE;
        e6x e6xVarO3 = al6.O(bool);
        this.z = e6xVarO3;
        e6x e6xVarO4 = al6.O(bool);
        this.A = e6xVarO4;
        e6x e6xVarO5 = al6.O(null);
        this.B = e6xVarO5;
        e6x e6xVarO6 = al6.O(j84.a);
        this.C = e6xVarO6;
        this.D = oo3.s(e6xVarO5);
        this.E = oo3.U(ut3.f0(e1sVarT, nrvVar, e6xVarO3, e6xVarO4, new hwl(5, continuation, b)), a930.G(this), new t4x(5000L, Long.MAX_VALUE), new m0w(false, false));
        this.F = oo3.U(ut3.e0(nfdVar, nrvVar, e6xVarO, new olm(e6xVarO2, (byte) 10), new nfd(e6xVarO6, oh4VarC, n1w.b), new o1w(this, null)), a930.G(this), new t4x(5000L, Long.MAX_VALUE), q1w.a);
        e6x e6xVarO7 = al6.O(null);
        this.G = e6xVarO7;
        this.H = oo3.s(e6xVarO7);
        this.I = new AtomicReference(null);
        e6x e6xVarO8 = al6.O(null);
        this.J = e6xVarO8;
        e6x e6xVarO9 = al6.O(E6());
        this.K = oo3.U(ut3.g0(vpnVar, nrvVar, e6xVarO8, new hx1(this, null, (byte) 8)), a930.G(this), c56Var, new cyk(String.valueOf(H6()), null, 0.0d, 0L, 0L, null, false, 0L, "", 0L, I6(), E6().getPlayRecap(), String.valueOf(G6()), null));
        Continuation continuation2 = null;
        byte b4 = 2;
        uq50.O(new ced(new olm(e6xVarO9, (byte) 8), new jit((Object) this, continuation2, (byte) 20), b4), a930.G(this));
        uq50.O(new ced(new olm(e6xVarO9, (byte) 9), new sno(this, continuation2, (byte) 21), b4), a930.G(this));
        File fileA = ft3Var.a("/memories/");
        mr4 mr4VarG2 = a930.G(this);
        y.e("RemoveMemoriesUseCase", "Verifying files in " + fileA);
        if (!fileA.isDirectory()) {
            y.c("RemoveMemoriesUseCase", fileA + " is not a directory", true);
            return;
        }
        FileTime fileTimeFrom = FileTime.from(Instant.now().minus(1440L, (TemporalUnit) ChronoUnit.MINUTES));
        txc txcVar = new txc(ayc.f(fileA, FileWalkDirection.BOTTOM_UP));
        while (txcVar.hasNext()) {
            File file = (File) txcVar.next();
            if (!file.isDirectory() && file.exists()) {
                try {
                    try {
                        if (Files.readAttributes(file.toPath(), BasicFileAttributes.class, new LinkOption[0]).lastAccessTime().compareTo(fileTimeFrom) < 0) {
                            try {
                                try {
                                    try {
                                        ln1.f0(mr4VarG2, i1tVar.a, null, new h1t(file, null, (byte) 0), 2);
                                    } catch (Exception e) {
                                        e = e;
                                        y.b("RemoveMemoriesUseCase", "Failed to delete " + file, e);
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    y.b("RemoveMemoriesUseCase", "Failed to delete " + file, e);
                                }
                            } catch (Exception e3) {
                                e = e3;
                                y.b("RemoveMemoriesUseCase", "Failed to delete " + file, e);
                            }
                        } else {
                            y.a("RemoveMemoriesUseCase", file + " not evicted");
                        }
                    } catch (Exception e4) {
                        e = e4;
                    }
                } catch (Exception e5) {
                    e = e5;
                }
            }
        }
    }

    @Override // defpackage.bl20
    public final void A6() {
        B6(false, true);
        this.y.l(null);
    }

    public final void B6(boolean z, boolean z2) {
        ws0 ws0Var;
        this.o.e(np1.MemoryAssetEncoded);
        Continuation continuation = null;
        dd3 dd3Var = (dd3) this.I.getAndSet(null);
        e6x e6xVar = this.x;
        if (dd3Var != null) {
            m27 m27Var = (m27) e6xVar.getValue();
            l27 l27Var = m27Var instanceof l27 ? (l27) m27Var : null;
            vyv vyvVar = l27Var != null ? l27Var.a : null;
            cyk cykVar = (cyk) this.K.b.getValue();
            twk twkVar = this.n;
            twkVar.getClass();
            cykVar.getClass();
            hz0 hz0Var = twkVar.a;
            md0 md0Var = z2 ? md0.UserInitiated : md0.AssetTimedOut;
            if (vyvVar == null || (ws0Var = vyvVar.d) == null) {
                ws0Var = ws0.Unknown;
            }
            hz0Var.b(new zge(md0Var, ws0Var, cykVar.p, cykVar.a));
            dd3Var.a();
            ln1.f0(a930.G(this), this.d, null, new h1t(dd3Var.a, continuation, (byte) 1), 2);
        }
        if (z) {
            j27 j27Var = new j27();
            e6xVar.getClass();
            e6xVar.m(null, j27Var);
        }
    }

    public final void C6() {
        Boolean bool = Boolean.TRUE;
        e6x e6xVar = this.z;
        e6xVar.getClass();
        e6xVar.m(null, bool);
        B6(true, false);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        if (L6((android.net.Uri) r9, r10, r5, r0) == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D6(defpackage.h0w r9, defpackage.yk6 r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.z0w
            if (r0 == 0) goto L13
            r0 = r10
            z0w r0 = (defpackage.z0w) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            z0w r0 = new z0w
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L40
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            java.lang.Object r9 = r0.i
            defpackage.hzg.W(r10)
            goto L74
        L2d:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r3
        L33:
            h0w r9 = r0.h
            defpackage.hzg.W(r10)
            gct r10 = (defpackage.gct) r10
            java.lang.Object r10 = r10.b
        L3c:
            r7 = r10
            r10 = r9
            r9 = r7
            goto L5a
        L40:
            defpackage.hzg.W(r10)
            android.graphics.Bitmap r10 = r9.c
            android.graphics.Bitmap r2 = r9.b
            jwc r6 = defpackage.jwc.JPEG
            java.io.File r6 = r8.M6(r6)
            r0.h = r9
            r0.l = r5
            ko40 r5 = r8.j
            java.lang.Object r10 = r5.x(r10, r2, r6, r0)
            if (r10 != r1) goto L3c
            goto L73
        L5a:
            ect r2 = defpackage.gct.c
            boolean r2 = r9 instanceof defpackage.fct
            if (r2 != 0) goto L74
            r2 = r9
            android.net.Uri r2 = (android.net.Uri) r2
            vyv r10 = r10.a
            hi6 r5 = defpackage.hi6.IMAGE
            r0.h = r3
            r0.i = r9
            r0.l = r4
            java.lang.Object r10 = r8.L6(r2, r10, r5, r0)
            if (r10 != r1) goto L74
        L73:
            return r1
        L74:
            java.lang.Throwable r9 = defpackage.gct.b(r9)
            if (r9 == 0) goto L8b
            java.lang.String r10 = "ShareMemoriesViewModel"
            java.lang.String r0 = "Error formatting shareable image"
            defpackage.y.b(r10, r0, r9)
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            e6x r8 = r8.z
            r8.getClass()
            r8.m(r3, r9)
        L8b:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p1w.D6(h0w, yk6):java.lang.Object");
    }

    public final jyk E6() {
        jyk jykVar;
        spu spuVar = this.c;
        spuVar.getClass();
        Integer num = (Integer) spuVar.b.h("ShareMemoriesFragment.EntryPointKey");
        if (num != null) {
            jykVar = jyk.values()[num.intValue()];
        } else {
            jykVar = null;
        }
        jykVar.getClass();
        return jykVar;
    }

    public final String F6() {
        return G6() + "_" + H6();
    }

    public final long G6() {
        spu spuVar = this.c;
        spuVar.getClass();
        Object objH = spuVar.b.h("ShareMemoriesFragment.OwnerIdKey");
        objH.getClass();
        return ((Number) objH).longValue();
    }

    public final long H6() {
        spu spuVar = this.c;
        spuVar.getClass();
        Object objH = spuVar.b.h("ShareMemoriesFragment.RemoteIdKey");
        objH.getClass();
        return ((Number) objH).longValue();
    }

    public final boolean I6() {
        ws10 ws10Var = this.g.a.k;
        ws10Var.getClass();
        return G6() == ws10Var.p();
    }

    public final void J6(aij aijVar) {
        cyk cykVar = (cyk) this.K.b.getValue();
        twk twkVar = this.n;
        twkVar.getClass();
        cykVar.getClass();
        twkVar.a.b(aijVar.L(cykVar));
    }

    public final void K6(k0w k0wVar) {
        Object value;
        Object value2;
        qzv qzvVar;
        y.a("ShareMemoriesViewModel", "onEvent(" + k0wVar + ")");
        if (k0wVar instanceof b0w) {
            this.J.l(pyk.Recap);
            return;
        }
        boolean z = k0wVar instanceof a0w;
        pxk pxkVar = pxk.a;
        e6x e6xVar = this.G;
        Continuation continuation = null;
        e6x e6xVar2 = this.x;
        byte b = 1;
        Continuation continuation2 = null;
        if (z) {
            oyk oykVar = ((a0w) k0wVar).a;
            if (!I6()) {
                e6xVar.getClass();
                e6xVar.m(null, pxkVar);
                return;
            } else {
                j27 j27Var = new j27(oykVar, true);
                e6xVar2.getClass();
                e6xVar2.m(null, j27Var);
                return;
            }
        }
        if (k0wVar instanceof zzv) {
            e6xVar.getClass();
            e6xVar.m(null, pxkVar);
            return;
        }
        if (k0wVar instanceof h0w) {
            ln1.f0(a930.G(this), null, null, new moq(this, (h0w) k0wVar, continuation2, (byte) 16), 3);
            return;
        }
        boolean z2 = k0wVar instanceof uzv;
        AtomicReference atomicReference = this.I;
        if (z2) {
            Bitmap bitmap = ((uzv) k0wVar).a;
            dd3 dd3Var = (dd3) atomicReference.get();
            if (dd3Var == null) {
                return;
            }
            try {
                dd3.b(dd3Var, bitmap);
                return;
            } catch (Exception e) {
                y.b("ShareMemoriesViewModel", "Error received while encoding", e);
                C6();
                return;
            }
        }
        if (k0wVar instanceof xzv) {
            Bitmap bitmap2 = ((xzv) k0wVar).a;
            dd3 dd3Var2 = (dd3) atomicReference.get();
            if (dd3Var2 == null) {
                return;
            }
            try {
                y.a("ShareMemoriesViewModel", "Adding bitmap overlay " + bitmap2);
                dd3Var2.i.add(new od3(bitmap2, md3.Left, nd3.Bottom));
                return;
            } catch (Exception e2) {
                y.b("ShareMemoriesViewModel", "Error received while encoding", e2);
                C6();
                return;
            }
        }
        if (k0wVar instanceof yzv) {
            vyv vyvVar = ((yzv) k0wVar).a;
            try {
                dd3 dd3Var3 = (dd3) atomicReference.getAndSet(null);
                if (dd3Var3 != null) {
                    dd3Var3.a();
                }
            } catch (Exception e3) {
                y.b("ShareMemoriesViewModel", "Error received while disposing the encoder", e3);
            }
            this.o.c(np1.MemoryAssetEncoded);
            cyk cykVar = (cyk) this.K.b.getValue();
            twk twkVar = this.n;
            twkVar.getClass();
            cykVar.getClass();
            twkVar.a.b(new bhe(vyvVar.d, cykVar.p, cykVar.a));
            j27 j27Var2 = new j27();
            e6xVar2.getClass();
            e6xVar2.m(null, j27Var2);
            ln1.f0(a930.G(this), null, null, new k3v((Object) this, (Object) vyvVar, continuation, (byte) 10), 3);
            return;
        }
        if (k0wVar instanceof wzv) {
            C6();
            return;
        }
        if (k0wVar instanceof vzv) {
            B6(true, true);
            return;
        }
        if (k0wVar instanceof i0w) {
            ln1.f0(a930.G(this), null, null, new mtv((Object) this, k0wVar, continuation2, (byte) 2), 3);
            return;
        }
        if (k0wVar instanceof pzv) {
            J6(((pzv) k0wVar).a);
            return;
        }
        if (k0wVar instanceof szv) {
            this.y.l(null);
            return;
        }
        if (k0wVar instanceof e0w) {
            ln1.f0(a930.G(this), null, null, new a1w(this, null), 3);
            return;
        }
        if (k0wVar instanceof c0w) {
            Boolean bool = Boolean.FALSE;
            e6x e6xVar3 = this.z;
            e6xVar3.getClass();
            e6xVar3.m(null, bool);
            return;
        }
        if (k0wVar instanceof rzv) {
            if (this.w) {
                return;
            }
            this.w = true;
            ln1.f0(a930.G(this), null, null, new u0w(this, continuation2, b), 3);
            return;
        }
        if (k0wVar instanceof j0w) {
            e6xVar.getClass();
            e6xVar.m(null, rxk.a);
            return;
        }
        if (k0wVar instanceof g0w) {
            g0w g0wVar = (g0w) k0wVar;
            ln1.f0(a930.G(this), null, null, new uv4(this, g0wVar.c, g0wVar.a, g0wVar.b, (Continuation) null), 3);
            return;
        }
        if (k0wVar instanceof tzv) {
            tzv tzvVar = (tzv) k0wVar;
            ln1.f0(a930.G(this), null, null, new yz0(this, tzvVar.a, tzvVar.b, continuation, (byte) 29), 3);
            return;
        }
        if (k0wVar instanceof d0w) {
            this.B.l(null);
            return;
        }
        boolean z3 = k0wVar instanceof qzv;
        e6x e6xVar4 = this.C;
        if (z3) {
            do {
                value2 = e6xVar4.getValue();
                qzvVar = (qzv) k0wVar;
            } while (!e6xVar4.k(value2, new i84(qzvVar.a, qzvVar.b)));
            return;
        }
        if (!(k0wVar instanceof f0w)) {
            k530.a();
            return;
        }
        Object value3 = this.F.b.getValue();
        r1w r1wVar = value3 instanceof r1w ? (r1w) value3 : null;
        k84 k84Var = r1wVar != null ? r1wVar.g : null;
        i84 i84Var = k84Var instanceof i84 ? (i84) k84Var : null;
        if (i84Var != null) {
            vyv vyvVar2 = i84Var.a;
            if (vyvVar2.equals(qyv.e)) {
                f0w f0wVar = (f0w) k0wVar;
                ln1.f0(a930.G(this), null, null, new uv4(this, f0wVar.b, (Bitmap) null, f0wVar.a, (Continuation) null), 3);
            } else if (vyvVar2.equals(nyv.e)) {
                ln1.f0(a930.G(this), null, null, new yz0(this, continuation2, ((f0w) k0wVar).a, continuation, (byte) 29), 3);
            } else {
                ln1.f0(a930.G(this), null, null, new c1w((Object) this, (Object) ((f0w) k0wVar).a, (Object) vyvVar2, continuation2, (byte) 0), 3);
            }
            do {
                value = e6xVar4.getValue();
            } while (!e6xVar4.k(value, j84.a));
        }
    }

    public final Object L6(Uri uri, vyv vyvVar, hi6 hi6Var, yk6 yk6Var) {
        Object objK0 = ln1.K0(this.d, new zz0((Object) vyvVar, (Object) this, (Object) uri, (Object) hi6Var, (Continuation) null, (byte) 21), yk6Var);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }

    public final File M6(jwc jwcVar) {
        File fileA = this.k.a("/memories/");
        String strF6 = F6();
        String extension = jwcVar.getExtension();
        extension.getClass();
        return new File(fileA, d6e.B(strF6, ".", extension));
    }
}
