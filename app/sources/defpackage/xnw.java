package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xnw {
    public rnw a;
    public final e6x b;
    public final e6x c;
    public z6e d;
    public f2w e;
    public xme f;
    public m1d g;
    public rj00 h;
    public final xgj i;

    public xnw(rnw rnwVar) {
        rnwVar.getClass();
        this.a = rnwVar;
        z6e z6eVar = null;
        e6x e6xVarO = al6.O(null);
        this.b = e6xVarO;
        this.c = e6xVarO;
        rnw rnwVar2 = this.a;
        if (rnwVar2 instanceof pnw) {
            z6eVar = new z6e(((pnw) rnwVar2).a);
        } else if (!(rnwVar2 instanceof qnw)) {
            k530.a();
            throw null;
        }
        this.d = z6eVar;
        this.e = q2j.Q(this.a);
        vcj vcjVar = vcj.Smoother;
        vcjVar.getClass();
        xgj xgjVar = scj.b;
        this.i = (xgjVar == null ? xgj.c : xgjVar).c(vcjVar.getTag());
    }

    public static double e(m1d m1dVar, m6e m6eVar) {
        double dB = m6eVar.c - m1dVar.b();
        if (dB == 0.0d) {
            return 0.0d;
        }
        return f8j.b(m1dVar.a(), m6eVar.b) / dB;
    }

    public final double a(awv awvVar, Double d, Double d2, Double d3, Double d4) {
        double d5;
        double d6;
        double d7;
        awvVar.getClass();
        znw znwVar = (znw) this.c.getValue();
        if (znwVar != null) {
            double d8 = znwVar.k;
            if (d8 > 0.0d) {
                double dDoubleValue = d != null ? d.doubleValue() : awvVar.getAvgAge();
                double dDoubleValue2 = d2 != null ? d2.doubleValue() : awvVar.getAvgWeight();
                double dDoubleValue3 = d3 != null ? d3.doubleValue() : awvVar.getAvgHeight();
                double dDoubleValue4 = d4.doubleValue();
                double d9 = d8 / 60.0d;
                int i = vnw.b[awvVar.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        d6 = ((dDoubleValue3 * 6.25d) + (10.0d * dDoubleValue2)) - (dDoubleValue * 5.0d);
                        d7 = 161.0d;
                    } else {
                        if (i != 3) {
                            k530.a();
                            return 0.0d;
                        }
                        d6 = ((dDoubleValue3 * 6.25d) + (10.0d * dDoubleValue2)) - (dDoubleValue * 5.0d);
                        d7 = 78.0d;
                    }
                    d5 = d6 - d7;
                } else {
                    d5 = (((dDoubleValue3 * 6.25d) + (10.0d * dDoubleValue2)) - (dDoubleValue * 5.0d)) + 5.0d;
                }
                return ((((dDoubleValue4 * 1.0d) / ((d5 / 24.0d) / dDoubleValue2)) * 3.5d) / 1000.0d) * 5.0d * dDoubleValue2 * d9;
            }
        }
        return 0.0d;
    }

    /* JADX WARN: Code duplicated, block: B:98:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:99:0x0451  */
    public final List b(c7e c7eVar) {
        double d;
        double d2;
        double d3;
        double size;
        znw znwVar;
        w6e w6eVar;
        n1d n1dVarC;
        double d4;
        znw znwVar2;
        l8j l8jVar;
        double dB;
        unw unwVar;
        aow aowVar;
        znw znwVar3;
        c7eVar.getClass();
        f8j f8jVar = c7eVar.a;
        f2w f2wVar = this.e;
        if (f2wVar == null) {
            z6e z6eVar = this.d;
            return z6eVar != null ? c(z6eVar, c7eVar) : y9a.b;
        }
        d7e d7eVar = new d7e(f8jVar.a(), f8jVar.d(), f8jVar.f(), c7eVar.b, c7eVar.c, c7eVar.d, c7eVar.e, c7eVar.f, c7eVar.g, c7eVar.h);
        m3a m3aVar = ((snw) f2wVar.c).a;
        w6e w6eVarE = ((y6g) f2wVar.e).e(d7eVar);
        k3a k3aVar = (k3a) f2wVar.g;
        if (k3aVar != null && (w6eVarE instanceof n6e)) {
            n6e n6eVar = (n6e) w6eVarE;
            d7e d7eVar2 = n6eVar.a;
            double d5 = d7eVar2.a.c;
            double d6 = d7eVar2.d;
            ArrayList arrayList = k3aVar.b;
            arrayList.add(new i3a(d5, d6));
            if (arrayList.size() > 20) {
                arrayList.remove(0);
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            int i = 0;
            while (i < size2) {
                if (arrayList.size() == 1) {
                    size = 1.0d;
                    d2 = 1.0d;
                    d3 = 0.0d;
                } else {
                    d2 = 1.0d;
                    d3 = 0.0d;
                    size = ((double) (i + 1)) / ((double) arrayList.size());
                }
                double dPow = Math.pow(size, 1.5d) * d2;
                int i2 = i;
                double d7 = ((i3a) arrayList.get(i)).b;
                if (d7 <= d3) {
                    d7 = 0.1d;
                }
                arrayList2.add(Double.valueOf(Math.pow(d2 / d7, 1.5d) * dPow));
                i = i2 + 1;
            }
            d = 0.0d;
            Iterator it = arrayList2.iterator();
            double dDoubleValue = 0.0d;
            while (it.hasNext()) {
                dDoubleValue += ((Number) it.next()).doubleValue();
            }
            if (dDoubleValue > 0.0d) {
                ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(Double.valueOf(((Number) it2.next()).doubleValue() / dDoubleValue));
                }
                arrayList2 = arrayList3;
            }
            int size3 = arrayList.size();
            double dDoubleValue2 = 0.0d;
            for (int i3 = 0; i3 < size3; i3++) {
                dDoubleValue2 = (((Number) arrayList2.get(i3)).doubleValue() * ((i3a) arrayList.get(i3)).a) + dDoubleValue2;
            }
            l8j l8jVar2 = n6eVar.b;
            w6eVarE = new n6e(d7eVar2, new l8j(l8jVar2.a, l8jVar2.b, dDoubleValue2), n6eVar.c, n6eVar.d);
        } else {
            d = 0.0d;
        }
        aow aowVar2 = (aow) f2wVar.d;
        n1d n1dVarC2 = aowVar2 != null ? aowVar2.b.c() : null;
        if ((w6eVarE instanceof n6e) && n1dVarC2 != null) {
            l8j l8jVarA = n1dVarC2.a();
            n6e n6eVar2 = (n6e) w6eVarE;
            l8j l8jVar3 = n6eVar2.b;
            l8jVarA.getClass();
            double dA = l8jVarA.a(l8jVar3);
            double d8 = l8jVar3.c - l8jVarA.c;
            if (Math.sqrt((d8 * d8) + (dA * dA)) < 3.0d) {
                d7e d7eVar3 = n6eVar2.a;
                double d9 = n6eVar2.c;
                w6eVarE = new u6e(d7eVar3, d9, y6e.underMinimumDistanceThreshold, new r6e(l8jVar3, d9, n6eVar2.d));
            }
        }
        if (!(w6eVarE instanceof p6e)) {
            if (w6eVarE instanceof n6e) {
                n6e n6eVar3 = (n6e) w6eVarE;
                l8j l8jVar4 = n6eVar3.b;
                double d10 = l8jVar4.c;
                aow aowVar3 = (aow) f2wVar.d;
                if (aowVar3 != null && (n1dVarC = (w6eVar = aowVar3.b).c()) != null) {
                    if (m3aVar == null) {
                        double d11 = d10 - n1dVarC.a().c;
                        d4 = d10;
                        double d12 = d;
                        unwVar = new unw(Math.max(d12, d11), Math.max(d12, -d11));
                        znwVar2 = null;
                        l8jVar = l8jVar4;
                        dB = 0.0d;
                    } else {
                        d4 = d10;
                        n1d n1dVar = (n1d) f2wVar.f;
                        if (n1dVar != null) {
                            double d13 = d4 - n1dVar.a().c;
                            double dAbs = Math.abs(d13);
                            l8jVar = l8jVar4;
                            if (n1dVar.a().a(l8jVar) <= 10.0d || dAbs <= 5.0d) {
                                znwVar2 = null;
                                dB = 0.0d;
                                unwVar = new unw(0.0d, 0.0d);
                            } else {
                                f2wVar.f = n6eVar3;
                                znwVar2 = null;
                                dB = 0.0d;
                                unwVar = new unw(Math.max(0.0d, d13), Math.max(0.0d, -d13));
                            }
                        } else {
                            znwVar2 = null;
                            l8jVar = l8jVar4;
                            dB = 0.0d;
                            f2wVar.f = n6eVar3;
                            unwVar = new unw(0.0d, 0.0d);
                        }
                    }
                    double dA2 = n1dVarC.a().a(l8jVar);
                    n1d n1dVarC3 = w6eVar.c();
                    double D = n1dVarC3 == null ? dB : f2w.D(n1dVarC3, n6eVar3);
                    double D2 = f2w.D(n1dVarC, n6eVar3);
                    if (f2w.D(n1dVarC, n6eVar3) > 0.089408d) {
                        dB = n6eVar3.c - n1dVarC.b();
                    }
                    gd20 gd20Var = n6eVar3.d;
                    double d14 = gd20Var.a;
                    double d15 = d4;
                    znwVar = znwVar2;
                    double d16 = gd20Var.b;
                    f2wVar.d = aow.a(aowVar3, n6eVar3, n6eVar3, Math.max(aowVar3.d, d15), Math.min(aowVar3.e, d15), aowVar3.f + unwVar.a, aowVar3.g + unwVar.b, aowVar3.h + dA2, D, Math.max(aowVar3.j, D2), aowVar3.k + dB, aowVar3.l + (Math.sqrt((d16 * d16) + (d14 * d14)) * 111320.0d), aowVar3.m + 1, 0, 0, 0, 0, 122881);
                }
            } else {
                znwVar = null;
                if (!(w6eVarE instanceof u6e)) {
                    k530.a();
                    return null;
                }
                u6e u6eVar = (u6e) w6eVarE;
                aow aowVar4 = (aow) f2wVar.d;
                if (aowVar4 != null) {
                    int i4 = aowVar4.n;
                    int i5 = wnw.a[u6eVar.c.ordinal()];
                    if (i5 == 1) {
                        f2wVar.d = aow.a(aowVar4, null, u6eVar, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0, i4 + 1, aowVar4.o + 1, 0, 0, 106491);
                    } else if (i5 == 2) {
                        f2wVar.d = aow.a(aowVar4, null, u6eVar, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0, i4 + 1, 0, aowVar4.p + 1, 0, 90107);
                    } else if (i5 != 3) {
                        f2wVar.d = aow.a(aowVar4, null, u6eVar, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0, i4 + 1, 0, 0, 0, 122875);
                    } else {
                        f2wVar.d = aow.a(aowVar4, null, u6eVar, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0, i4 + 1, 0, 0, aowVar4.q + 1, 57339);
                    }
                }
            }
            v6e v6eVarS = r2j.S(w6eVarE);
            aowVar = (aow) f2wVar.d;
            if (aowVar != null) {
                znwVar3 = new znw(r2j.S(aowVar.a), r2j.S(aowVar.b), r2j.S(aowVar.c), aowVar.d, aowVar.e, aowVar.f, aowVar.g, aowVar.h, aowVar.i, aowVar.j, aowVar.k, aowVar.l, aowVar.m, aowVar.n, aowVar.o, aowVar.p, aowVar.q);
            } else {
                znwVar3 = znwVar;
            }
            this.b.l(znwVar3);
            return a.c(v6eVarS);
        }
        p6e p6eVar = (p6e) w6eVarE;
        double d17 = p6eVar.b.c;
        f2wVar.d = new aow(p6eVar, p6eVar, p6eVar, d17, d17, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0, 0, 0, 0, 0);
        if (m3aVar != null) {
            f2wVar.f = p6eVar;
        }
        znwVar = null;
        v6e v6eVarS2 = r2j.S(w6eVarE);
        aowVar = (aow) f2wVar.d;
        if (aowVar != null) {
            znwVar3 = new znw(r2j.S(aowVar.a), r2j.S(aowVar.b), r2j.S(aowVar.c), aowVar.d, aowVar.e, aowVar.f, aowVar.g, aowVar.h, aowVar.i, aowVar.j, aowVar.k, aowVar.l, aowVar.m, aowVar.n, aowVar.o, aowVar.p, aowVar.q);
        } else {
            znwVar3 = znwVar;
        }
        this.b.l(znwVar3);
        return a.c(v6eVarS2);
    }

    /* JADX WARN: Code duplicated, block: B:230:0x081e  */
    /* JADX WARN: Code duplicated, block: B:233:0x0835  */
    /* JADX WARN: Code duplicated, block: B:234:0x083e  */
    /* JADX WARN: Code duplicated, block: B:237:0x085b  */
    /* JADX WARN: Code duplicated, block: B:239:0x085e  */
    /* JADX WARN: Code duplicated, block: B:241:0x0863 A[LOOP:19: B:240:0x0861->B:241:0x0863, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:244:0x0879  */
    /* JADX WARN: Code duplicated, block: B:246:0x087d  */
    /* JADX WARN: Code duplicated, block: B:275:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:278:0x0910  */
    /* JADX WARN: Code duplicated, block: B:280:0x091a  */
    /* JADX WARN: Code duplicated, block: B:282:0x093b  */
    /* JADX WARN: Code duplicated, block: B:285:0x094a  */
    /* JADX WARN: Code duplicated, block: B:287:0x0951  */
    /* JADX WARN: Code duplicated, block: B:288:0x0954  */
    /* JADX WARN: Code duplicated, block: B:292:0x096e  */
    /* JADX WARN: Code duplicated, block: B:296:0x0995  */
    /* JADX WARN: Code duplicated, block: B:299:0x09aa A[LOOP:16: B:297:0x09a4->B:299:0x09aa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:301:0x09bf  */
    /* JADX WARN: Code duplicated, block: B:304:0x09ca A[LOOP:17: B:303:0x09c8->B:304:0x09ca, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:306:0x0a01  */
    /* JADX WARN: Code duplicated, block: B:309:0x0a10  */
    /* JADX WARN: Code duplicated, block: B:459:0x0970 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:463:0x08dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:464:0x08d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:465:0x08d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:466:0x08cb A[SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final ArrayList c(z6e z6eVar, c7e c7eVar) {
        double d;
        fhj fhjVar;
        dbr dbrVar;
        xgj xgjVar;
        xgj xgjVar2;
        s6e s6eVar;
        xgj xgjVar3;
        double d2;
        List listC;
        j3a j3aVar;
        List listC2;
        ArrayList arrayList;
        Iterator it;
        v6e m6eVar;
        Iterator it2;
        j3a j3aVar2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int size;
        int i;
        double dC0;
        int size2;
        double dDoubleValue;
        int i2;
        ArrayList arrayList4;
        Iterator it3;
        int size3;
        double d3;
        double d4;
        xjj xjjVar;
        zih zihVar;
        id20 id20Var;
        Iterator it4;
        int i3;
        x3j x3jVar;
        f8j f8jVar;
        id20 id20VarC;
        int i4;
        double[] dArr;
        double[] dArr2;
        int i5;
        h1d h1dVar;
        int i6;
        l3a l3aVar;
        ArrayList arrayList5;
        List list;
        double d5;
        znw znwVarA;
        znw znwVarA2;
        l3a l3aVar2;
        tnw tnwVar;
        znw znwVar;
        j8j j8jVarA;
        ajh ajhVar = z6eVar.b;
        zih zihVar2 = ajhVar.a;
        tgh tghVar = ajhVar.b;
        c7eVar.getClass();
        double d6 = c7eVar.d;
        double d7 = c7eVar.b;
        f8j f8jVar2 = c7eVar.a;
        double d8 = c7eVar.c;
        int i7 = z6eVar.f + 1;
        z6eVar.f = i7;
        xgj xgjVar4 = z6eVar.h;
        fhj fhjVar2 = xgjVar4.a;
        dbr dbrVar2 = z6eVar.a.a;
        ajh ajhVar2 = ajhVar;
        double d9 = 0.0d;
        if (i7 > 10 || d8 < 8.0d) {
            d = d8;
            fhjVar = fhjVar2;
            dbrVar = dbrVar2;
            double d10 = z6eVar.d;
            if (d7 <= d10) {
                StringBuilder sbT = rr4.t("Smoother rejecting out-of-order location with timestamp: ", d7, " <= last: ");
                sbT.append(d10);
                String string = sbT.toString();
                String strA = xgjVar4.a();
                xvv xvvVar = xvv.Info;
                if (fhjVar.a().compareTo(xvvVar) <= 0) {
                    xgjVar3 = xgjVar4;
                    xgjVar3.b(xvvVar, strA, string);
                } else {
                    xgjVar3 = xgjVar4;
                }
                xgjVar = xgjVar3;
                s6eVar = new s6e(c7eVar, c7eVar.b, f8jVar2.c(), x6e.OUT_OF_ORDER);
            } else {
                xgjVar = xgjVar4;
                if (d <= 0.0d || d6 <= 0.0d || d6 > 1000.0d) {
                    StringBuilder sbT2 = rr4.t("Smoother rejecting location with invalid accuracy: ", d, ", ");
                    sbT2.append(d6);
                    String string2 = sbT2.toString();
                    String strA2 = xgjVar.a();
                    xvv xvvVar2 = xvv.Warn;
                    if (fhjVar.a().compareTo(xvvVar2) <= 0) {
                        xgjVar2 = xgjVar;
                        xgjVar2.b(xvvVar2, strA2, string2);
                    } else {
                        xgjVar2 = xgjVar;
                    }
                    xgjVar = xgjVar2;
                    s6eVar = new s6e(c7eVar, c7eVar.b, f8jVar2.c(), x6e.INVALID_ACCURACY);
                } else {
                    s6eVar = null;
                }
            }
        } else {
            String str = "Smoother rejecting initial raw location number " + i7 + " with h. accuracy: " + d8;
            String strA3 = xgjVar4.a();
            xvv xvvVar3 = xvv.Info;
            if (fhjVar2.a().compareTo(xvvVar3) <= 0) {
                xgjVar4.b(xvvVar3, strA3, str);
            }
            d = d8;
            fhjVar = fhjVar2;
            dbrVar = dbrVar2;
            s6eVar = new s6e(c7eVar, c7eVar.b, f8jVar2.c(), x6e.UNDER_LOCATION_COUNT_RECEIVED_THRESHOLD);
            xgjVar = xgjVar4;
        }
        if (s6eVar != null) {
            listC2 = a.c(s6eVar);
        } else if (z6eVar.c == 0.0d) {
            String strA4 = xgjVar.a();
            xvv xvvVar4 = xvv.Info;
            if (fhjVar.a().compareTo(xvvVar4) <= 0) {
                xgjVar.b(xvvVar4, strA4, "Initializing GPSKalmanFilter with first measurement: " + c7eVar);
            }
            kd20 kd20Var = tghVar.d;
            kd20 kd20Var2 = tghVar.c;
            z6eVar.g = new l6e(tghVar, nh60.s(zihVar2), c7eVar);
            x3j x3jVarR = vzd.r(c7eVar);
            z6eVar.e = x3jVarR;
            id20 id20VarA = x3jVarR.a(f8jVar2.c());
            int i8 = kd20Var2.e;
            kd20 kd20Var3 = new kd20(i8);
            int iVariableCount = bjh.Velocity.variableCount();
            for (int i9 = 0; i9 < 3; i9++) {
                kd20Var3.q(i9 * iVariableCount, Double.valueOf(id20VarA.l(i9)));
            }
            int i10 = kd20Var.a;
            if (i8 != i10) {
                wg3.l(fbu.e(i8, i10, "KinematicKalmanFilter.init: initial state dimensions (", ") does not match expected state dimensions (", ")"));
                return null;
            }
            imk imkVar = tghVar.f;
            kd20Var.f(kd20Var3.c);
            kd20Var.a(kd20Var2);
            int i11 = i8 * i8;
            double[] dArr3 = new double[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                dArr3[i12] = i12 / i8 == i12 % i8 ? 1.0d : 0.0d;
            }
            imkVar.f(dArr3);
            imkVar.a(tghVar.e);
            imk imkVar2 = tghVar.k;
            int i13 = imkVar2.a;
            int i14 = 0;
            while (i14 < i13) {
                int i15 = imkVar2.b;
                int i16 = 0;
                while (i16 < i15) {
                    imkVar2.d(i14, i16, Double.valueOf(i14 == i16 ? 1.0d : 0.0d));
                    i16++;
                }
                i14++;
            }
            dbr dbrVar3 = zihVar2.b;
            xar xarVarS = nh60.s(zihVar2);
            dbrVar3.a = new tgh(tghVar.a, tghVar.b);
            id20 id20Var2 = new id20(1.0E-4d, 1.0E-4d, 1.0E-4d);
            dbrVar3.f.clear();
            dbrVar3.b = new id20(3, new double[]{0.0d, 0.0d, 0.0d});
            dbrVar3.e = null;
            dbrVar3.d = null;
            tghVar.h.f(nh60.m(xarVarS.a, 1.0d, id20Var2).c);
            z6eVar.c = d7;
            z6eVar.d = d7;
            listC2 = a.c(new o6e(c7eVar, f8jVar2.e(), c7eVar.b, f8jVar2.c()));
        } else {
            l6e l6eVar = z6eVar.g;
            if (l6eVar != null) {
                x3j x3jVar2 = l6eVar.d;
                id20 id20VarA2 = x3jVar2.a(f8jVar2.c());
                pzc pzcVar = (pzc) CollectionsKt.f0(l6eVar.e);
                zih zihVar3 = zihVar2;
                d2 = 1.0d;
                l6eVar.e.add(new pzc(c7eVar, id20VarA2, d7 - (pzcVar != null ? pzcVar.a : l6eVar.f.a).b, id20VarA2.v(l6eVar.f.b)));
                l6eVar.g.a(d);
                l6eVar.h.a(d6);
                z6eVar.d = d7;
                yel yelVar = dbrVar.c;
                if (yelVar == null) {
                    dbrVar.d = null;
                } else if (dbrVar.d == null) {
                    int i17 = 10;
                    ArrayList arrayList6 = new ArrayList(jz4.q(10, yelVar));
                    for (wtq wtqVar : yelVar.b) {
                        ArrayList arrayList7 = new ArrayList(jz4.q(i17, wtqVar));
                        for (oig oigVar : wtqVar.b) {
                            i8j i8jVar = j8j.Companion;
                            id20 id20VarQ = nh60.q(x3jVar2.a(oigVar.b.c()));
                            i8jVar.getClass();
                            arrayList7.add(new oig(oigVar.a, i8j.a(id20VarQ)));
                        }
                        arrayList6.add(new wtq(new ArrayList(arrayList7)));
                        i17 = 10;
                    }
                    ArrayList arrayList8 = new ArrayList(arrayList6);
                    int i18 = 10;
                    ArrayList arrayList9 = new ArrayList(jz4.q(10, new yel(arrayList8)));
                    Iterator it5 = arrayList8.iterator();
                    while (it5.hasNext()) {
                        List<Pair> listV0 = CollectionsKt.V0((wtq) it5.next());
                        ArrayList arrayList10 = new ArrayList(jz4.q(i18, listV0));
                        for (Pair pair : listV0) {
                            arrayList10.add(new qbv((oig) pair.b, (oig) pair.c));
                        }
                        arrayList9.add(arrayList10);
                        i18 = 10;
                    }
                    ArrayList<qbv> arrayListR = jz4.r(arrayList9);
                    arrayListR.size();
                    Iterator it6 = arrayListR.iterator();
                    double d11 = 0.0d;
                    while (it6.hasNext()) {
                        d11 += ((qbv) it6.next()).c;
                    }
                    for (qbv qbvVar : arrayListR) {
                        qbvVar.d = d11 == 0.0d ? 0.0d : qbvVar.c / d11;
                    }
                    ArrayList arrayList11 = new ArrayList();
                    for (Object obj : arrayListR) {
                        if (Math.abs(((qbv) obj).c) <= Double.MAX_VALUE) {
                            arrayList11.add(obj);
                        }
                    }
                    ArrayList arrayList12 = new ArrayList(jz4.q(10, arrayList11));
                    Iterator it7 = arrayList11.iterator();
                    while (it7.hasNext()) {
                        arrayList12.add(new va00((qbv) it7.next()));
                    }
                    dbrVar.d = zvz.z(0, arrayList12);
                }
                if (l6eVar.e.size() <= 3) {
                    xjjVar = new xjj(y9a.b, l6eVar.e);
                } else {
                    Double dValueOf = Double.valueOf(0.0d);
                    ArrayList arrayList13 = dbrVar.f;
                    if (l6eVar.e.size() <= 3) {
                        k530.l("Lookahead buffer must be larger than 3");
                        return null;
                    }
                    dbrVar.W(l6eVar, null);
                    arrayList13.clear();
                    for (pzc pzcVar2 : l6eVar.e) {
                        vyq vyqVar = pzcVar2.f;
                        id20 id20VarB = x3jVar2.b(vyqVar != null ? vyqVar.a : pzcVar2.b);
                        j8j.Companion.getClass();
                        arrayList13.add(new abr(i8j.a(id20VarB), pzcVar2.a.a.e()));
                    }
                    double d12 = l6eVar.f.a.b;
                    els elsVar = new els();
                    elsVar.b = dbrVar.U(l6eVar);
                    ArrayList arrayList14 = l6eVar.e;
                    ArrayList arrayList15 = new ArrayList();
                    int i19 = 0;
                    for (Object obj2 : arrayList14) {
                        int i20 = i19 + 1;
                        if (i19 < 0) {
                            iz4.p();
                            throw null;
                        }
                        if (((Boolean) ((cbr) elsVar.b).f.get(i19)).booleanValue()) {
                            arrayList15.add(obj2);
                        }
                        i19 = i20;
                    }
                    if (arrayList15.size() <= 3) {
                        xjjVar = new xjj(y9a.b, arrayList15);
                    } else {
                        double d13 = ((pzc) CollectionsKt.d0(l6eVar.e)).a.b - d12;
                        cbr cbrVar = (cbr) elsVar.b;
                        id20 id20VarQ2 = nh60.q(cbrVar.d.a.u(new bbr(cbrVar, (byte) 1)));
                        int i21 = id20VarQ2.d;
                        int i22 = 0;
                        while (true) {
                            if (i22 < i21) {
                                double d14 = id20VarQ2.c[i22];
                                if (d14 <= 0.1d || d14 <= dbrVar.b.l(i22) - 0.010000000000000002d) {
                                    i22++;
                                } else if (d13 <= 10.0d) {
                                    xgj xgjVar5 = dbrVar.g;
                                    String strA5 = xgjVar5.a();
                                    xvv xvvVar5 = xvv.Debug;
                                    if (xgjVar5.a.a().compareTo(xvvVar5) <= 0) {
                                        xgjVar5.b(xvvVar5, strA5, "Smoother adding to lookahead buffer with time " + d13);
                                    }
                                    dbrVar.b = dbrVar.b.u(new zar(elsVar, (byte) 0));
                                    xjjVar = new xjj(y9a.b, l6eVar.e);
                                }
                            }
                            als alsVar = new als();
                            alsVar.b = 0.5d;
                            cbr cbrVar2 = (cbr) elsVar.b;
                            id20 id20VarU = cbrVar2.d.b.u(new bbr(cbrVar2, (byte) 0));
                            els elsVar2 = new els();
                            cbr cbrVar3 = (cbr) elsVar.b;
                            id20 id20VarQ3 = nh60.q(cbrVar3.a.u(new bbr(cbrVar3, (byte) 2)));
                            double[] dArr4 = new double[3];
                            int i23 = 0;
                            for (int i24 = 3; i23 < i24; i24 = 3) {
                                dArr4[i23] = (id20VarQ3.c[i23] > 1.3d ? Double.valueOf(alsVar.b) : dValueOf).doubleValue();
                                i23++;
                                id20VarQ3 = id20VarQ3;
                            }
                            elsVar2.b = new id20(3, dArr4);
                            cbr cbrVar4 = (cbr) elsVar.b;
                            id20 id20VarQ4 = nh60.q(cbrVar4.a.u(new bbr(cbrVar4, (byte) 2)));
                            double[] dArr5 = new double[3];
                            int i25 = 0;
                            for (int i26 = 3; i25 < i26; i26 = 3) {
                                dArr5[i25] = (id20VarQ4.c[i25] > 1.3d ? Double.valueOf(1.0d) : dValueOf).doubleValue();
                                i25++;
                            }
                            id20 id20Var3 = new id20(3, dArr5);
                            loop25: while (true) {
                                id20 id20Var4 = (id20) elsVar2.b;
                                id20Var4.getClass();
                                int i27 = id20Var4.d;
                                int i28 = 0;
                                while (true) {
                                    if (i28 >= i27) {
                                        break loop25;
                                    }
                                    if (id20Var4.c[i28] > 0.0d) {
                                        break;
                                    }
                                    i28++;
                                    elsVar = elsVar;
                                    id20Var3 = id20Var3;
                                    elsVar2 = elsVar2;
                                    alsVar = alsVar;
                                }
                                if (alsVar.b < 0.25d) {
                                    break;
                                }
                                dbrVar.W(l6eVar, dbrVar.T((id20) elsVar2.b, id20VarU, l6eVar.e.size()));
                                cbr cbrVarU = dbrVar.U(l6eVar);
                                alsVar.b *= 0.5d;
                                id20 id20Var5 = id20Var3;
                                als alsVar2 = alsVar;
                                els elsVar3 = elsVar;
                                els elsVar4 = elsVar2;
                                elsVar4.b = nh60.q(cbrVarU.a.u(new bbr(cbrVarU, (byte) 2))).u(new bli(elsVar4, dbrVar, alsVar2, elsVar3, cbrVarU, id20Var5));
                                elsVar = elsVar3;
                                id20Var3 = id20Var5;
                                elsVar2 = elsVar4;
                                alsVar = alsVar2;
                            }
                            els elsVar5 = elsVar;
                            ArrayList arrayListT = dbrVar.T(id20Var3, id20VarU, l6eVar.e.size());
                            dbrVar.W(l6eVar, arrayListT);
                            arrayList13.clear();
                            for (pzc pzcVar3 : l6eVar.e) {
                                vyq vyqVar2 = pzcVar3.f;
                                id20 id20VarB2 = x3jVar2.b(vyqVar2 != null ? vyqVar2.a : pzcVar3.b);
                                j8j.Companion.getClass();
                                arrayList13.add(new abr(i8j.a(id20VarB2), pzcVar3.a.a.e()));
                            }
                            ArrayList arrayList16 = l6eVar.e;
                            ArrayList arrayList17 = new ArrayList(jz4.q(10, arrayList16));
                            int i29 = 0;
                            for (Object obj3 : arrayList16) {
                                int i30 = i29 + 1;
                                if (i29 < 0) {
                                    iz4.p();
                                    throw null;
                                }
                                pzc pzcVar4 = (pzc) obj3;
                                boolean zBooleanValue = ((Boolean) ((cbr) elsVar5.b).f.get(i29)).booleanValue();
                                pzcVar4.g = new h1d(pzcVar4.a.b, zBooleanValue ? (id20) arrayListT.get(i29) : new id20(1.0E-4d, 1.0E-4d, 1.0E-4d), (id20) ((cbr) elsVar5.b).g.get(i29), zBooleanValue);
                                arrayList17.add(new wjj(pzcVar4));
                                i29 = i30;
                            }
                            xjjVar = new xjj(arrayList17, y9a.b);
                        }
                    }
                }
                l6eVar.e = CollectionsKt.O0(xjjVar.b);
                List list2 = xjjVar.a;
                if (list2.isEmpty()) {
                    listC = a.c(new s6e(c7eVar, z6eVar.c, f8jVar2.c(), x6e.INCREASING_LOOKAHEAD_BUFFER));
                } else {
                    List list3 = list2;
                    ArrayList arrayList18 = new ArrayList(jz4.q(10, list3));
                    Iterator it8 = list3.iterator();
                    while (it8.hasNext()) {
                        pzc pzcVar5 = ((wjj) it8.next()).a;
                        c7e c7eVar2 = pzcVar5.a;
                        double d15 = c7eVar2.b - z6eVar.c;
                        ajh ajhVar3 = ajhVar2;
                        if (d15 == ajhVar3.d) {
                            zihVar = zihVar3;
                        } else {
                            ajhVar3.d = d15;
                            zihVar = zihVar3;
                            tghVar.g.f(si3.J(zihVar.a, d15).c);
                        }
                        dbr dbrVar4 = zihVar.b;
                        xar xarVarS2 = nh60.s(zihVar);
                        double dDoubleValue2 = Double.valueOf(d15).doubleValue();
                        h1d h1dVar2 = dbrVar4.e;
                        if (h1dVar2 == null || (id20Var = h1dVar2.b) == null) {
                            id20Var = new id20(0.0d, 0.0d, 1.0E-4d);
                        }
                        h1d h1dVar3 = dbrVar4.e;
                        if (h1dVar3 == null || h1dVar3.c == null) {
                            it4 = it8;
                            double[] dArr6 = {1.0d, 1.0d, 1.0d};
                            zihVar3 = zihVar;
                            if (3 * 1 == dArr6.length) {
                                i3 = 3;
                                if (dArr6.length != 3) {
                                    k530.l("Vector.init: length of the data is not valid");
                                }
                            } else {
                                k530.l("Matrix.init: Invalid data length");
                            }
                            if (ajhVar3.c) {
                                ajhVar3.c = false;
                            }
                            tghVar.a();
                            z6eVar.a();
                            z6eVar.c = c7eVar2.b;
                            dbrVar.e = pzcVar5.g;
                            x3jVar = z6eVar.e;
                            f8jVar = c7eVar2.a;
                            if (x3jVar != null) {
                                id20VarC = x3jVar.a(f8jVar.c());
                            } else {
                                id20VarC = f8jVar.c();
                            }
                            double d16 = c7eVar2.c;
                            dArr = new double[]{d16, d16, c7eVar2.d};
                            if (3 * 1 == dArr.length) {
                                k530.l("Matrix.init: Invalid data length");
                                return null;
                            }
                            if (dArr.length == 3) {
                                k530.l("Vector.init: length of the data is not valid");
                                return null;
                            }
                            dArr2 = new double[3];
                            i5 = 0;
                            for (i4 = 3; i5 < i4; i4 = 3) {
                                dArr2[i5] = Math.pow(dArr[i5], 2.0d);
                                i5++;
                                dArr = dArr;
                            }
                            if (3 * 1 == dArr2.length) {
                                k530.l("Matrix.init: Invalid data length");
                                return null;
                            }
                            if (dArr2.length == 3) {
                                k530.l("Vector.init: length of the data is not valid");
                                return null;
                            }
                            id20VarC.getClass();
                            tghVar.b(id20VarC);
                            ajhVar3.c = true;
                            j8j j8jVarA2 = z6eVar.a();
                            h1dVar = pzcVar5.g;
                            vyq vyqVar3 = pzcVar5.f;
                            if (h1dVar == null && vyqVar3 != null) {
                                double dM = vyqVar3.b.m();
                                boolean z = dM >= 0.1d;
                                if (h1dVar.d && z) {
                                    l6eVar.i.a(dM);
                                }
                            }
                            l6eVar.f = pzcVar5;
                            arrayList18.add(new m6e(c7eVar2, j8jVarA2, z6eVar.c, j8jVarA2.c(), szi.c0(tghVar.i)));
                            it8 = it4;
                            ajhVar2 = ajhVar3;
                        } else {
                            it4 = it8;
                            zihVar3 = zihVar;
                            i3 = 3;
                        }
                        nh60.m(xarVarS2.a, dDoubleValue2, id20Var).a(tghVar.h);
                        double[] dArr7 = new double[i3];
                        // fill-array-data instruction
                        dArr7[0] = 0.0d;
                        dArr7[1] = 0.0d;
                        dArr7[2] = 0.0d;
                        dbrVar4.b = new id20(i3, dArr7);
                        dbrVar4.e = null;
                        if (ajhVar3.c) {
                            ajhVar3.c = false;
                        }
                        tghVar.a();
                        z6eVar.a();
                        z6eVar.c = c7eVar2.b;
                        dbrVar.e = pzcVar5.g;
                        x3jVar = z6eVar.e;
                        f8jVar = c7eVar2.a;
                        if (x3jVar != null) {
                            id20VarC = x3jVar.a(f8jVar.c());
                        } else {
                            id20VarC = f8jVar.c();
                        }
                        double d17 = c7eVar2.c;
                        dArr = new double[]{d17, d17, c7eVar2.d};
                        if (3 * 1 == dArr.length) {
                            k530.l("Matrix.init: Invalid data length");
                            return null;
                        }
                        if (dArr.length == 3) {
                            k530.l("Vector.init: length of the data is not valid");
                            return null;
                        }
                        dArr2 = new double[3];
                        i5 = 0;
                        while (i5 < i4) {
                            dArr2[i5] = Math.pow(dArr[i5], 2.0d);
                            i5++;
                            dArr = dArr;
                        }
                        if (3 * 1 == dArr2.length) {
                            k530.l("Matrix.init: Invalid data length");
                            return null;
                        }
                        if (dArr2.length == 3) {
                            k530.l("Vector.init: length of the data is not valid");
                            return null;
                        }
                        id20VarC.getClass();
                        tghVar.b(id20VarC);
                        ajhVar3.c = true;
                        j8j j8jVarA3 = z6eVar.a();
                        h1dVar = pzcVar5.g;
                        vyq vyqVar4 = pzcVar5.f;
                        if (h1dVar == null) {
                        }
                        l6eVar.f = pzcVar5;
                        arrayList18.add(new m6e(c7eVar2, j8jVarA3, z6eVar.c, j8jVarA3.c(), szi.c0(tghVar.i)));
                        it8 = it4;
                        ajhVar2 = ajhVar3;
                    }
                    listC = arrayList18;
                }
                if (listC == null) {
                }
                j3aVar = z6eVar.i;
                if (j3aVar != null) {
                    List list4 = listC;
                    arrayList = new ArrayList(jz4.q(10, list4));
                    it = list4.iterator();
                    while (it.hasNext()) {
                        m6eVar = (v6e) it.next();
                        if (m6eVar instanceof m6e) {
                            m6e m6eVar2 = (m6e) m6eVar;
                            c7e c7eVar3 = m6eVar2.a;
                            j8j j8jVar = m6eVar2.b;
                            double dF = c7eVar3.a.f();
                            double d18 = c7eVar3.d;
                            arrayList2 = j3aVar.a;
                            arrayList2.add(new h3a(dF, d18));
                            if (arrayList2.size() > 20) {
                                arrayList2.remove(0);
                            }
                            arrayList3 = new ArrayList();
                            size = arrayList2.size();
                            i = 0;
                            while (i < size) {
                                size3 = arrayList2.size();
                                if (size3 == 1) {
                                    d3 = d2;
                                } else {
                                    d3 = ((double) (i + 1)) / ((double) size3);
                                }
                                double dPow = Math.pow(d3, 1.5d) * d2;
                                d4 = ((h3a) arrayList2.get(i)).b;
                                if (d4 > 0.0d) {
                                    d4 = 0.1d;
                                }
                                arrayList3.add(Double.valueOf(Math.pow(d2 / d4, 1.5d) * dPow));
                                i++;
                                j3aVar = j3aVar;
                                it = it;
                            }
                            it2 = it;
                            j3aVar2 = j3aVar;
                            dC0 = CollectionsKt.C0(arrayList3);
                            if (dC0 > 0.0d) {
                                arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                                it3 = arrayList3.iterator();
                                while (it3.hasNext()) {
                                    arrayList4.add(Double.valueOf(((Number) it3.next()).doubleValue() / dC0));
                                }
                                arrayList3 = arrayList4;
                            }
                            size2 = arrayList2.size();
                            dDoubleValue = 0.0d;
                            for (i2 = 0; i2 < size2; i2++) {
                                dDoubleValue = (((Number) arrayList3.get(i2)).doubleValue() * ((h3a) arrayList2.get(i2)).a) + dDoubleValue;
                            }
                            j8j j8jVar2 = new j8j(j8jVar.a, j8jVar.b, dDoubleValue);
                            double d19 = m6eVar2.c;
                            id20 id20Var6 = m6eVar2.d;
                            id20 id20Var7 = m6eVar2.e;
                            id20Var6.getClass();
                            m6eVar = new m6e(c7eVar3, j8jVar2, d19, id20Var6, id20Var7);
                        } else {
                            it2 = it;
                            j3aVar2 = j3aVar;
                        }
                        arrayList.add(m6eVar);
                        j3aVar = j3aVar2;
                        it = it2;
                    }
                    listC2 = arrayList;
                } else {
                    listC2 = listC;
                }
            } else {
                d2 = 1.0d;
            }
            listC = y9a.b;
            j3aVar = z6eVar.i;
            if (j3aVar != null) {
                List list5 = listC;
                arrayList = new ArrayList(jz4.q(10, list5));
                it = list5.iterator();
                while (it.hasNext()) {
                    m6eVar = (v6e) it.next();
                    if (m6eVar instanceof m6e) {
                        m6e m6eVar3 = (m6e) m6eVar;
                        c7e c7eVar4 = m6eVar3.a;
                        j8j j8jVar3 = m6eVar3.b;
                        double dF2 = c7eVar4.a.f();
                        double d110 = c7eVar4.d;
                        arrayList2 = j3aVar.a;
                        arrayList2.add(new h3a(dF2, d110));
                        if (arrayList2.size() > 20) {
                            arrayList2.remove(0);
                        }
                        arrayList3 = new ArrayList();
                        size = arrayList2.size();
                        i = 0;
                        while (i < size) {
                            size3 = arrayList2.size();
                            if (size3 == 1) {
                                d3 = d2;
                            } else {
                                d3 = ((double) (i + 1)) / ((double) size3);
                            }
                            double dPow2 = Math.pow(d3, 1.5d) * d2;
                            d4 = ((h3a) arrayList2.get(i)).b;
                            if (d4 > 0.0d) {
                                d4 = 0.1d;
                            }
                            arrayList3.add(Double.valueOf(Math.pow(d2 / d4, 1.5d) * dPow2));
                            i++;
                            j3aVar = j3aVar;
                            it = it;
                        }
                        it2 = it;
                        j3aVar2 = j3aVar;
                        dC0 = CollectionsKt.C0(arrayList3);
                        if (dC0 > 0.0d) {
                            arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                            it3 = arrayList3.iterator();
                            while (it3.hasNext()) {
                                arrayList4.add(Double.valueOf(((Number) it3.next()).doubleValue() / dC0));
                            }
                            arrayList3 = arrayList4;
                        }
                        size2 = arrayList2.size();
                        dDoubleValue = 0.0d;
                        while (i2 < size2) {
                            dDoubleValue = (((Number) arrayList3.get(i2)).doubleValue() * ((h3a) arrayList2.get(i2)).a) + dDoubleValue;
                        }
                        j8j j8jVar4 = new j8j(j8jVar3.a, j8jVar3.b, dDoubleValue);
                        double d111 = m6eVar3.c;
                        id20 id20Var8 = m6eVar3.d;
                        id20 id20Var9 = m6eVar3.e;
                        id20Var8.getClass();
                        m6eVar = new m6e(c7eVar4, j8jVar4, d111, id20Var8, id20Var9);
                    } else {
                        it2 = it;
                        j3aVar2 = j3aVar;
                    }
                    arrayList.add(m6eVar);
                    j3aVar = j3aVar2;
                    it = it2;
                }
                listC2 = arrayList;
            } else {
                listC2 = listC;
            }
        }
        ArrayList arrayList19 = new ArrayList();
        Iterator it9 = listC2.iterator();
        while (it9.hasNext()) {
            v6e q6eVar = (v6e) it9.next();
            boolean z2 = q6eVar instanceof m6e;
            e6x e6xVar = this.c;
            if (z2 && (znwVar = (znw) e6xVar.getValue()) != null) {
                Object obj4 = znwVar.b;
                m1d m1dVar = obj4 instanceof m1d ? (m1d) obj4 : null;
                if (m1dVar != null && (j8jVarA = m1dVar.a()) != null) {
                    m6e m6eVar4 = (m6e) q6eVar;
                    j8j j8jVar5 = m6eVar4.b;
                    double dM2 = j8jVar5.c().v(j8jVarA.c()).m();
                    rnw rnwVar = this.a;
                    rnwVar.getClass();
                    if (!(rnwVar instanceof pnw) && !(rnwVar instanceof qnw)) {
                        k530.a();
                        return null;
                    }
                    if (dM2 < Math.max(3.0d, m6eVar4.a.c * 0.75d)) {
                        q6eVar = new q6e(m6eVar4.a, j8jVar5, m6eVar4.c, m6eVar4.d, m6eVar4.e, x6e.UNDER_MINIMUM_DISTANCE_THRESHOLD);
                    }
                }
            }
            arrayList19.add(q6eVar);
            boolean z3 = q6eVar instanceof o6e;
            e6x e6xVar2 = this.b;
            if (z3) {
                o6e o6eVar = (o6e) q6eVar;
                j8j j8jVar6 = o6eVar.b;
                double d20 = j8jVar6.c;
                e6xVar2.m(null, new znw(o6eVar, o6eVar, o6eVar, d20, d20, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0, 0, 0, 0, 0));
                rnw rnwVar2 = this.a;
                rnwVar2.getClass();
                if (rnwVar2 instanceof pnw) {
                    l3aVar = ((pnw) rnwVar2).a.b;
                } else {
                    if (!(rnwVar2 instanceof qnw)) {
                        k530.a();
                        return null;
                    }
                    l3aVar = null;
                }
                if (l3aVar != null) {
                    this.g = o6eVar;
                }
                d(j8jVar6);
            } else {
                if (q6eVar instanceof m6e) {
                    m6e m6eVar5 = (m6e) q6eVar;
                    j8j j8jVar7 = m6eVar5.b;
                    double d21 = j8jVar7.c;
                    znw znwVar2 = (znw) e6xVar.getValue();
                    if (znwVar2 != null) {
                        m1d m1dVar2 = (m1d) znwVar2.b;
                        rnw rnwVar3 = this.a;
                        rnwVar3.getClass();
                        if (rnwVar3 instanceof pnw) {
                            l3aVar2 = ((pnw) rnwVar3).a.b;
                        } else {
                            if (!(rnwVar3 instanceof qnw)) {
                                k530.a();
                                return null;
                            }
                            l3aVar2 = null;
                        }
                        if (l3aVar2 == null) {
                            arrayList5 = arrayList19;
                            list = listC2;
                            tnwVar = new tnw(Math.max(d9, j8jVar7.c - m1dVar2.a().c), Math.max(0.0d, -(j8jVar7.c - m1dVar2.a().c)));
                            d5 = 0.0d;
                        } else {
                            arrayList5 = arrayList19;
                            list = listC2;
                            m1d m1dVar3 = this.g;
                            if (m1dVar3 != null) {
                                double d22 = j8jVar7.c - m1dVar3.a().c;
                                double dAbs = Math.abs(d22);
                                if (f8j.b(m1dVar3.a(), j8jVar7) <= 10.0d || dAbs <= 5.0d) {
                                    d5 = 0.0d;
                                    tnwVar = new tnw(0.0d, 0.0d);
                                } else {
                                    this.g = m6eVar5;
                                    d5 = 0.0d;
                                    tnwVar = new tnw(Math.max(0.0d, d22), Math.max(0.0d, -d22));
                                }
                            } else {
                                d5 = 0.0d;
                                this.g = m6eVar5;
                                tnwVar = new tnw(0.0d, 0.0d);
                            }
                        }
                        znwVarA2 = znw.a(znwVar2, m6eVar5, m6eVar5, Math.max(znwVar2.d, d21), Math.min(znwVar2.e, d21), znwVar2.f + tnwVar.a, znwVar2.g + tnwVar.b, f8j.b(m1dVar2.a(), j8jVar7) + znwVar2.h, e(m1dVar2, m6eVar5), Math.max(znwVar2.j, e(m1dVar2, m6eVar5)), znwVar2.k + (e(m1dVar2, m6eVar5) > 0.089408d ? m6eVar5.c - m1dVar2.b() : d5), nh60.q(m6eVar5.e).m() + znwVar2.l, znwVar2.m + 1, 0, 0, 0, 0, 122881);
                    } else {
                        arrayList5 = arrayList19;
                        list = listC2;
                        it9 = it9;
                        d5 = d9;
                        znwVarA2 = null;
                    }
                    e6xVar2.l(znwVarA2);
                    d(j8jVar7);
                } else {
                    arrayList5 = arrayList19;
                    list = listC2;
                    it9 = it9;
                    d5 = d9;
                    if (!(q6eVar instanceof t6e)) {
                        k530.a();
                        return null;
                    }
                    t6e t6eVar = (t6e) q6eVar;
                    znw znwVar3 = (znw) e6xVar.getValue();
                    if (znwVar3 != null) {
                        int i31 = znwVar3.n;
                        int i32 = vnw.a[t6eVar.d().ordinal()];
                        if (i32 == 1) {
                            znwVarA = znw.a(znwVar3, null, t6eVar, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0, i31 + 1, znwVar3.o + 1, 0, 0, 106491);
                        } else if (i32 != 2) {
                            znwVarA = i32 != 3 ? znw.a(znwVar3, null, t6eVar, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0, i31 + 1, 0, 0, 0, 122875) : znw.a(znwVar3, null, t6eVar, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0, i31 + 1, 0, 0, znwVar3.q + 1, 57339);
                        } else {
                            znwVarA = znw.a(znwVar3, null, t6eVar, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0, i31 + 1, 0, znwVar3.p + 1, 0, 90107);
                        }
                    } else {
                        znwVarA = null;
                    }
                    e6xVar2.l(znwVarA);
                }
                arrayList19 = arrayList5;
                listC2 = list;
                it9 = it9;
                d9 = d5;
            }
        }
        ArrayList arrayList20 = arrayList19;
        List list6 = listC2;
        if (arrayList20.isEmpty()) {
            i6 = 0;
        } else {
            Iterator it10 = arrayList20.iterator();
            i6 = 0;
            while (it10.hasNext()) {
                if ((((v6e) it10.next()) instanceof m6e) && (i6 = i6 + 1) < 0) {
                    iz4.o();
                    throw null;
                }
            }
        }
        String strE = fbu.e(i6, list6.size(), "Smoother accepted ", " out of ", " locations");
        xgj xgjVar6 = this.i;
        String strA6 = xgjVar6.a();
        xvv xvvVar6 = xvv.Debug;
        if (xgjVar6.a.a().compareTo(xvvVar6) <= 0) {
            xgjVar6.b(xvvVar6, strA6, strE);
        }
        return arrayList20;
    }

    public final void d(j8j j8jVar) {
        xme xmeVar = this.f;
        if (xmeVar != null) {
            HashSet hashSet = (HashSet) xmeVar.d;
            HashSet hashSet2 = (HashSet) xmeVar.c;
            j8jVar.getClass();
            rj00 rj00Var = (rj00) xmeVar.b;
            if (rj00Var.b.b <= 0.0d) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = hashSet2.iterator();
            it.getClass();
            while (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                qbv qbvVar = (qbv) next;
                if (qbvVar.b(j8jVar.c()) <= 35.0d) {
                    arrayList.add(qbvVar);
                }
            }
            hashSet2.removeAll(arrayList);
            hashSet.addAll(arrayList);
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                double d = ((qbv) it2.next()).c;
            }
            rj00Var.m();
        }
    }

    public final void f(yel yelVar) {
        dbr dbrVar;
        yel yelVar2;
        rnw rnwVar = this.a;
        rnwVar.getClass();
        if (rnwVar instanceof pnw) {
            dbrVar = ((pnw) rnwVar).a.a;
        } else {
            if (!(rnwVar instanceof qnw)) {
                k530.a();
                return;
            }
            dbrVar = null;
        }
        if (dbrVar == null) {
            dbrVar = null;
        }
        if (dbrVar != null) {
            rnw rnwVar2 = this.a;
            rnwVar2.getClass();
            if (!(rnwVar2 instanceof pnw) && !(rnwVar2 instanceof qnw)) {
                k530.a();
                return;
            }
            if (yelVar != null) {
                ArrayList arrayList = new ArrayList(jz4.q(10, yelVar));
                Iterator<wtq<T>> it = yelVar.iterator();
                while (it.hasNext()) {
                    arrayList.add(new wtq(CollectionsKt.O0((List) it.next())));
                }
                yelVar2 = new yel(new ArrayList(arrayList));
            } else {
                yelVar2 = null;
            }
            dbrVar.c = yelVar2;
            dbrVar.d = null;
        }
    }
}
