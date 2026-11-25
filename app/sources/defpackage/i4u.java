package defpackage;

import ch.qos.logback.classic.Level;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i4u implements hhm, ghm, uo6 {
    public final zfk b;
    public final ti00 c;
    public final enm d;
    public final s7s e;
    public final zt9 f;
    public final und g;
    public final ofy h;
    public final io6 i;
    public final e6x j;
    public final g1s k;
    public final m4w l;
    public mr4 m;
    public y1x n;
    public quq o;
    public Function1 p;
    public final caz q;

    public i4u(zfk zfkVar, ti00 ti00Var, enm enmVar, s7s s7sVar, zt9 zt9Var, und undVar, ofy ofyVar, io6 io6Var) {
        ti00Var.getClass();
        enmVar.getClass();
        s7sVar.getClass();
        undVar.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        this.b = zfkVar;
        this.c = ti00Var;
        this.d = enmVar;
        this.e = s7sVar;
        this.f = zt9Var;
        this.g = undVar;
        this.h = ofyVar;
        this.i = io6Var;
        e6x e6xVarO = al6.O(x3u.a);
        this.j = e6xVarO;
        this.k = oo3.s(e6xVarO);
        this.l = cn1.c(0, 1, null, 5);
        this.p = new fmt((byte) 8);
        daz dazVar = eaz.V0;
        nfy[] nfyVarArr = {s2l.u};
        dazVar.getClass();
        this.q = new caz("RoutePreviewStateContainer", nfyVarArr);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) throws Exception {
        fhmVar.getClass();
        boolean z = fhmVar instanceof s3u;
        byte b = 19;
        ofy ofyVar = this.h;
        caz cazVar = this.q;
        if (z) {
            s3u s3uVar = (s3u) fhmVar;
            cazVar.startWith(ofyVar, new lgt(this, new c3u(s3uVar.b, s3uVar.c), b));
            return;
        }
        if (fhmVar instanceof p3u) {
            p3u p3uVar = (p3u) fhmVar;
            cazVar.startWith(ofyVar, new lgt(this, new b3u(p3uVar.b, p3uVar.c), b));
            return;
        }
        boolean z2 = fhmVar instanceof l3u;
        e6x e6xVar = this.j;
        Continuation continuation = null;
        if (z2) {
            y1x y1xVar = this.n;
            if (y1xVar != null) {
                y1xVar.a(null);
            }
            e6xVar.m(null, new w3u(new a3u(((l3u) fhmVar).b)));
            return;
        }
        if (fhmVar instanceof o3u) {
            o3u o3uVar = (o3u) fhmVar;
            final z2u z2uVar = new z2u(o3uVar.b, o3uVar.e);
            final double d = o3uVar.c;
            final double d2 = o3uVar.d;
            cazVar.startWith(ofyVar, new Function1() { // from class: b4u
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    laz lazVar = (laz) obj;
                    lazVar.getClass();
                    kvw kvwVar = lazVar.d;
                    i4u i4uVar = this.b;
                    mr4 mr4Var = i4uVar.m;
                    if (mr4Var == null) {
                        return Unit.a;
                    }
                    y1x y1xVar2 = i4uVar.n;
                    if (y1xVar2 != null) {
                        y1xVar2.a(null);
                    }
                    i4uVar.n = ln1.f0(mr4Var, i4uVar.i, null, new h4u(i4uVar, z2uVar, d, d2, kvwVar, null), 2);
                    return Unit.a;
                }
            });
            return;
        }
        if (fhmVar instanceof j3u) {
            y1x y1xVar2 = this.n;
            if (y1xVar2 != null) {
                y1xVar2.a(null);
            }
            e6xVar.m(null, v3u.a);
            this.l.a(new f3u(((j3u) fhmVar).b));
            return;
        }
        if (fhmVar instanceof g68) {
            this.o = ((g68) fhmVar).c;
            return;
        }
        if (fhmVar instanceof r3u) {
            r3u r3uVar = (r3u) fhmVar;
            a();
            long j = r3uVar.b;
            int i = r3uVar.c;
            quq quqVar = this.o;
            e6xVar.m(null, new z3u(j, i, quqVar != null ? d8j.G(quqVar, i) : null));
            return;
        }
        boolean z3 = fhmVar instanceof t3u;
        x3u x3uVar = x3u.a;
        if (z3) {
            if (e6xVar.getValue() instanceof z3u) {
                e6xVar.m(null, x3uVar);
                return;
            }
            return;
        }
        if (!(fhmVar instanceof n3u)) {
            if (fhmVar instanceof m3u) {
                a();
                return;
            } else {
                if (fhmVar instanceof h3u) {
                    y1x y1xVar3 = this.n;
                    if (y1xVar3 != null) {
                        y1xVar3.a(null);
                    }
                    e6xVar.m(null, x3uVar);
                    return;
                }
                return;
            }
        }
        a4u a4uVar = (a4u) e6xVar.getValue();
        if (a4uVar != null) {
            if (a4uVar instanceof z3u) {
                z3u z3uVar = (z3u) a4uVar;
                this.g.b(z3uVar.b, z3uVar.a);
                e6xVar.m(null, x3uVar);
                return;
            }
            if (a4uVar instanceof y3u) {
                y3u y3uVar = (y3u) a4uVar;
                mr4 mr4Var = this.m;
                if (mr4Var == null) {
                    return;
                }
                y1x y1xVar4 = this.n;
                if (y1xVar4 != null) {
                    y1xVar4.a(null);
                }
                ln1.f0(mr4Var, this.i, null, new moq(y3uVar, this, continuation, (byte) 11), 2);
                return;
            }
            if ((a4uVar instanceof v3u) || (a4uVar instanceof w3u) || (a4uVar instanceof x3u)) {
                return;
            }
        }
        k530.a();
    }

    public final void a() {
        u3u u3uVar;
        e6x e6xVar = this.j;
        Object value = e6xVar.getValue();
        y3u y3uVar = value instanceof y3u ? (y3u) value : null;
        if (y3uVar != null && (u3uVar = y3uVar.e) != null) {
            this.p.invoke(new h3u(new f40(u3uVar.a)));
        }
        y1x y1xVar = this.n;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.n = null;
        e6xVar.m(null, x3u.a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(z2u z2uVar, long j, b40 b40Var, yk6 yk6Var) {
        c4u c4uVar;
        if (yk6Var instanceof c4u) {
            c4uVar = (c4u) yk6Var;
            int i = c4uVar.l;
            if ((i & Level.ALL_INT) != 0) {
                c4uVar.l = i - Level.ALL_INT;
            } else {
                c4uVar = new c4u(this, yk6Var);
            }
        } else {
            c4uVar = new c4u(this, yk6Var);
        }
        Object obj = c4uVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c4uVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            sgm sgmVar = z2uVar.b;
            c4uVar.h = b40Var;
            c4uVar.i = j;
            c4uVar.l = 1;
            if (((r7s) this.e).p(j, sgmVar, 0L, false, c4uVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = c4uVar.i;
            b40Var = c4uVar.h;
            hzg.W(obj);
        }
        this.p.invoke(new g3u(j));
        this.p.invoke(new z3m(cn0.TakeMeThere, new Long(b40Var.getRemoteId())));
        this.l.a(e3u.a);
        return Unit.a;
    }

    public final void c(Throwable th, d3u d3uVar, kvw kvwVar) throws Throwable {
        boolean z = th instanceof CancellationException;
        e6x e6xVar = this.j;
        if (z) {
            if (!(th instanceof TimeoutCancellationException)) {
                throw th;
            }
            tfj.h(kvwVar, "RoutePreviewStateContainer", "Failed to load route preview, timed out", null, null, null, 28);
            e6xVar.m(null, x3u.a);
            return;
        }
        tfj.k(kvwVar, "RoutePreviewStateContainer", "Failed to load route preview for " + d3uVar, th, null, null, 24);
        e6xVar.m(null, v3u.a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(long j, yk6 yk6Var) {
        d4u d4uVar;
        b40 b40Var;
        if (yk6Var instanceof d4u) {
            d4uVar = (d4u) yk6Var;
            int i = d4uVar.k;
            if ((i & Level.ALL_INT) != 0) {
                d4uVar.k = i - Level.ALL_INT;
            } else {
                d4uVar = new d4u(this, yk6Var);
            }
        } else {
            d4uVar = new d4u(this, yk6Var);
        }
        Object objC = d4uVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = d4uVar.k;
        if (i2 == 0) {
            hzg.W(objC);
            d4uVar.h = j;
            d4uVar.k = 1;
            objC = this.b.c(j, d4uVar);
            if (objC == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = d4uVar.h;
            hzg.W(objC);
        }
        zjk zjkVar = objC instanceof zjk ? (zjk) objC : null;
        if (zjkVar != null && (b40Var = zjkVar.a) != null) {
            return b40Var;
        }
        ktg.k("Map ", r30.c(j), " not found");
        return null;
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        this.m = mr4Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(long j, yk6 yk6Var) {
        e4u e4uVar;
        long j2;
        if (yk6Var instanceof e4u) {
            e4uVar = (e4u) yk6Var;
            int i = e4uVar.k;
            if ((i & Level.ALL_INT) != 0) {
                e4uVar.k = i - Level.ALL_INT;
            } else {
                e4uVar = new e4u(this, yk6Var);
            }
        } else {
            e4uVar = new e4u(this, yk6Var);
        }
        Object objB = e4uVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = e4uVar.k;
        if (i2 == 0) {
            hzg.W(objB);
            yh00 yh00Var = new yh00(j, null, null, null, 30);
            e4uVar.h = j;
            e4uVar.k = 1;
            objB = this.c.b(yh00Var, e4uVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
            j2 = j;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = e4uVar.h;
            hzg.W(objB);
        }
        t60 t60VarO = aij.O((xkz) objB);
        if (t60VarO != null) {
            return t60VarO;
        }
        ktg.k("Trail ", v30.d(j2), " not found");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (r9 == r1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable f(defpackage.d3u r8, defpackage.yk6 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.f4u
            if (r0 == 0) goto L13
            r0 = r9
            f4u r0 = (defpackage.f4u) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            f4u r0 = new f4u
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L3e
            if (r2 == r5) goto L3a
            if (r2 == r4) goto L36
            if (r2 != r3) goto L30
            t60 r7 = r0.h
            defpackage.hzg.W(r9)
            goto L7e
        L30:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r6
        L36:
            defpackage.hzg.W(r9)
            goto L6b
        L3a:
            defpackage.hzg.W(r9)
            goto L54
        L3e:
            defpackage.hzg.W(r9)
            if (r8 == 0) goto L92
            boolean r9 = r8 instanceof defpackage.b3u
            if (r9 == 0) goto L5a
            b3u r8 = (defpackage.b3u) r8
            long r8 = r8.a
            r0.k = r5
            java.lang.Object r9 = r7.d(r8, r0)
            if (r9 != r1) goto L54
            goto L7c
        L54:
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r9, r6)
            return r7
        L5a:
            boolean r9 = r8 instanceof defpackage.c3u
            if (r9 == 0) goto L84
            c3u r8 = (defpackage.c3u) r8
            long r8 = r8.a
            r0.k = r4
            java.lang.Object r9 = r7.e(r8, r0)
            if (r9 != r1) goto L6b
            goto L7c
        L6b:
            r8 = r9
            t60 r8 = (defpackage.t60) r8
            y60 r9 = r8.f
            long r4 = r9.d
            r0.h = r8
            r0.k = r3
            java.lang.Object r9 = r7.d(r4, r0)
            if (r9 != r1) goto L7d
        L7c:
            return r1
        L7d:
            r7 = r8
        L7e:
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r9, r7)
            return r8
        L84:
            boolean r7 = r8 instanceof defpackage.z2u
            if (r7 != 0) goto L8c
            boolean r7 = r8 instanceof defpackage.a3u
            if (r7 == 0) goto L92
        L8c:
            java.lang.String r7 = "Calculated routes resolve via previewCalculatedRoute"
            defpackage.k530.f(r7)
            return r6
        L92:
            defpackage.k530.a()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i4u.f(d3u, yk6):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object g(long j, yk6 yk6Var) {
        g4u g4uVar;
        long j2;
        b40 b40Var;
        if (yk6Var instanceof g4u) {
            g4uVar = (g4u) yk6Var;
            int i = g4uVar.k;
            if ((i & Level.ALL_INT) != 0) {
                g4uVar.k = i - Level.ALL_INT;
            } else {
                g4uVar = new g4u(this, yk6Var);
            }
        } else {
            g4uVar = new g4u(this, yk6Var);
        }
        Object objK0 = g4uVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = g4uVar.k;
        Object[] objArr = 0;
        if (i2 == 0) {
            hzg.W(objK0);
            g4uVar.h = j;
            g4uVar.k = 1;
            zfk zfkVar = this.b;
            objK0 = ln1.K0(zfkVar.b, new ji1((Object) zfkVar, j, (Continuation) (objArr == true ? 1 : 0), (byte) 14), g4uVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
            j2 = j;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = g4uVar.h;
            hzg.W(objK0);
        }
        zjk zjkVar = objK0 instanceof zjk ? (zjk) objK0 : null;
        if (zjkVar != null && (b40Var = zjkVar.a) != null) {
            return b40Var;
        }
        ktg.k("Local map ", f40.b(j2), " not found");
        return null;
    }

    @Override // defpackage.ghm
    public final void g6(ijm ijmVar) {
        this.p = ijmVar;
    }
}
