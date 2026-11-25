package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class q9t {
    public final xmx a;
    public final ov9 b;
    public final ioe c;

    public q9t(xmx xmxVar, ov9 ov9Var, ioe ioeVar) {
        xmxVar.getClass();
        ioeVar.getClass();
        this.a = xmxVar;
        this.b = ov9Var;
        this.c = ioeVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        n9t n9tVar;
        Object objY;
        if (yk6Var instanceof n9t) {
            n9tVar = (n9t) yk6Var;
            int i = n9tVar.j;
            if ((i & Level.ALL_INT) != 0) {
                n9tVar.j = i - Level.ALL_INT;
            } else {
                n9tVar = new n9t(this, yk6Var);
            }
        } else {
            n9tVar = new n9t(this, yk6Var);
        }
        Object obj = n9tVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = n9tVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            n9tVar.j = 1;
            objY = ov9.y(this.b, 0L, n9tVar, 3);
            if (objY == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objY = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        if (objY instanceof fct) {
            objY = null;
        }
        z820 z820Var = objY instanceof z820 ? (z820) objY : null;
        if (z820Var != null) {
            return z820Var.a;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0079  */
    /* JADX WARN: Code duplicated, block: B:36:0x007f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0082  */
    /* JADX WARN: Code duplicated, block: B:40:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0090  */
    /* JADX WARN: Code duplicated, block: B:42:0x0092  */
    /* JADX WARN: Code duplicated, block: B:44:0x0096  */
    /* JADX WARN: Code duplicated, block: B:47:0x009b  */
    /* JADX WARN: Code duplicated, block: B:50:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(j2t j2tVar, yk6 yk6Var) {
        o9t o9tVar;
        j2t j2tVar2;
        rkx rkxVar;
        int i;
        String str;
        Object objC;
        rkx rkxVar2;
        e20 e20Var;
        if (yk6Var instanceof o9t) {
            o9tVar = (o9t) yk6Var;
            int i2 = o9tVar.m;
            if ((i2 & Level.ALL_INT) != 0) {
                o9tVar.m = i2 - Level.ALL_INT;
            } else {
                o9tVar = new o9t(this, yk6Var);
            }
        } else {
            o9tVar = new o9t(this, yk6Var);
        }
        Object objD = o9tVar.k;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i3 = o9tVar.m;
        if (i3 == 0) {
            hzg.W(objD);
            f2t f2tVar = j2tVar.b;
            o9tVar.h = j2tVar;
            o9tVar.m = 1;
            objD = this.a.d(f2tVar, true, o9tVar);
            if (objD != obj) {
            }
            return obj;
        }
        if (i3 == 1) {
            j2tVar = o9tVar.h;
            hzg.W(objD);
        } else {
            if (i3 == 2) {
                j2tVar2 = o9tVar.i;
                hzg.W(objD);
                rkxVar = (rkx) objD;
                if (rkxVar != null) {
                    if (rkxVar.h == smx.IOS) {
                        rkxVar = null;
                    }
                    if (rkxVar != null) {
                        i = m9t.a[j2tVar2.a.ordinal()];
                        if (i != 1) {
                            str = "retention-in-app-30";
                        } else {
                            if (i == 2) {
                                k530.a();
                                return null;
                            }
                            str = null;
                        }
                        if (str != null) {
                            o9tVar.h = null;
                            o9tVar.i = j2tVar2;
                            o9tVar.j = rkxVar;
                            o9tVar.m = 3;
                            objC = c(rkxVar, str, o9tVar);
                            if (objC != obj) {
                                rkx rkxVar3 = rkxVar;
                                objD = objC;
                                rkxVar2 = rkxVar3;
                            }
                            return obj;
                        }
                    }
                }
                return null;
            }
            if (i3 != 3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rkxVar2 = o9tVar.j;
            j2tVar2 = o9tVar.i;
            hzg.W(objD);
        }
        e20Var = (e20) objD;
        if (e20Var != null) {
            return new g7b(rkxVar2, e20Var, j2tVar2);
        }
        return null;
        j2t j2tVar3 = (j2t) objD;
        if (j2tVar3 != null) {
            if (j2tVar3.a != j2tVar.a) {
                j2tVar3 = null;
            }
            if (j2tVar3 != null) {
                o9tVar.h = null;
                o9tVar.i = j2tVar3;
                o9tVar.m = 2;
                Object objA = a(o9tVar);
                if (objA != obj) {
                    j2t j2tVar4 = j2tVar3;
                    objD = objA;
                    j2tVar2 = j2tVar4;
                    rkxVar = (rkx) objD;
                    if (rkxVar != null) {
                        if (rkxVar.h == smx.IOS) {
                            rkxVar = null;
                        }
                        if (rkxVar != null) {
                            i = m9t.a[j2tVar2.a.ordinal()];
                            if (i != 1) {
                                str = "retention-in-app-30";
                            } else {
                                if (i == 2) {
                                    k530.a();
                                    return null;
                                }
                                str = null;
                            }
                            if (str != null) {
                                o9tVar.h = null;
                                o9tVar.i = j2tVar2;
                                o9tVar.j = rkxVar;
                                o9tVar.m = 3;
                                objC = c(rkxVar, str, o9tVar);
                                if (objC != obj) {
                                    rkx rkxVar4 = rkxVar;
                                    objD = objC;
                                    rkxVar2 = rkxVar4;
                                    e20Var = (e20) objD;
                                    if (e20Var != null) {
                                        return new g7b(rkxVar2, e20Var, j2tVar2);
                                    }
                                }
                            }
                        }
                    }
                }
                return obj;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(rkx rkxVar, String str, yk6 yk6Var) {
        p9t p9tVar;
        Object objB;
        if (yk6Var instanceof p9t) {
            p9tVar = (p9t) yk6Var;
            int i = p9tVar.j;
            if ((i & Level.ALL_INT) != 0) {
                p9tVar.j = i - Level.ALL_INT;
            } else {
                p9tVar = new p9t(this, yk6Var);
            }
        } else {
            p9tVar = new p9t(this, yk6Var);
        }
        Object obj = p9tVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = p9tVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            String strA = rkxVar.e;
            if (rkxVar.h != smx.Android) {
                strA = null;
            }
            if (strA == null) {
                nnx nnxVar = rkxVar.b;
                if (Intrinsics.f(nnxVar, mnx.INSTANCE)) {
                    strA = this.c.a(false);
                } else {
                    if (!Intrinsics.f(nnxVar, lnx.INSTANCE)) {
                        k530.a();
                        return null;
                    }
                    strA = "com.qazaqtour.peak.int";
                }
            }
            y2r.Companion.getClass();
            r2r r2rVarA = o2r.a(strA, str, null);
            p9tVar.j = 1;
            objB = this.a.b(r2rVarA, p9tVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objB = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        if (objB instanceof fct) {
            objB = null;
        }
        if (objB instanceof e20) {
            return (e20) objB;
        }
        return null;
    }
}
