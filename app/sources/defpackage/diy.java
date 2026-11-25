package defpackage;

import android.os.Trace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class diy extends n7l implements suh, xr9, zhv {
    public e05 A;
    public Function1 B;
    public Map C;
    public vel D;
    public biy E;
    public ciy F;
    public vf1 p;
    public ioy q;
    public fqd r;
    public Function1 s;
    public int t;
    public boolean u;
    public int v;
    public int w;
    public List x;
    public Function1 y;
    public ufv z;

    public diy(vf1 vf1Var, ioy ioyVar, fqd fqdVar, Function1 function1, int i, boolean z, int i2, int i3, List list, Function1 function2, ufv ufvVar, e05 e05Var, Function1 function3) {
        this.p = vf1Var;
        this.q = ioyVar;
        this.r = fqdVar;
        this.s = function1;
        this.t = i;
        this.u = z;
        this.v = i2;
        this.w = i3;
        this.x = list;
        this.y = function2;
        this.z = ufvVar;
        this.A = e05Var;
        this.B = function3;
    }

    @Override // defpackage.suh
    public final int A0(ckj ckjVar, znk znkVar, int i) {
        return e1(ckjVar).a(i, ckjVar.getLayoutDirection());
    }

    @Override // defpackage.suh
    public final int G(ckj ckjVar, znk znkVar, int i) {
        return e1(ckjVar).a(i, ckjVar.getLayoutDirection());
    }

    @Override // defpackage.suh
    public final int O(ckj ckjVar, znk znkVar, int i) {
        return hzg.h(e1(ckjVar).e(ckjVar.getLayoutDirection()).d());
    }

    @Override // defpackage.n7l
    public final boolean R0() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [biy] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // defpackage.zhv
    public final void T(miv mivVar) {
        biy biyVar = this.E;
        ?? r0 = biyVar;
        if (biyVar == null) {
            final byte b = 0;
            ?? r1 = new Function1(this) { // from class: biy
                public final /* synthetic */ diy c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    eny enyVar;
                    boolean z;
                    byte b2 = b;
                    diy diyVar = this.c;
                    switch (b2) {
                        case 0:
                            List list = (List) obj;
                            eny enyVar2 = diyVar.d1().n;
                            if (enyVar2 != null) {
                                dny dnyVar = enyVar2.a;
                                vf1 vf1Var = dnyVar.a;
                                ioy ioyVar = diyVar.q;
                                e05 e05Var = diyVar.A;
                                enyVar = new eny(new dny(vf1Var, ioy.e(ioyVar, e05Var != null ? e05Var.a() : vz4.j, 0L, null, null, 0L, 0, 0L, 16777214), dnyVar.c, dnyVar.d, dnyVar.e, dnyVar.f, dnyVar.g, dnyVar.h, dnyVar.i, dnyVar.j), enyVar2.b, enyVar2.c);
                                list.add(enyVar);
                            } else {
                                enyVar = null;
                            }
                            return Boolean.valueOf(enyVar != null);
                        case 1:
                            vf1 vf1Var2 = (vf1) obj;
                            ciy ciyVar = diyVar.F;
                            if (ciyVar == null) {
                                ciy ciyVar2 = new ciy(diyVar.p, vf1Var2);
                                vel velVar = new vel(vf1Var2, diyVar.q, diyVar.r, diyVar.t, diyVar.u, diyVar.v, diyVar.w, y9a.b);
                                velVar.d(diyVar.d1().j);
                                ciyVar2.d = velVar;
                                diyVar.F = ciyVar2;
                            } else if (!Intrinsics.f(vf1Var2, ciyVar.b)) {
                                ciyVar.b = vf1Var2;
                                vel velVar2 = ciyVar.d;
                                if (velVar2 != null) {
                                    velVar2.g(vf1Var2, diyVar.q, diyVar.r, diyVar.t, diyVar.u, diyVar.v, diyVar.w, y9a.b);
                                }
                            }
                            cn3.a0(diyVar);
                            a930.H(diyVar);
                            hzg.y(diyVar);
                            return Boolean.TRUE;
                        default:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            ciy ciyVar3 = diyVar.F;
                            if (ciyVar3 == null) {
                                z = false;
                            } else {
                                Function1 function1 = diyVar.B;
                                if (function1 != null) {
                                    function1.invoke(ciyVar3);
                                }
                                ciy ciyVar4 = diyVar.F;
                                if (ciyVar4 != null) {
                                    ciyVar4.c = zBooleanValue;
                                }
                                cn3.a0(diyVar);
                                a930.H(diyVar);
                                hzg.y(diyVar);
                                z = true;
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            this.E = r1;
            r0 = r1;
        }
        vf1 vf1Var = this.p;
        dgh[] dghVarArr = jiv.a;
        mivVar.d(hiv.C, a.c(vf1Var));
        ciy ciyVar = this.F;
        if (ciyVar != null) {
            vf1 vf1Var2 = ciyVar.b;
            liv livVar = hiv.D;
            dgh[] dghVarArr2 = jiv.a;
            dgh dghVar = dghVarArr2[16];
            mivVar.d(livVar, vf1Var2);
            boolean z = ciyVar.c;
            liv livVar2 = hiv.E;
            dgh dghVar2 = dghVarArr2[17];
            mivVar.d(livVar2, Boolean.valueOf(z));
        }
        final byte b2 = 1;
        mivVar.d(vhv.l, new j7(null, new Function1(this) { // from class: biy
            public final /* synthetic */ diy c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                eny enyVar;
                boolean z2;
                byte b3 = b2;
                diy diyVar = this.c;
                switch (b3) {
                    case 0:
                        List list = (List) obj;
                        eny enyVar2 = diyVar.d1().n;
                        if (enyVar2 != null) {
                            dny dnyVar = enyVar2.a;
                            vf1 vf1Var3 = dnyVar.a;
                            ioy ioyVar = diyVar.q;
                            e05 e05Var = diyVar.A;
                            enyVar = new eny(new dny(vf1Var3, ioy.e(ioyVar, e05Var != null ? e05Var.a() : vz4.j, 0L, null, null, 0L, 0, 0L, 16777214), dnyVar.c, dnyVar.d, dnyVar.e, dnyVar.f, dnyVar.g, dnyVar.h, dnyVar.i, dnyVar.j), enyVar2.b, enyVar2.c);
                            list.add(enyVar);
                        } else {
                            enyVar = null;
                        }
                        return Boolean.valueOf(enyVar != null);
                    case 1:
                        vf1 vf1Var4 = (vf1) obj;
                        ciy ciyVar2 = diyVar.F;
                        if (ciyVar2 == null) {
                            ciy ciyVar3 = new ciy(diyVar.p, vf1Var4);
                            vel velVar = new vel(vf1Var4, diyVar.q, diyVar.r, diyVar.t, diyVar.u, diyVar.v, diyVar.w, y9a.b);
                            velVar.d(diyVar.d1().j);
                            ciyVar3.d = velVar;
                            diyVar.F = ciyVar3;
                        } else if (!Intrinsics.f(vf1Var4, ciyVar2.b)) {
                            ciyVar2.b = vf1Var4;
                            vel velVar2 = ciyVar2.d;
                            if (velVar2 != null) {
                                velVar2.g(vf1Var4, diyVar.q, diyVar.r, diyVar.t, diyVar.u, diyVar.v, diyVar.w, y9a.b);
                            }
                        }
                        cn3.a0(diyVar);
                        a930.H(diyVar);
                        hzg.y(diyVar);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        ciy ciyVar4 = diyVar.F;
                        if (ciyVar4 == null) {
                            z2 = false;
                        } else {
                            Function1 function1 = diyVar.B;
                            if (function1 != null) {
                                function1.invoke(ciyVar4);
                            }
                            ciy ciyVar5 = diyVar.F;
                            if (ciyVar5 != null) {
                                ciyVar5.c = zBooleanValue;
                            }
                            cn3.a0(diyVar);
                            a930.H(diyVar);
                            hzg.y(diyVar);
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        final byte b3 = 2;
        mivVar.d(vhv.m, new j7(null, new Function1(this) { // from class: biy
            public final /* synthetic */ diy c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                eny enyVar;
                boolean z2;
                byte b4 = b3;
                diy diyVar = this.c;
                switch (b4) {
                    case 0:
                        List list = (List) obj;
                        eny enyVar2 = diyVar.d1().n;
                        if (enyVar2 != null) {
                            dny dnyVar = enyVar2.a;
                            vf1 vf1Var3 = dnyVar.a;
                            ioy ioyVar = diyVar.q;
                            e05 e05Var = diyVar.A;
                            enyVar = new eny(new dny(vf1Var3, ioy.e(ioyVar, e05Var != null ? e05Var.a() : vz4.j, 0L, null, null, 0L, 0, 0L, 16777214), dnyVar.c, dnyVar.d, dnyVar.e, dnyVar.f, dnyVar.g, dnyVar.h, dnyVar.i, dnyVar.j), enyVar2.b, enyVar2.c);
                            list.add(enyVar);
                        } else {
                            enyVar = null;
                        }
                        return Boolean.valueOf(enyVar != null);
                    case 1:
                        vf1 vf1Var4 = (vf1) obj;
                        ciy ciyVar2 = diyVar.F;
                        if (ciyVar2 == null) {
                            ciy ciyVar3 = new ciy(diyVar.p, vf1Var4);
                            vel velVar = new vel(vf1Var4, diyVar.q, diyVar.r, diyVar.t, diyVar.u, diyVar.v, diyVar.w, y9a.b);
                            velVar.d(diyVar.d1().j);
                            ciyVar3.d = velVar;
                            diyVar.F = ciyVar3;
                        } else if (!Intrinsics.f(vf1Var4, ciyVar2.b)) {
                            ciyVar2.b = vf1Var4;
                            vel velVar2 = ciyVar2.d;
                            if (velVar2 != null) {
                                velVar2.g(vf1Var4, diyVar.q, diyVar.r, diyVar.t, diyVar.u, diyVar.v, diyVar.w, y9a.b);
                            }
                        }
                        cn3.a0(diyVar);
                        a930.H(diyVar);
                        hzg.y(diyVar);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        ciy ciyVar4 = diyVar.F;
                        if (ciyVar4 == null) {
                            z2 = false;
                        } else {
                            Function1 function1 = diyVar.B;
                            if (function1 != null) {
                                function1.invoke(ciyVar4);
                            }
                            ciy ciyVar5 = diyVar.F;
                            if (ciyVar5 != null) {
                                ciyVar5.c = zBooleanValue;
                            }
                            cn3.a0(diyVar);
                            a930.H(diyVar);
                            hzg.y(diyVar);
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        mivVar.d(vhv.n, new j7(null, new lxx(this, b2)));
        jiv.b(mivVar, r0);
    }

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        Trace.beginSection("TextAnnotatedStringNode:measure");
        try {
            vel velVarE1 = e1(ookVar);
            boolean zC = velVarE1.c(j, ookVar.getLayoutDirection());
            eny enyVar = velVarE1.n;
            if (enyVar == null) {
                throw new IllegalStateException("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: " + velVarE1);
            }
            long j2 = enyVar.c;
            enyVar.b.a.b();
            if (zC) {
                ln1.w0(this, 2).p1();
                Function1 function1 = this.s;
                if (function1 != null) {
                    function1.invoke(enyVar);
                }
                ufv ufvVar = this.z;
                if (ufvVar != null) {
                    eny enyVarN = ufvVar.e.n();
                    if (enyVarN != null && !Intrinsics.f(enyVarN.a.a, enyVar.a.a)) {
                        ((ugv) ufvVar.c).b(ufvVar.b);
                    }
                    ufvVar.e = lng.c(ufvVar.e, null, enyVar, 1);
                }
                Map linkedHashMap = this.C;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap(2);
                }
                linkedHashMap.put(dz.a, Integer.valueOf(Math.round(enyVar.d)));
                linkedHashMap.put(dz.b, Integer.valueOf(Math.round(enyVar.e)));
                this.C = linkedHashMap;
            }
            Function1 function2 = this.y;
            if (function2 != null) {
                function2.invoke(enyVar.f);
            }
            int i = (int) (j2 >> 32);
            int i2 = (int) (j2 & 4294967295L);
            jdq jdqVarS = znkVar.S(a930.D(i, i, i2, i2));
            Map map = this.C;
            map.getClass();
            nok nokVarF0 = ookVar.f0(i, i2, map, new n62(jdqVarS, (byte) 5));
            Trace.endSection();
            return nokVarF0;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final void c1(boolean z, boolean z2, boolean z3, boolean z4) {
        if (z2 || z3 || z4) {
            d1().g(this.p, this.q, this.r, this.t, this.u, this.v, this.w, this.x);
        }
        if (this.o) {
            if (z2 || (z && this.E != null)) {
                cn3.a0(this);
            }
            if (z2 || z3 || z4) {
                a930.H(this);
                hzg.y(this);
            }
            if (z) {
                hzg.y(this);
            }
        }
    }

    public final vel d1() {
        vel velVar = this.D;
        if (velVar != null) {
            return velVar;
        }
        vel velVar2 = new vel(this.p, this.q, this.r, this.t, this.u, this.v, this.w, this.x);
        this.D = velVar2;
        return velVar2;
    }

    public final vel e1(j39 j39Var) {
        vel velVar;
        ciy ciyVar = this.F;
        if (ciyVar != null && ciyVar.c && (velVar = ciyVar.d) != null) {
            velVar.d(j39Var);
            return velVar;
        }
        vel velVarD1 = d1();
        velVarD1.d(j39Var);
        return velVarD1;
    }

    @Override // defpackage.xr9
    public final void f(dvh dvhVar) throws Throwable {
        List list;
        lfv lfvVar;
        rt60 rt60Var;
        long j;
        m74 m74Var = dvhVar.b;
        if (this.o) {
            ufv ufvVar = this.z;
            if (ufvVar != null && (lfvVar = (lfv) ((ugv) ufvVar.c).a().e(ufvVar.b)) != null) {
                int iA = !lfvVar.c() ? lfvVar.d().a() : lfvVar.b().a();
                int iA2 = !lfvVar.c() ? lfvVar.b().a() : lfvVar.d().a();
                if (iA != iA2) {
                    sfl sflVar = ufvVar.f;
                    int iC = sflVar != null ? sflVar.c() : 0;
                    if (iA > iC) {
                        iA = iC;
                    }
                    if (iA2 > iC) {
                        iA2 = iC;
                    }
                    v71 v71VarK = ufvVar.e.k(iA, iA2);
                    if (v71VarK != null) {
                        if (ufvVar.e.l()) {
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (m74Var.e() >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (m74Var.e() & 4294967295L));
                            rt60 rt60Var2 = m74Var.c;
                            long jO = rt60Var2.o();
                            rt60Var2.k().q();
                            try {
                                ((s0f) rt60Var2.b).m(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2, 1);
                                rt60Var = rt60Var2;
                                try {
                                    j = jO;
                                    try {
                                        yr9.L(dvhVar, v71VarK, ufvVar.d, 0.0f, null, 60);
                                        u.D(rt60Var, j);
                                    } catch (Throwable th) {
                                        th = th;
                                        u.D(rt60Var, j);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    j = jO;
                                    u.D(rt60Var, j);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                rt60Var = rt60Var2;
                            }
                        } else {
                            yr9.L(dvhVar, v71VarK, ufvVar.d, 0.0f, null, 60);
                        }
                    }
                }
            }
            k74 k74VarK = m74Var.c.k();
            vel velVarE1 = e1(dvhVar);
            eny enyVar = velVarE1.n;
            if (enyVar == null) {
                qfu.h(velVarE1, "Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: ");
                return;
            }
            tel telVar = enyVar.b;
            boolean z = enyVar.e() && this.t != 3;
            if (z) {
                long j2 = enyVar.c;
                zis zisVarE = cn1.e(0L, (((long) Float.floatToRawIntBits((int) (j2 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j2 & 4294967295L))) & 4294967295L));
                k74VarK.q();
                k74.u(k74VarK, zisVarE);
            }
            try {
                nvw nvwVar = this.q.a;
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
                    v5g.G(telVar, k74VarK, yl3VarR, this.q.a.a.b(), fwvVar2, ujyVar2, vbhVar2);
                } else {
                    e05 e05Var = this.A;
                    long jA = e05Var != null ? e05Var.a() : vz4.j;
                    if (jA == 16) {
                        jA = this.q.b() != 16 ? this.q.b() : vz4.b;
                    }
                    telVar.i(k74VarK, jA, fwvVar2, ujyVar2, vbhVar2);
                }
                if (z) {
                    k74VarK.i();
                }
                ciy ciyVar = this.F;
                if (((ciyVar == null || !ciyVar.c) ? x2j.Y(this.p) : false) || !((list = this.x) == null || list.isEmpty())) {
                    dvhVar.a();
                }
            } catch (Throwable th4) {
                if (z) {
                    k74VarK.i();
                }
                throw th4;
            }
        }
    }

    public final boolean f1(Function1 function1, Function1 function2, ufv ufvVar, Function1 function3) {
        boolean z;
        if (this.s != function1) {
            this.s = function1;
            z = true;
        } else {
            z = false;
        }
        if (this.y != function2) {
            this.y = function2;
            z = true;
        }
        if (!Intrinsics.f(this.z, ufvVar)) {
            this.z = ufvVar;
            z = true;
        }
        if (this.B == function3) {
            return z;
        }
        this.B = function3;
        return true;
    }

    @Override // defpackage.suh
    public final int g(ckj ckjVar, znk znkVar, int i) {
        return hzg.h(e1(ckjVar).e(ckjVar.getLayoutDirection()).c());
    }

    public final boolean g1(ioy ioyVar, List list, int i, int i2, boolean z, fqd fqdVar, int i3) {
        boolean z2 = !this.q.c(ioyVar);
        this.q = ioyVar;
        if (!Intrinsics.f(this.x, list)) {
            this.x = list;
            z2 = true;
        }
        if (this.w != i) {
            this.w = i;
            z2 = true;
        }
        if (this.v != i2) {
            this.v = i2;
            z2 = true;
        }
        if (this.u != z) {
            this.u = z;
            z2 = true;
        }
        if (!Intrinsics.f(this.r, fqdVar)) {
            this.r = fqdVar;
            z2 = true;
        }
        if (this.t == i3) {
            return z2;
        }
        this.t = i3;
        return true;
    }

    public final boolean h1(vf1 vf1Var) {
        boolean zF = Intrinsics.f(this.p.c, vf1Var.c);
        boolean z = (zF && Intrinsics.f(this.p.b, vf1Var.b)) ? false : true;
        if (z) {
            this.p = vf1Var;
        }
        if (!zF) {
            this.F = null;
        }
        return z;
    }
}
