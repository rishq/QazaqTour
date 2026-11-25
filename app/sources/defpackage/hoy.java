package defpackage;

import android.os.Trace;
import ch.qos.logback.core.CoreConstants;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hoy extends n7l implements suh, xr9, zhv {
    public foy A;
    public goy B;
    public String p;
    public ioy q;
    public fqd r;
    public int s;
    public boolean t;
    public int u;
    public int v;
    public e05 w;
    public HashMap x;
    public m2p y;
    public ioy z;

    @Override // defpackage.suh
    public final int A0(ckj ckjVar, znk znkVar, int i) {
        return d1(ckjVar).a(i, ckjVar.getLayoutDirection());
    }

    @Override // defpackage.suh
    public final int G(ckj ckjVar, znk znkVar, int i) {
        return d1(ckjVar).a(i, ckjVar.getLayoutDirection());
    }

    @Override // defpackage.suh
    public final int O(ckj ckjVar, znk znkVar, int i) {
        return hzg.h(d1(ckjVar).e(ckjVar.getLayoutDirection()).d());
    }

    @Override // defpackage.n7l
    public final boolean R0() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [foy] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // defpackage.zhv
    public final void T(miv mivVar) {
        foy foyVar = this.A;
        ?? r0 = foyVar;
        if (foyVar == null) {
            final byte b = 0;
            ?? r1 = new Function1(this) { // from class: foy
                public final /* synthetic */ hoy c;

                {
                    this.c = this;
                }

                /* JADX WARN: Code duplicated, block: B:27:0x00ad  */
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    j39 j39Var;
                    eny enyVar;
                    byte b2 = b;
                    boolean z = true;
                    hoy hoyVar = this.c;
                    switch (b2) {
                        case 0:
                            List list = (List) obj;
                            m2p m2pVarC1 = hoyVar.c1();
                            ioy ioyVar = hoyVar.q;
                            e05 e05Var = hoyVar.w;
                            ioy ioyVarE = ioy.e(ioyVar, e05Var != null ? e05Var.a() : vz4.j, 0L, null, null, 0L, 0, 0L, 16777214);
                            huh huhVar = m2pVarC1.o;
                            eny enyVar2 = null;
                            if (huhVar == null || (j39Var = m2pVarC1.i) == null) {
                                enyVar = null;
                            } else {
                                vf1 vf1Var = new vf1(m2pVarC1.a);
                                if (m2pVarC1.j == null || m2pVarC1.n == null) {
                                    enyVar = null;
                                } else {
                                    long j = m2pVarC1.p & (-8589934589L);
                                    y9a y9aVar = y9a.b;
                                    int i = m2pVarC1.f;
                                    boolean z2 = m2pVarC1.e;
                                    int i2 = m2pVarC1.d;
                                    fqd fqdVar = m2pVarC1.c;
                                    enyVar = new eny(new dny(vf1Var, ioyVarE, y9aVar, i, z2, i2, j39Var, huhVar, fqdVar, j), new tel(new g7(vf1Var, ioyVarE, y9aVar, j39Var, fqdVar), j, m2pVarC1.f, m2pVarC1.d), m2pVarC1.l);
                                }
                            }
                            if (enyVar != null) {
                                list.add(enyVar);
                                enyVar2 = enyVar;
                            }
                            return Boolean.valueOf(enyVar2 != null);
                        case 1:
                            String str = ((vf1) obj).c;
                            goy goyVar = hoyVar.B;
                            if (goyVar == null) {
                                goy goyVar2 = new goy(hoyVar.p, str);
                                m2p m2pVar = new m2p(str, hoyVar.q, hoyVar.r, hoyVar.s, hoyVar.t, hoyVar.u, hoyVar.v);
                                m2pVar.d(hoyVar.c1().i);
                                goyVar2.d = m2pVar;
                                hoyVar.B = goyVar2;
                            } else if (!Intrinsics.f(str, goyVar.b)) {
                                goyVar.b = str;
                                m2p m2pVar2 = goyVar.d;
                                if (m2pVar2 != null) {
                                    m2pVar2.f(str, hoyVar.q, hoyVar.r, hoyVar.s, hoyVar.t, hoyVar.u, hoyVar.v);
                                }
                            }
                            cn3.a0(hoyVar);
                            a930.H(hoyVar);
                            hzg.y(hoyVar);
                            return Boolean.TRUE;
                        default:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            goy goyVar3 = hoyVar.B;
                            if (goyVar3 == null) {
                                z = false;
                            } else {
                                goyVar3.c = zBooleanValue;
                                cn3.a0(hoyVar);
                                a930.H(hoyVar);
                                hzg.y(hoyVar);
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            this.A = r1;
            r0 = r1;
        }
        vf1 vf1Var = new vf1(this.p);
        dgh[] dghVarArr = jiv.a;
        mivVar.d(hiv.C, a.c(vf1Var));
        goy goyVar = this.B;
        if (goyVar != null) {
            boolean z = goyVar.c;
            liv livVar = hiv.E;
            dgh[] dghVarArr2 = jiv.a;
            dgh dghVar = dghVarArr2[17];
            mivVar.d(livVar, Boolean.valueOf(z));
            vf1 vf1Var2 = new vf1(goyVar.b);
            liv livVar2 = hiv.D;
            dgh dghVar2 = dghVarArr2[16];
            mivVar.d(livVar2, vf1Var2);
        }
        final byte b2 = 1;
        mivVar.d(vhv.l, new j7(null, new Function1(this) { // from class: foy
            public final /* synthetic */ hoy c;

            {
                this.c = this;
            }

            /* JADX WARN: Code duplicated, block: B:27:0x00ad  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                j39 j39Var;
                eny enyVar;
                byte b3 = b2;
                boolean z2 = true;
                hoy hoyVar = this.c;
                switch (b3) {
                    case 0:
                        List list = (List) obj;
                        m2p m2pVarC1 = hoyVar.c1();
                        ioy ioyVar = hoyVar.q;
                        e05 e05Var = hoyVar.w;
                        ioy ioyVarE = ioy.e(ioyVar, e05Var != null ? e05Var.a() : vz4.j, 0L, null, null, 0L, 0, 0L, 16777214);
                        huh huhVar = m2pVarC1.o;
                        eny enyVar2 = null;
                        if (huhVar == null || (j39Var = m2pVarC1.i) == null) {
                            enyVar = null;
                        } else {
                            vf1 vf1Var3 = new vf1(m2pVarC1.a);
                            if (m2pVarC1.j == null || m2pVarC1.n == null) {
                                enyVar = null;
                            } else {
                                long j = m2pVarC1.p & (-8589934589L);
                                y9a y9aVar = y9a.b;
                                int i = m2pVarC1.f;
                                boolean z3 = m2pVarC1.e;
                                int i2 = m2pVarC1.d;
                                fqd fqdVar = m2pVarC1.c;
                                enyVar = new eny(new dny(vf1Var3, ioyVarE, y9aVar, i, z3, i2, j39Var, huhVar, fqdVar, j), new tel(new g7(vf1Var3, ioyVarE, y9aVar, j39Var, fqdVar), j, m2pVarC1.f, m2pVarC1.d), m2pVarC1.l);
                            }
                        }
                        if (enyVar != null) {
                            list.add(enyVar);
                            enyVar2 = enyVar;
                        }
                        return Boolean.valueOf(enyVar2 != null);
                    case 1:
                        String str = ((vf1) obj).c;
                        goy goyVar2 = hoyVar.B;
                        if (goyVar2 == null) {
                            goy goyVar3 = new goy(hoyVar.p, str);
                            m2p m2pVar = new m2p(str, hoyVar.q, hoyVar.r, hoyVar.s, hoyVar.t, hoyVar.u, hoyVar.v);
                            m2pVar.d(hoyVar.c1().i);
                            goyVar3.d = m2pVar;
                            hoyVar.B = goyVar3;
                        } else if (!Intrinsics.f(str, goyVar2.b)) {
                            goyVar2.b = str;
                            m2p m2pVar2 = goyVar2.d;
                            if (m2pVar2 != null) {
                                m2pVar2.f(str, hoyVar.q, hoyVar.r, hoyVar.s, hoyVar.t, hoyVar.u, hoyVar.v);
                            }
                        }
                        cn3.a0(hoyVar);
                        a930.H(hoyVar);
                        hzg.y(hoyVar);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        goy goyVar4 = hoyVar.B;
                        if (goyVar4 == null) {
                            z2 = false;
                        } else {
                            goyVar4.c = zBooleanValue;
                            cn3.a0(hoyVar);
                            a930.H(hoyVar);
                            hzg.y(hoyVar);
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        final byte b3 = 2;
        mivVar.d(vhv.m, new j7(null, new Function1(this) { // from class: foy
            public final /* synthetic */ hoy c;

            {
                this.c = this;
            }

            /* JADX WARN: Code duplicated, block: B:27:0x00ad  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                j39 j39Var;
                eny enyVar;
                byte b4 = b3;
                boolean z2 = true;
                hoy hoyVar = this.c;
                switch (b4) {
                    case 0:
                        List list = (List) obj;
                        m2p m2pVarC1 = hoyVar.c1();
                        ioy ioyVar = hoyVar.q;
                        e05 e05Var = hoyVar.w;
                        ioy ioyVarE = ioy.e(ioyVar, e05Var != null ? e05Var.a() : vz4.j, 0L, null, null, 0L, 0, 0L, 16777214);
                        huh huhVar = m2pVarC1.o;
                        eny enyVar2 = null;
                        if (huhVar == null || (j39Var = m2pVarC1.i) == null) {
                            enyVar = null;
                        } else {
                            vf1 vf1Var3 = new vf1(m2pVarC1.a);
                            if (m2pVarC1.j == null || m2pVarC1.n == null) {
                                enyVar = null;
                            } else {
                                long j = m2pVarC1.p & (-8589934589L);
                                y9a y9aVar = y9a.b;
                                int i = m2pVarC1.f;
                                boolean z3 = m2pVarC1.e;
                                int i2 = m2pVarC1.d;
                                fqd fqdVar = m2pVarC1.c;
                                enyVar = new eny(new dny(vf1Var3, ioyVarE, y9aVar, i, z3, i2, j39Var, huhVar, fqdVar, j), new tel(new g7(vf1Var3, ioyVarE, y9aVar, j39Var, fqdVar), j, m2pVarC1.f, m2pVarC1.d), m2pVarC1.l);
                            }
                        }
                        if (enyVar != null) {
                            list.add(enyVar);
                            enyVar2 = enyVar;
                        }
                        return Boolean.valueOf(enyVar2 != null);
                    case 1:
                        String str = ((vf1) obj).c;
                        goy goyVar2 = hoyVar.B;
                        if (goyVar2 == null) {
                            goy goyVar3 = new goy(hoyVar.p, str);
                            m2p m2pVar = new m2p(str, hoyVar.q, hoyVar.r, hoyVar.s, hoyVar.t, hoyVar.u, hoyVar.v);
                            m2pVar.d(hoyVar.c1().i);
                            goyVar3.d = m2pVar;
                            hoyVar.B = goyVar3;
                        } else if (!Intrinsics.f(str, goyVar2.b)) {
                            goyVar2.b = str;
                            m2p m2pVar2 = goyVar2.d;
                            if (m2pVar2 != null) {
                                m2pVar2.f(str, hoyVar.q, hoyVar.r, hoyVar.s, hoyVar.t, hoyVar.u, hoyVar.v);
                            }
                        }
                        cn3.a0(hoyVar);
                        a930.H(hoyVar);
                        hzg.y(hoyVar);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        goy goyVar4 = hoyVar.B;
                        if (goyVar4 == null) {
                            z2 = false;
                        } else {
                            goyVar4.c = zBooleanValue;
                            cn3.a0(hoyVar);
                            a930.H(hoyVar);
                            hzg.y(hoyVar);
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        mivVar.d(vhv.n, new j7(null, new h0x(this, (byte) 12)));
        jiv.b(mivVar, r0);
    }

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        Trace.beginSection("TextStringSimpleNode::measure");
        try {
            m2p m2pVarD1 = d1(ookVar);
            boolean zB = m2pVarD1.b(j, ookVar.getLayoutDirection());
            l2p l2pVar = m2pVarD1.n;
            if (l2pVar != null) {
                l2pVar.b();
            }
            Unit unit = Unit.a;
            q71 q71Var = m2pVarD1.j;
            q71Var.getClass();
            bny bnyVar = q71Var.d;
            long j2 = m2pVarD1.l;
            if (zB) {
                ln1.w0(this, 2).p1();
                HashMap map = this.x;
                if (map == null) {
                    map = new HashMap(2);
                    this.x = map;
                }
                map.put(dz.a, Integer.valueOf(Math.round(bnyVar.d(0))));
                map.put(dz.b, Integer.valueOf(Math.round(bnyVar.d(bnyVar.g - 1))));
            }
            int i = (int) (j2 >> 32);
            int i2 = (int) (j2 & 4294967295L);
            jdq jdqVarS = znkVar.S(a930.D(i, i, i2, i2));
            HashMap map2 = this.x;
            map2.getClass();
            return ookVar.f0(i, i2, map2, new c53(jdqVarS, (byte) 28));
        } finally {
            Trace.endSection();
        }
    }

    public final m2p c1() {
        ioy ioyVar = this.z;
        if (ioyVar == null) {
            ioyVar = this.q;
        }
        ioy ioyVar2 = ioyVar;
        m2p m2pVar = this.y;
        if (m2pVar == null) {
            m2p m2pVar2 = new m2p(this.p, ioyVar2, this.r, this.s, this.t, this.u, this.v);
            this.y = m2pVar2;
            m2pVar = m2pVar2;
        }
        m2pVar.getClass();
        return m2pVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0031  */
    public final m2p d1(ook ookVar) {
        m2p m2pVarC1;
        if (e1(1)) {
            ioy ioyVar = this.z;
            if (ioyVar == null) {
                ioyVar = this.q;
            }
            c1().f(this.p, ioyVar, this.r, this.s, this.t, this.u, this.v);
        }
        goy goyVar = this.B;
        if (goyVar == null) {
            m2pVarC1 = c1();
        } else {
            if (!goyVar.c) {
                goyVar = null;
            }
            if (goyVar == null || (m2pVarC1 = goyVar.d) == null) {
                m2pVarC1 = c1();
            }
        }
        m2pVarC1.d(ookVar);
        return m2pVarC1;
    }

    public final boolean e1(int i) {
        ioy ioyVar = this.z;
        ioy ioyVar2 = this.q;
        els elsVar = new els();
        elsVar.b = ioyVar2;
        gr00.d(this, "StyleOuterNode", new fmy(elsVar, i, ioyVar2));
        ioy ioyVar3 = (ioy) elsVar.b;
        this.z = ioyVar3;
        if (ioyVar == null) {
            return false;
        }
        return !ioyVar.equals(ioyVar3);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0016  */
    @Override // defpackage.xr9
    public final void f(dvh dvhVar) {
        m2p m2pVarC1;
        if (this.o) {
            goy goyVar = this.B;
            if (goyVar == null) {
                m2pVarC1 = c1();
            } else {
                if (!goyVar.c) {
                    goyVar = null;
                }
                if (goyVar == null || (m2pVarC1 = goyVar.d) == null) {
                    m2pVarC1 = c1();
                }
            }
            q71 q71Var = m2pVarC1.j;
            if (q71Var == null) {
                jmg.b("Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache=" + this.y + ", textSubstitution=" + this.B + CoreConstants.RIGHT_PARENTHESIS_CHAR);
                lr6.f();
                return;
            }
            k74 k74VarK = dvhVar.b.c.k();
            boolean z = m2pVarC1.k;
            if (z) {
                long j = m2pVarC1.l;
                k74VarK.q();
                k74VarK.f(0.0f, 0.0f, (int) (j >> 32), (int) (j & 4294967295L), 1);
            }
            try {
                e1(2);
                ioy ioyVar = this.z;
                if (ioyVar == null) {
                    ioyVar = this.q;
                }
                nvw nvwVar = ioyVar.a;
                ujy ujyVar = nvwVar.m;
                if (ujyVar == null) {
                    ujyVar = ujy.b;
                }
                ujy ujyVar2 = ujyVar;
                fwv fwvVar = nvwVar.n;
                if (fwvVar == null) {
                    fwvVar = fwv.d;
                }
                fwv fwvVar2 = fwvVar;
                vbh vbhVar = nvwVar.o;
                if (vbhVar == null) {
                    vbhVar = cyc.g;
                }
                vbh vbhVar2 = vbhVar;
                yl3 yl3VarR = nvwVar.a.r();
                if (yl3VarR != null) {
                    q71Var.g(k74VarK, yl3VarR, ioyVar.a.a.b(), fwvVar2, ujyVar2, vbhVar2);
                } else {
                    e05 e05Var = this.w;
                    long jA = e05Var != null ? e05Var.a() : vz4.j;
                    if (jA == 16) {
                        jA = ioyVar.b() != 16 ? ioyVar.b() : vz4.b;
                    }
                    q71Var.f(k74VarK, jA, fwvVar2, ujyVar2, vbhVar2);
                }
            } finally {
                if (z) {
                    k74VarK.i();
                }
            }
        }
    }

    @Override // defpackage.suh
    public final int g(ckj ckjVar, znk znkVar, int i) {
        return hzg.h(d1(ckjVar).e(ckjVar.getLayoutDirection()).c());
    }
}
