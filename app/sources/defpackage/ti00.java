package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.util.network.NetworkDisconnectedException;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ti00 {
    public final ofy a;
    public final m45 b;
    public final k3l c;
    public final gw7 d;
    public final Set e;

    public ti00(ofy ofyVar, m45 m45Var, k3l k3lVar, gw7 gw7Var) {
        ofyVar.getClass();
        this.a = ofyVar;
        this.b = m45Var;
        this.c = k3lVar;
        this.d = gw7Var;
        this.e = w52.a0(new nfy[]{s2l.u, w2l.t, gjk.s});
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0133 A[Catch: all -> 0x016b, TRY_LEAVE, TryCatch #5 {all -> 0x016b, blocks: (B:53:0x012d, B:55:0x0133, B:65:0x016e, B:67:0x0172, B:68:0x0175, B:49:0x00f6), top: B:84:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0164  */
    /* JADX WARN: Code duplicated, block: B:65:0x016e A[Catch: all -> 0x016b, TRY_ENTER, TryCatch #5 {all -> 0x016b, blocks: (B:53:0x012d, B:55:0x0133, B:65:0x016e, B:67:0x0172, B:68:0x0175, B:49:0x00f6), top: B:84:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0172 A[Catch: all -> 0x016b, TryCatch #5 {all -> 0x016b, blocks: (B:53:0x012d, B:55:0x0133, B:65:0x016e, B:67:0x0172, B:68:0x0175, B:49:0x00f6), top: B:84:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0175 A[Catch: all -> 0x016b, TRY_LEAVE, TryCatch #5 {all -> 0x016b, blocks: (B:53:0x012d, B:55:0x0133, B:65:0x016e, B:67:0x0172, B:68:0x0175, B:49:0x00f6), top: B:84:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [lvw] */
    /* JADX WARN: Type inference failed for: r0v2, types: [k3l] */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r1v0, types: [lvw] */
    /* JADX WARN: Type inference failed for: r1v1, types: [lvw] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [lvw] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v4, types: [lvw] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [lvw] */
    /* JADX WARN: Type inference failed for: r1v9, types: [lvw] */
    /* JADX WARN: Type inference failed for: r2v0, types: [gi00] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v4, types: [lvw] */
    /* JADX WARN: Type inference failed for: r3v6, types: [lvw] */
    /* JADX WARN: Type inference failed for: r3v7, types: [lvw] */
    /* JADX WARN: Type inference failed for: r3v9, types: [lvw] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [m45] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object a(laz lazVar, gi00 gi00Var, yk6 yk6Var) throws Throwable {
        qi00 qi00Var;
        ?? lvwVar;
        Object obj;
        ?? r0;
        lvw lvwVar2;
        String str;
        Object objH;
        String str2;
        ?? r3;
        ?? r2;
        ?? r1;
        Throwable thB;
        Object rkzVar;
        Object objH2;
        ?? r15;
        ?? r4;
        ?? r5;
        ?? r6 = lazVar;
        ?? r7 = gi00Var;
        if (yk6Var instanceof qi00) {
            qi00Var = (qi00) yk6Var;
            int i = qi00Var.o;
            if ((i & Level.ALL_INT) != 0) {
                qi00Var.o = i - Level.ALL_INT;
            } else {
                qi00Var = new qi00(this, yk6Var);
            }
        } else {
            qi00Var = new qi00(this, yk6Var);
        }
        Object obj2 = qi00Var.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = qi00Var.o;
        ?? r8 = this.b;
        if (i2 != 0) {
            if (i2 == 1) {
                lvw lvwVar3 = qi00Var.k;
                str = qi00Var.j;
                lvw lvwVar4 = qi00Var.i;
                try {
                    hzg.W(obj2);
                    objH = obj2;
                    lvwVar2 = lvwVar3;
                    r6 = lvwVar4;
                    try {
                        xkz xkzVar = (xkz) objH;
                        phd.l(str, str, r6.a.o(), r6.b, lvwVar2.c);
                        return xkzVar;
                    } catch (Throwable th) {
                        th = th;
                        phd.l(str, str, r6.a.o(), r6.b, lvwVar2.c);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    lvwVar2 = lvwVar3;
                    r6 = lvwVar4;
                    phd.l(str, str, r6.a.o(), r6.b, lvwVar2.c);
                    throw th;
                }
            }
            try {
                try {
                    if (i2 == 2) {
                        lvw lvwVar5 = qi00Var.l;
                        lvw lvwVar6 = qi00Var.k;
                        String str3 = qi00Var.j;
                        lvw lvwVar7 = qi00Var.i;
                        gi00 gi00Var2 = qi00Var.h;
                        hzg.W(obj2);
                        Object obj3 = ((gct) obj2).b;
                        r3 = lvwVar6;
                        r1 = lvwVar7;
                        obj = obj3;
                        str2 = str3;
                        r2 = gi00Var2;
                        r0 = lvwVar5;
                        thB = gct.b(obj);
                        if (thB == null) {
                            yh00 yh00Var = new yh00(((v30) obj).a, ((ai00) r2).e, ((ai00) r2).f, null, 24);
                            qi00Var.h = null;
                            qi00Var.i = r1;
                            qi00Var.j = str2;
                            qi00Var.k = r3;
                            qi00Var.l = null;
                            qi00Var.o = 3;
                            objH2 = r8.h(r0, yh00Var, qi00Var);
                            if (objH2 != vo6Var) {
                                r7 = str2;
                                r6 = r1;
                                lvwVar = r3;
                            }
                            return vo6Var;
                        }
                        if (thB instanceof NetworkDisconnectedException) {
                            rkzVar = skz.a;
                            r5 = r1;
                            r4 = r3;
                            r15 = str2;
                        } else {
                            rkzVar = new rkz(thB.getMessage());
                            r5 = r1;
                            r4 = r3;
                            r15 = str2;
                        }
                        phd.l(r15, r15, r5.a.o(), r5.b, r4.c);
                        return rkzVar;
                    }
                    if (i2 != 3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    lvw lvwVar8 = qi00Var.k;
                    String str4 = qi00Var.j;
                    lvw lvwVar9 = qi00Var.i;
                    hzg.W(obj2);
                    objH2 = obj2;
                    lvwVar = lvwVar8;
                    r6 = lvwVar9;
                    r7 = str4;
                    rkzVar = (xkz) objH2;
                    r15 = r7;
                    r5 = r6;
                    r4 = lvwVar;
                    phd.l(r15, r15, r5.a.o(), r5.b, r4.c);
                    return rkzVar;
                } catch (Throwable th3) {
                    th = th3;
                    phd.l(r7, r7, r6.a.o(), r6.b, lvwVar.c);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                lvwVar = r6;
                r6 = "Slug=";
                phd.l(r7, r7, r6.a.o(), r6.b, lvwVar.c);
                throw th;
            }
        }
        hzg.W(obj2);
        if (r7 != 0) {
            if (r7 instanceof yh00) {
                ofy ofyVar = r6.a;
                eaz eazVar = r6.b;
                ruw ruwVar = new ruw("fetchCoreByCanonical", r6.c);
                lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
                phd.r("fetchCoreByCanonical", r6.a.o(), eazVar, ruwVar);
                try {
                    qi00Var.h = null;
                    qi00Var.i = r6;
                    qi00Var.j = "fetchCoreByCanonical";
                    qi00Var.k = lvwVar2;
                    qi00Var.l = null;
                    qi00Var.o = 1;
                    objH = r8.h(lvwVar2, (yh00) r7, qi00Var);
                    if (objH != vo6Var) {
                        str = "fetchCoreByCanonical";
                        r6 = r6;
                        xkz xkzVar2 = (xkz) objH;
                        phd.l(str, str, r6.a.o(), r6.b, lvwVar2.c);
                        return xkzVar2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    str = "fetchCoreByCanonical";
                    phd.l(str, str, r6.a.o(), r6.b, lvwVar2.c);
                    throw th;
                }
            } else if (r7 instanceof ai00) {
                ofy ofyVar2 = r6.a;
                eaz eazVar2 = r6.b;
                String str5 = "fetchCoreBySlugViaCanonical";
                ruw ruwVar2 = new ruw("fetchCoreBySlugViaCanonical", r6.c);
                lvwVar = new lvw(ofyVar2, eazVar2, ruwVar2);
                phd.r("fetchCoreBySlugViaCanonical", r6.a.o(), eazVar2, ruwVar2);
                try {
                    tfj.b(lvwVar.d, "TrailRepositoryImpl", "Slug=".concat(eg4.V(((ai00) r7).d)), null, 12);
                    ?? r9 = this.c;
                    String str6 = ((ai00) r7).d;
                    kpc kpcVar = ((ai00) r7).f;
                    qi00Var.h = r7;
                    qi00Var.i = r6;
                    qi00Var.j = "fetchCoreBySlugViaCanonical";
                    qi00Var.k = lvwVar;
                    qi00Var.l = lvwVar;
                    qi00Var.o = 2;
                    Object objF = r9.F(lvwVar, str6, kpcVar, qi00Var);
                    if (objF != vo6Var) {
                        obj = objF;
                        r0 = lvwVar;
                        r1 = r6;
                        r2 = r7;
                        r3 = lvwVar;
                        str2 = str5;
                        thB = gct.b(obj);
                        if (thB == null) {
                            yh00 yh00Var2 = new yh00(((v30) obj).a, ((ai00) r2).e, ((ai00) r2).f, null, 24);
                            qi00Var.h = null;
                            qi00Var.i = r1;
                            qi00Var.j = str2;
                            qi00Var.k = r3;
                            qi00Var.l = null;
                            qi00Var.o = 3;
                            objH2 = r8.h(r0, yh00Var2, qi00Var);
                            if (objH2 != vo6Var) {
                                r7 = str2;
                                r6 = r1;
                                lvwVar = r3;
                                rkzVar = (xkz) objH2;
                                r15 = r7;
                                r5 = r6;
                                r4 = lvwVar;
                            }
                        } else if (thB instanceof NetworkDisconnectedException) {
                            rkzVar = skz.a;
                            r5 = r1;
                            r4 = r3;
                            r15 = str2;
                        } else {
                            rkzVar = new rkz(thB.getMessage());
                            r5 = r1;
                            r4 = r3;
                            r15 = str2;
                        }
                        phd.l(r15, r15, r5.a.o(), r5.b, r4.c);
                        return rkzVar;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    r7 = "fetchCoreBySlugViaCanonical";
                    phd.l(r7, r7, r6.a.o(), r6.b, lvwVar.c);
                    throw th;
                }
            }
            return vo6Var;
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object b(gi00 gi00Var, Continuation continuation) {
        pi00 pi00Var;
        ofy ofyVar;
        caz cazVar;
        laz lazVar;
        if (continuation instanceof pi00) {
            pi00Var = (pi00) continuation;
            int i = pi00Var.m;
            if ((i & Level.ALL_INT) != 0) {
                pi00Var.m = i - Level.ALL_INT;
            } else {
                pi00Var = new pi00(this, continuation);
            }
        } else {
            pi00Var = new pi00(this, continuation);
        }
        Object obj = pi00Var.k;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = pi00Var.m;
        if (i2 == 0) {
            hzg.W(obj);
            eaz.V0.getClass();
            Set set = this.e;
            set.getClass();
            caz cazVar2 = new caz("TrailRepository-fetchCore", set);
            ofy ofyVar2 = this.a;
            ofyVar2.f(cazVar2);
            try {
                laz lazVar2 = new laz(ofyVar2, cazVar2);
                tfj.b(lazVar2.d, "TrailRepositoryImpl", "Starting getTrail with Request=" + gi00Var, null, 12);
                pi00Var.h = ofyVar2;
                pi00Var.i = cazVar2;
                pi00Var.j = lazVar2;
                pi00Var.m = 1;
                Object objA = a(lazVar2, gi00Var, pi00Var);
                if (objA == obj2) {
                    return obj2;
                }
                ofyVar = ofyVar2;
                cazVar = cazVar2;
                obj = objA;
                lazVar = lazVar2;
            } catch (Exception e) {
                e = e;
                ofyVar = ofyVar2;
                cazVar = cazVar2;
                ofyVar.e(cazVar);
                throw e;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lazVar = pi00Var.j;
            cazVar = pi00Var.i;
            ofyVar = pi00Var.h;
            try {
                hzg.W(obj);
            } catch (Exception e2) {
                e = e2;
                ofyVar.e(cazVar);
                throw e;
            }
        }
        xkz xkzVar = (xkz) obj;
        lazVar.getClass();
        ofyVar.c(cazVar);
        if (xkzVar != null) {
            return xkzVar;
        }
        k530.f("No result was produced");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(laz lazVar, zh00 zh00Var, yk6 yk6Var) throws Throwable {
        si00 si00Var;
        String str;
        Throwable th;
        lvw lvwVar;
        if (yk6Var instanceof si00) {
            si00Var = (si00) yk6Var;
            int i = si00Var.m;
            if ((i & Level.ALL_INT) != 0) {
                si00Var.m = i - Level.ALL_INT;
            } else {
                si00Var = new si00(this, yk6Var);
            }
        } else {
            si00Var = new si00(this, yk6Var);
        }
        Object obj = si00Var.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = si00Var.m;
        if (i2 == 0) {
            hzg.W(obj);
            ofy ofyVar = lazVar.a;
            eaz eazVar = lazVar.b;
            str = "getTrailsByCanonicalIds";
            ruw ruwVar = new ruw("getTrailsByCanonicalIds", lazVar.c);
            lvw lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
            phd.r("getTrailsByCanonicalIds", lazVar.a.o(), eazVar, ruwVar);
            try {
                zh00Var.getClass();
                gw7 gw7Var = this.d;
                si00Var.h = lazVar;
                si00Var.i = "getTrailsByCanonicalIds";
                si00Var.j = lvwVar2;
                si00Var.m = 1;
                Object objF = gw7Var.f(zh00Var, si00Var);
                if (objF == vo6Var) {
                    return vo6Var;
                }
                obj = objF;
                lvwVar = lvwVar2;
                List list = (List) obj;
                phd.l(str, str, lazVar.a.o(), lazVar.b, lvwVar.c);
                return list;
            } catch (Throwable th2) {
                th = th2;
                lvwVar = lvwVar2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lvwVar = si00Var.j;
            String str2 = si00Var.i;
            laz lazVar2 = si00Var.h;
            try {
                hzg.W(obj);
                str = str2;
                lazVar = lazVar2;
                try {
                    List list2 = (List) obj;
                    phd.l(str, str, lazVar.a.o(), lazVar.b, lvwVar.c);
                    return list2;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                str = str2;
                lazVar = lazVar2;
            }
        }
        phd.l(str, str, lazVar.a.o(), lazVar.b, lvwVar.c);
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object d(zh00 zh00Var, yk6 yk6Var) {
        ri00 ri00Var;
        caz cazVar;
        ofy ofyVar;
        laz lazVar;
        if (yk6Var instanceof ri00) {
            ri00Var = (ri00) yk6Var;
            int i = ri00Var.m;
            if ((i & Level.ALL_INT) != 0) {
                ri00Var.m = i - Level.ALL_INT;
            } else {
                ri00Var = new ri00(this, yk6Var);
            }
        } else {
            ri00Var = new ri00(this, yk6Var);
        }
        Object obj = ri00Var.k;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = ri00Var.m;
        if (i2 == 0) {
            hzg.W(obj);
            daz dazVar = eaz.V0;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(e3o.t);
            linkedHashSet.add(evg.u);
            linkedHashSet.add(w2l.t);
            linkedHashSet.add(fb20.r);
            linkedHashSet.add(s2l.u);
            dazVar.getClass();
            caz cazVar2 = new caz("TrailRepository-getTrails", linkedHashSet);
            ofy ofyVar2 = this.a;
            ofyVar2.f(cazVar2);
            try {
                laz lazVar2 = new laz(ofyVar2, cazVar2);
                tfj.b(lazVar2.d, "TrailRepositoryImpl", "Starting getTrails with Request=" + zh00Var, null, 12);
                ri00Var.h = ofyVar2;
                ri00Var.i = cazVar2;
                ri00Var.j = lazVar2;
                ri00Var.m = 1;
                Object objC = c(lazVar2, zh00Var, ri00Var);
                if (objC == obj2) {
                    return obj2;
                }
                cazVar = cazVar2;
                ofyVar = ofyVar2;
                obj = objC;
                lazVar = lazVar2;
            } catch (Exception e) {
                e = e;
                cazVar = cazVar2;
                ofyVar = ofyVar2;
                ofyVar.e(cazVar);
                throw e;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lazVar = ri00Var.j;
            cazVar = ri00Var.i;
            ofyVar = ri00Var.h;
            try {
                hzg.W(obj);
            } catch (Exception e2) {
                e = e2;
                ofyVar.e(cazVar);
                throw e;
            }
        }
        List list = (List) obj;
        lazVar.getClass();
        ofyVar.c(cazVar);
        if (list != null) {
            return list;
        }
        k530.f("No result was produced");
        return null;
    }
}
