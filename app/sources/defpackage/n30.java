package defpackage;

import io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n30 implements nvg {
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public n30(pvg pvgVar, c3n c3nVar) {
        pvgVar.getClass();
        this.b = pvgVar;
    }

    /* JADX WARN: Code duplicated, block: B:144:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:148:0x02d9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v10, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r8v11 */
    @Override // defpackage.nvg
    public final kbt intercept(mvg mvgVar) throws Throwable {
        String str;
        long j;
        x2o x2oVar;
        hym hymVar;
        kbt kbtVarB;
        Long lValueOf;
        boolean z;
        pbt pbtVar;
        long jLongValue;
        v88 v88Var;
        Long l;
        String strA;
        byte b = this.a;
        mvgVar.getClass();
        switch (b) {
            case 0:
                m6t m6tVarB = ((w1s) mvgVar).e.b();
                m6tVarB.a("X-AT-KEY", z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="));
                return far.a((far) this.b, mvgVar, m6tVarB.b());
            default:
                a3o a3oVar = syi.a;
                if (a3oVar == null) {
                    w1s w1sVar = (w1s) mvgVar;
                    return w1sVar.b(w1sVar.e);
                }
                pvg pvgVar = (pvg) this.b;
                xs5 xs5Var = a3oVar.f;
                pvgVar.getClass();
                w1s w1sVar2 = (w1s) mvgVar;
                n6t n6tVarB = w1sVar2.e;
                n1s n1sVar = w1sVar2.a;
                ConcurrentHashMap concurrentHashMap = a3oVar.j;
                x2o x2oVar2 = (x2o) concurrentHashMap.get(n1sVar);
                ?? r8 = 0;
                if (x2oVar2 == null) {
                    cr4 cr4Var = a3oVar.i;
                    long jD = cr4Var.d();
                    str = null;
                    cr4 cr4Var2 = a3oVar.d;
                    long jD2 = cr4Var2.d() - cr4Var.d();
                    long jD3 = cr4Var2.d() - cr4Var.d();
                    long j2 = Math.abs(jD2 - jD3) <= 1 ? (jD2 + jD3) / 2 : 0L;
                    long j3 = jD + j2;
                    int i = c3o.b;
                    hym hymVar2 = iym.a;
                    if (hymVar2 != null) {
                        String strA2 = w6a.a(new xi50(n6tVarB));
                        String str2 = n6tVarB.b;
                        String strF = n6tVarB.c.f("traceparent");
                        j = 0;
                        long j4 = n1sVar.g.c / 1000000;
                        if (j4 > 0) {
                            jLongValue = j4 + 5000;
                        } else {
                            mys mysVar = ((zs5) xs5Var).q.b;
                            jLongValue = (mysVar == null || (v88Var = mysVar.j) == null || (l = v88Var.b) == null) ? 600000L : l.longValue();
                        }
                        v7t v7tVar = new v7t(j3, Long.valueOf(jLongValue), strA2, str2, strF);
                        String str3 = strA2;
                        z4g z4gVar = hymVar2.k;
                        z4gVar.getClass();
                        Iterator it = z4gVar.b.iterator();
                        while (it.hasNext()) {
                            String str4 = str3;
                            fbu.u(it.next());
                            try {
                                throw null;
                            } catch (Exception e) {
                                if (z4gVar.c.compareAndSet(r8, true)) {
                                    ((zxg) z4gVar.a).c(swg.d, e);
                                }
                                str3 = str4;
                                r8 = 0;
                            }
                        }
                        String str5 = (((zs5) hymVar2.f).q.d(str3) && (strA = q0n.a(q0n.c(str3))) != null) ? (String) hymVar2.e(new eym(hymVar2, strA, r8), new fym(hymVar2, r8), new gk(hymVar2, str3, str2, v7tVar, strA)) : null;
                        if (str5 != null) {
                            x2oVar2 = new x2o(str5, j2, j3);
                            concurrentHashMap.put(n1sVar, x2oVar2);
                        }
                    } else {
                        j = 0;
                    }
                    x2oVar2 = null;
                } else {
                    str = null;
                    j = 0;
                }
                x2o x2oVar3 = x2oVar2;
                int i2 = z2o.a[pvgVar.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        k530.a();
                        return str;
                    }
                    if (x2oVar3 == null) {
                        kbtVarB = w1sVar2.b(n6tVarB);
                    } else {
                        String str6 = x2oVar3.a;
                        String str7 = n6tVarB.a.d;
                        if (n6tVarB.c.f("traceparent") == null && ((zs5) xs5Var).u.m(str7)) {
                            m6t m6tVarB2 = n6tVarB.b();
                            m6tVarB2.e("traceparent", str6);
                            n6tVarB = m6tVarB2.b();
                        }
                        zdk zdkVar = ((zs5) xs5Var).v;
                        Float f = (Float) zdkVar.e;
                        boolean z2 = (f != null ? ((xp30) zdkVar.c).C(f.floatValue()) : ((EnabledFeatureConfig) zdkVar.d).isNetworkSpanForwardingEnabled()) && ((d9b) zdkVar.b).m(str7);
                        kbt kbtVarB2 = w1sVar2.b(n6tVarB);
                        try {
                            String strF2 = kbtVarB2.g.f("Content-Length");
                            if (strF2 == null) {
                                strF2 = str;
                            }
                            if (strF2 != null) {
                                try {
                                    lValueOf = Long.valueOf(Long.parseLong(strF2));
                                } catch (Exception unused) {
                                    lValueOf = str;
                                }
                            } else {
                                lValueOf = str;
                            }
                            c7t c7tVarG = a3o.g(n6tVarB, kbtVarB2, x2oVar3, (lValueOf == null && (lValueOf = a3oVar.i(kbtVarB2)) == null) ? j : lValueOf.longValue());
                            int i3 = c3o.b;
                            hym hymVar3 = iym.a;
                            if (hymVar3 != null) {
                                hymVar3.g(c7tVarG);
                            }
                            int i4 = d3o.b;
                            twm twmVar = uwm.a;
                            if (twmVar != null) {
                                String str8 = n6tVarB.a.i;
                                String str9 = n6tVarB.b;
                                str9.getClass();
                                z = !twmVar.g(str8, str9).isEmpty();
                            } else {
                                z = false;
                            }
                            if (z && uwm.a != null) {
                                String strF3 = kbtVarB2.g.f("Content-Encoding");
                                if (strF3 == null) {
                                    strF3 = str;
                                }
                                if ("gzip".equalsIgnoreCase(strF3) && q4g.a(kbtVarB2) && (pbtVar = kbtVarB2.h) != null) {
                                    kbtVarB2 = a3o.h(pbtVar, kbtVarB2, n6tVarB);
                                }
                                ftg ftgVarJ = a3oVar.j(n6tVarB, kbtVarB2);
                                twm twmVar2 = uwm.a;
                                if (twmVar2 != null) {
                                    twmVar2.i(new w4g(c7tVarG.b, n6tVarB.b, c7tVarG.c, c7tVarG.d, c7tVarG.f, c7tVarG.g, c7tVarG.e, null, null, c7tVarG.j, z2 ? str6 : str, ftgVarJ));
                                }
                            }
                            break;
                        } catch (Throwable th) {
                            try {
                                ((zxg) a3oVar.e).c(qwg.d, th);
                                int i5 = c3o.b;
                                hym hymVar4 = iym.a;
                                if (hymVar4 != null) {
                                    hymVar4.i.remove(str6);
                                }
                            } catch (Throwable th2) {
                                concurrentHashMap.remove(n1sVar);
                                throw th2;
                            }
                        }
                        concurrentHashMap.remove(n1sVar);
                        kbtVarB = kbtVarB2;
                    }
                    break;
                } else {
                    try {
                        try {
                            kbtVarB = ((w1s) mvgVar).b(n6tVarB);
                            if (x2oVar3 != null && concurrentHashMap.remove(n1sVar) != null) {
                                int i6 = c3o.b;
                                hym hymVar5 = iym.a;
                                if (hymVar5 != null) {
                                    hymVar5.i.remove(x2oVar3.a);
                                }
                            }
                        } catch (Exception e2) {
                            String strA3 = w6a.a(new xi50(n6tVarB));
                            if (x2oVar3 == null) {
                                x2oVar = x2oVar3;
                                throw e2;
                            }
                            x2oVar = x2oVar3;
                            try {
                                a3oVar.l(x2oVar, ((w1s) mvgVar).a, strA3, n6tVarB, e2);
                                throw e2;
                            } catch (Throwable th3) {
                                th = th3;
                                if (x2oVar != null && concurrentHashMap.remove(n1sVar) != null) {
                                    int i7 = c3o.b;
                                    hymVar = iym.a;
                                    if (hymVar != null) {
                                        hymVar.i.remove(x2oVar.a);
                                    }
                                }
                                throw th;
                            }
                            th = th3;
                            if (x2oVar != null) {
                                int i8 = c3o.b;
                                hymVar = iym.a;
                                if (hymVar != null) {
                                    hymVar.i.remove(x2oVar.a);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        x2oVar = x2oVar3;
                        if (x2oVar != null) {
                            int i9 = c3o.b;
                            hymVar = iym.a;
                            if (hymVar != null) {
                                hymVar.i.remove(x2oVar.a);
                            }
                        }
                        throw th;
                    }
                }
                return kbtVarB;
        }
    }

    public n30(e3o e3oVar, far farVar) {
        this.b = farVar;
    }
}
