package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.text.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class eql {
    public static final long f;
    public final zk60 a;
    public final p7o b;
    public final anc c;
    public final g4y d;
    public final ofy e;

    static {
        vu9 vu9Var = wu9.c;
        f = wu9.f(bb20.G0(30, cv9.DAYS));
    }

    public eql(zk60 zk60Var, p7o p7oVar, anc ancVar, g4y g4yVar, ofy ofyVar) {
        p7oVar.getClass();
        g4yVar.getClass();
        ofyVar.getClass();
        this.a = zk60Var;
        this.b = p7oVar;
        this.c = ancVar;
        this.d = g4yVar;
        this.e = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, yk6 yk6Var) {
        xpl xplVar;
        if (yk6Var instanceof xpl) {
            xplVar = (xpl) yk6Var;
            int i = xplVar.k;
            if ((i & Level.ALL_INT) != 0) {
                xplVar.k = i - Level.ALL_INT;
            } else {
                xplVar = new xpl(this, yk6Var);
            }
        } else {
            xplVar = new xpl(this, yk6Var);
        }
        Object objF = xplVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = xplVar.k;
        boolean z = true;
        if (i2 == 0) {
            hzg.W(objF);
            xplVar.h = j;
            xplVar.k = 1;
            objF = f(j, xplVar);
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = xplVar.h;
            hzg.W(objF);
        }
        if (((Boolean) objF).booleanValue()) {
            z = false;
            break;
        }
        List listA = this.b.a();
        if (!(listA instanceof Collection) || !listA.isEmpty()) {
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                if (((lam) it.next()).a == j) {
                    z = false;
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:59:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:60:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object b(long j, double d, b40 b40Var, yk6 yk6Var) {
        ypl yplVar;
        b40 b40Var2;
        Object objA;
        double d2;
        long j2;
        long j3;
        double d3;
        ugz ugzVar;
        ugz ugzVar2;
        ofy ofyVar;
        ugz ugzVar3;
        boolean z;
        if (yk6Var instanceof ypl) {
            yplVar = (ypl) yk6Var;
            int i = yplVar.m;
            if ((i & Level.ALL_INT) != 0) {
                yplVar.m = i - Level.ALL_INT;
            } else {
                yplVar = new ypl(this, yk6Var);
            }
        } else {
            yplVar = new ypl(this, yk6Var);
        }
        Object obj = yplVar.k;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = yplVar.m;
        if (i2 == 0) {
            hzg.W(obj);
            b40Var2 = b40Var;
            yplVar.j = b40Var2;
            yplVar.h = j;
            yplVar.i = d;
            yplVar.m = 1;
            objA = a(j, yplVar);
            if (objA == obj2) {
                return obj2;
            }
            d2 = d;
            j2 = j;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            double d4 = yplVar.i;
            long j4 = yplVar.h;
            b40 b40Var3 = yplVar.j;
            hzg.W(obj);
            objA = obj;
            b40Var2 = b40Var3;
            d2 = d4;
            j2 = j4;
        }
        boolean zBooleanValue = ((Boolean) objA).booleanValue();
        ej3 bounds = b40Var2.getBounds();
        if (bounds == null || bounds.getTopLeftLatitude() == Double.MIN_VALUE) {
            tgz tgzVar = ugz.Companion;
            List<xwt> routes = b40Var2.getRoutes();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = routes.iterator();
            while (it.hasNext()) {
                List<bci> lineSegments = ((xwt) it.next()).getLineSegments();
                if (lineSegments == null) {
                    lineSegments = y9a.b;
                }
                oz4.w(arrayList, lineSegments);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                vtq polyline = ((bci) it2.next()).getPolyline();
                cuq polylineData = polyline != null ? polyline.toPolylineData() : null;
                if (polylineData != null) {
                    arrayList2.add(polylineData);
                }
            }
            ArrayList<vie> arrayList3 = new ArrayList();
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                oz4.w(arrayList3, a3j.K(((cuq) it3.next()).a));
            }
            tgzVar.getClass();
            vie vieVar = (vie) CollectionsKt.firstOrNull(arrayList3);
            if (vieVar == null) {
                ugzVar2 = null;
                j3 = j2;
                d3 = d2;
            } else {
                double d5 = vieVar.b;
                double dMax = vieVar.c;
                double dMin = d5;
                double dMax2 = dMin;
                double dMin2 = dMax;
                for (vie vieVar2 : arrayList3) {
                    long j5 = j2;
                    double d6 = vieVar2.b;
                    double d7 = d2;
                    double d8 = vieVar2.c;
                    dMax2 = Math.max(dMax2, d6);
                    dMin = Math.min(dMin, vieVar2.b);
                    dMax = Math.max(dMax, d8);
                    dMin2 = Math.min(dMin2, d8);
                    j2 = j5;
                    d2 = d7;
                }
                j3 = j2;
                d3 = d2;
                ugzVar = new ugz(dMax2, dMin, dMax, dMin2);
            }
            ofyVar = this.e;
            if (zBooleanValue || ugzVar2 == null) {
                ugzVar3 = ugzVar2;
                tfj tfjVarA = ofyVar.a();
                String strD = v30.d(j3);
                if (ugzVar3 == null) {
                    z = true;
                } else {
                    z = false;
                }
                StringBuilder sbR = sh5.r(zBooleanValue, "enqueue skipped trailId=", strD, " canEnqueue=", " boxNull=");
                sbR.append(z);
                tfj.i(tfjVarA, "NavigationDetectedIamUseCase", sbR.toString(), null, 12);
            } else {
                p7o p7oVar = this.b;
                List listA = p7oVar.a();
                ((duy) this.d).getClass();
                long j6 = j3;
                p7oVar.c(CollectionsKt.t0(listA, new lam(j6, d3, System.currentTimeMillis(), ugzVar2)));
                tfj.i(ofyVar.a(), "NavigationDetectedIamUseCase", "enqueued trailId=" + v30.d(j6) + " box=" + ugzVar2, null, 12);
            }
            return Unit.a;
        }
        ugzVar = new ugz(bounds.getTopLeftLatitude(), bounds.getBottomRightLatitude(), bounds.getBottomRightLongitude(), bounds.getTopLeftLongitude());
        j3 = j2;
        d3 = d2;
        ugzVar2 = ugzVar;
        ofyVar = this.e;
        if (zBooleanValue) {
            ugzVar3 = ugzVar2;
            tfj tfjVarA2 = ofyVar.a();
            String strD2 = v30.d(j3);
            if (ugzVar3 == null) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sbR2 = sh5.r(zBooleanValue, "enqueue skipped trailId=", strD2, " canEnqueue=", " boxNull=");
            sbR2.append(z);
            tfj.i(tfjVarA2, "NavigationDetectedIamUseCase", sbR2.toString(), null, 12);
        } else {
            ugzVar3 = ugzVar2;
            tfj tfjVarA3 = ofyVar.a();
            String strD3 = v30.d(j3);
            if (ugzVar3 == null) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sbR3 = sh5.r(zBooleanValue, "enqueue skipped trailId=", strD3, " canEnqueue=", " boxNull=");
            sbR3.append(z);
            tfj.i(tfjVarA3, "NavigationDetectedIamUseCase", sbR3.toString(), null, 12);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:103:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:91:0x028a  */
    public final Object c(b40 b40Var, rj00 rj00Var, vie vieVar, boolean z, boolean z2, yk6 yk6Var) {
        zpl zplVar;
        ofy ofyVar;
        Set set;
        n3l n3lVar;
        Long l;
        Object obj;
        boolean z3;
        Object fctVar;
        Object fctVar2;
        if (yk6Var instanceof zpl) {
            zplVar = (zpl) yk6Var;
            int i = zplVar.k;
            if ((i & Level.ALL_INT) != 0) {
                zplVar.k = i - Level.ALL_INT;
            } else {
                zplVar = new zpl(this, yk6Var);
            }
        } else {
            zplVar = new zpl(this, yk6Var);
        }
        zpl zplVar2 = zplVar;
        Object obj2 = zplVar2.i;
        Object obj3 = vo6.COROUTINE_SUSPENDED;
        int i2 = zplVar2.k;
        if (i2 == 0) {
            hzg.W(obj2);
            ofy ofyVar2 = this.e;
            if (b40Var == null || rj00Var == null || b40Var.getRemoteId() <= 0) {
                ofyVar = ofyVar2;
                tfj tfjVarA = ofyVar.a();
                boolean z4 = b40Var != null;
                boolean z5 = rj00Var != null;
                Long lValueOf = b40Var != null ? Long.valueOf(b40Var.getRemoteId()) : null;
                StringBuilder sbE = phd.e("detection not run: map=", z4, " session=", z5, " remoteId=");
                sbE.append(lValueOf);
                set = null;
                tfj.i(tfjVarA, "NavigationDetectedIamUseCase", sbE.toString(), null, 12);
                n3lVar = null;
            } else {
                long remoteId = b40Var.getRemoteId();
                zk60 zk60Var = this.a;
                p7o p7oVar = (p7o) zk60Var.d;
                ofy ofyVar3 = (ofy) zk60Var.c;
                vieVar.getClass();
                double d = vieVar.b;
                double d2 = vieVar.c;
                n3l n3lVar2 = vieVar.d;
                double d3 = n3lVar2 != null ? n3lVar2.a : 0.0d;
                ofyVar = ofyVar2;
                rj00Var.a(d, d2, d3);
                double d4 = d;
                double d5 = d2;
                double d6 = d3;
                if (rj00Var.o()) {
                    ozq ozqVar = r8.a;
                    ozq ozqVar2 = r8.a;
                    t7o t7oVar = new t7o(remoteId);
                    kzq kzqVar = kzq.Apply;
                    Object objA = ozqVar.a(t7oVar, "", kzqVar);
                    String str = (String) ozqVar2.a(new u7o(remoteId), "", kzqVar);
                    Double dF = b.f((String) objA);
                    Double dF2 = b.f(str);
                    j8j j8jVar = (dF == null || dF2 == null) ? null : new j8j(dF.doubleValue(), dF2.doubleValue(), 0.0d);
                    if (j8jVar == null) {
                        ((p7o) zk60Var.d).d(remoteId, d4, d5);
                    } else {
                        j8j j8jVar2 = j8jVar;
                        rj00Var.a(j8jVar.a, j8jVar.b, d6);
                        try {
                            ect ectVar = gct.c;
                            try {
                                j8j j8jVar3 = new j8j(d4, d5, d6);
                                d4 = d4;
                                d5 = d5;
                                double dJ = rj00Var.j(j8jVar3);
                                tfj.i(ofyVar3.a(), "DetectUserOnTrailUseCase", "New distance on trail: " + ("MapRemoteId(id=" + remoteId + ")") + " - " + dJ + " m", null, 12);
                                fctVar = Double.valueOf(dJ);
                            } catch (Throwable th) {
                                th = th;
                                d4 = d4;
                                d5 = d5;
                                ect ectVar2 = gct.c;
                                fctVar = new fct(th);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        if (fctVar instanceof fct) {
                            fctVar = null;
                        }
                        Double d7 = (Double) fctVar;
                        double dDoubleValue = d7 != null ? d7.doubleValue() : 0.0d;
                        try {
                            fctVar2 = Double.valueOf(rj00Var.j(j8jVar2));
                        } catch (Throwable th3) {
                            ect ectVar3 = gct.c;
                            fctVar2 = new fct(th3);
                        }
                        if (fctVar2 instanceof fct) {
                            fctVar2 = null;
                        }
                        Double d8 = (Double) fctVar2;
                        double dDoubleValue2 = d8 != null ? d8.doubleValue() : 0.0d;
                        ((p7o) r7.d).d(remoteId, d4, d5);
                        Double dF3 = b.f((String) ozqVar2.a(new s7o(remoteId), "", kzq.Apply));
                        double dDoubleValue3 = dF3 != null ? dF3.doubleValue() : 0.0d;
                        double dAbs = Math.abs(dDoubleValue - dDoubleValue2);
                        tfj.i(ofyVar3.a(), "DetectUserOnTrailUseCase", "new Abs distance on trail:" + dAbs, null, 12);
                        double d9 = dDoubleValue3 + dAbs;
                        tfj.i(ofyVar3.a(), "DetectUserOnTrailUseCase", "Total computed abs distance on trail: " + d9, null, 12);
                        ozqVar2.f(new s7o(remoteId), String.valueOf(d9), kzq.Apply);
                        n3lVar = d9 > 50.0d ? new n3l(d9) : null;
                        set = null;
                    }
                } else {
                    tfj.i(ofyVar3.a(), "DetectUserOnTrailUseCase", "user not on trail", null, 12);
                    ozq ozqVar3 = p7oVar.a;
                    ozqVar3.d(new t7o(remoteId));
                    ozqVar3.d(new u7o(remoteId));
                    ozqVar3.d(new s7o(remoteId));
                }
                set = null;
            }
            if (n3lVar == null) {
                tfj.i(ofyVar.a(), "NavigationDetectedIamUseCase", "detection: no on-trail progress over threshold", set, 12);
                return null;
            }
            if (b40Var != null) {
                Long l2 = new Long(b40Var.getTrailId());
                if (l2.longValue() > 0) {
                    l = l2;
                } else {
                    l = null;
                }
            } else {
                l = null;
            }
            tfj.i(ofyVar.a(), "NavigationDetectedIamUseCase", "detection fired: distance=" + n3l.k(n3lVar.a) + " resolvedTrailId=" + l, null, 12);
            if (!z2 || l == null) {
                obj = null;
                tfj.i(ofyVar.a(), "NavigationDetectedIamUseCase", "enqueue skipped: mtacFlag=" + z2 + " trailId=" + l + " (needs >0)", null, 12);
                z3 = z;
            } else {
                long jLongValue = l.longValue();
                double d10 = n3lVar.a;
                zplVar2.h = z;
                zplVar2.k = 1;
                if (b(jLongValue, d10, b40Var, zplVar2) == obj3) {
                    return obj3;
                }
                z3 = z;
            }
            return z3 ? vpl.a : obj;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z3 = zplVar2.h;
        hzg.W(obj2);
        obj = null;
        if (z3) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(vie vieVar, Set set, yk6 yk6Var) {
        aql aqlVar;
        if (yk6Var instanceof aql) {
            aqlVar = (aql) yk6Var;
            int i = aqlVar.j;
            if ((i & Level.ALL_INT) != 0) {
                aqlVar.j = i - Level.ALL_INT;
            } else {
                aqlVar = new aql(this, yk6Var);
            }
        } else {
            aqlVar = new aql(this, yk6Var);
        }
        Object objG = aqlVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = aqlVar.j;
        if (i2 == 0) {
            hzg.W(objG);
            aqlVar.j = 1;
            objG = g(vieVar, set, aqlVar);
            if (objG == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objG);
        }
        lam lamVar = (lam) objG;
        tfj.i(this.e.a(), "NavigationDetectedIamUseCase", "mtac present decision: trailId=" + (lamVar != null ? new Long(lamVar.a) : null), null, 12);
        if (lamVar == null) {
            return null;
        }
        long j = lamVar.a;
        ((duy) this.d).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        p7o p7oVar = this.b;
        ozq ozqVar = p7oVar.a;
        v7o v7oVar = v7o.d;
        Map mapI = sjk.i(p7oVar.b(), new Pair(Long.valueOf(j), Long.valueOf(jCurrentTimeMillis)));
        t8h t8hVar = u8h.d;
        kzq kzqVar = kzq.Apply;
        try {
            t8hVar.getClass();
            ojj ojjVar = ojj.a;
            ozqVar.f(v7oVar, t8hVar.c(new ydi(ojjVar, ojjVar), mapI), kzqVar);
        } catch (Exception unused) {
        }
        List listA = p7oVar.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listA) {
            if (((lam) obj2).a != j) {
                arrayList.add(obj2);
            }
        }
        p7oVar.c(arrayList);
        return new upl(j, lamVar.b);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object e(b40 b40Var, rj00 rj00Var, vie vieVar, Set set, boolean z, boolean z2, yk6 yk6Var) {
        bql bqlVar;
        vie vieVar2;
        Set set2;
        boolean z3;
        boolean z4;
        wpl wplVar;
        Object objD;
        if (yk6Var instanceof bql) {
            bqlVar = (bql) yk6Var;
            int i = bqlVar.n;
            if ((i & Level.ALL_INT) != 0) {
                bqlVar.n = i - Level.ALL_INT;
            } else {
                bqlVar = new bql(this, yk6Var);
            }
        } else {
            bqlVar = new bql(this, yk6Var);
        }
        bql bqlVar2 = bqlVar;
        Object objC = bqlVar2.l;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = bqlVar2.n;
        if (i2 == 0) {
            hzg.W(objC);
            tfj tfjVarA = this.e.a();
            Long l = b40Var != null ? new Long(b40Var.getRemoteId()) : null;
            Long l2 = b40Var != null ? new Long(b40Var.getTrailId()) : null;
            boolean z5 = rj00Var != null;
            int size = set.size();
            int size2 = this.b.a().size();
            StringBuilder sbD = phd.d("evaluate: mapRemoteId=", l, " trailId=", l2, " hasSession=");
            cy3.r(" canShowStartNav=", " mtacFlag=", sbD, z5, z);
            sbD.append(z2);
            sbD.append(" eligible=");
            sbD.append(size);
            sbD.append(" queued=");
            sbD.append(size2);
            tfj.i(tfjVarA, "NavigationDetectedIamUseCase", sbD.toString(), null, 12);
            if (z || z2) {
                bqlVar2.h = vieVar;
                bqlVar2.i = set;
                bqlVar2.j = z;
                bqlVar2.k = z2;
                bqlVar2.n = 1;
                objC = c(b40Var, rj00Var, vieVar, z, z2, bqlVar2);
                if (objC != obj) {
                    vieVar2 = vieVar;
                    set2 = set;
                    z3 = z;
                    z4 = z2;
                }
            } else {
                z3 = z;
                z4 = z2;
                wplVar = null;
                vieVar2 = vieVar;
                set2 = set;
                if (wplVar == null) {
                    return wplVar;
                }
                if (z4) {
                    return null;
                }
                bqlVar2.h = null;
                bqlVar2.i = null;
                bqlVar2.j = z3;
                bqlVar2.k = z4;
                bqlVar2.n = 2;
                objD = d(vieVar2, set2, bqlVar2);
                if (objD != obj) {
                    return objD;
                }
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Set set3 = bqlVar2.i;
            hzg.W(objC);
            return objC;
        }
        z4 = bqlVar2.k;
        z3 = bqlVar2.j;
        set2 = bqlVar2.i;
        vieVar2 = bqlVar2.h;
        hzg.W(objC);
        wplVar = (wpl) objC;
        if (wplVar == null) {
            return wplVar;
        }
        if (z4) {
            return null;
        }
        bqlVar2.h = null;
        bqlVar2.i = null;
        bqlVar2.j = z3;
        bqlVar2.k = z4;
        bqlVar2.n = 2;
        objD = d(vieVar2, set2, bqlVar2);
        if (objD != obj) {
            return obj;
        }
        return objD;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(long j, yk6 yk6Var) {
        cql cqlVar;
        if (yk6Var instanceof cql) {
            cqlVar = (cql) yk6Var;
            int i = cqlVar.k;
            if ((i & Level.ALL_INT) != 0) {
                cqlVar.k = i - Level.ALL_INT;
            } else {
                cqlVar = new cql(this, yk6Var);
            }
        } else {
            cqlVar = new cql(this, yk6Var);
        }
        Object objG = cqlVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = cqlVar.k;
        boolean z = true;
        if (i2 == 0) {
            hzg.W(objG);
            cqlVar.h = j;
            cqlVar.k = 1;
            objG = this.c.g(j, cqlVar);
            if (objG == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = cqlVar.h;
            hzg.W(objG);
        }
        if (!((Boolean) objG).booleanValue()) {
            Long l = (Long) this.b.b().get(new Long(j));
            if (l == null) {
                z = false;
            } else {
                ((duy) this.d).getClass();
                if (System.currentTimeMillis() - l.longValue() >= f) {
                    z = false;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0063  */
    /* JADX WARN: Code duplicated, block: B:20:0x008e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x008f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0106 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x008f -> B:12:0x003d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object g(defpackage.vie r27, java.util.Set r28, defpackage.yk6 r29) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eql.g(vie, java.util.Set, yk6):java.lang.Object");
    }
}
