package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u1h {
    public final f3h a;
    public final s9 b;
    public final h64 c;
    public final dte d;
    public final r8f e;

    public u1h(f3h f3hVar, s9 s9Var, h64 h64Var, dte dteVar, r8f r8fVar) {
        f3hVar.getClass();
        s9Var.getClass();
        h64Var.getClass();
        dteVar.getClass();
        this.a = f3hVar;
        this.b = s9Var;
        this.c = h64Var;
        this.d = dteVar;
        this.e = r8fVar;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00af A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ed A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(UpsellTrigger.Behavioral behavioral, yk6 yk6Var) {
        s1h s1hVar;
        UpsellTrigger.Behavioral behavioral2;
        boolean z;
        boolean zBooleanValue;
        int i;
        q1h q1hVar;
        int i2;
        ws10 ws10Var;
        boolean z2;
        if (yk6Var instanceof s1h) {
            s1hVar = (s1h) yk6Var;
            int i3 = s1hVar.l;
            if ((i3 & Level.ALL_INT) != 0) {
                s1hVar.l = i3 - Level.ALL_INT;
            } else {
                s1hVar = new s1h(this, yk6Var);
            }
        } else {
            s1hVar = new s1h(this, yk6Var);
        }
        Object objA = s1hVar.j;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i4 = s1hVar.l;
        if (i4 == 0) {
            hzg.W(objA);
            s1hVar.h = behavioral;
            s1hVar.l = 1;
            h64 h64Var = this.c;
            objA = h64Var.a.isConnected() ? Boolean.TRUE : h64Var.a(behavioral, s1hVar);
            if (objA != obj) {
            }
            return obj;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                z = s1hVar.i;
                behavioral2 = s1hVar.h;
                hzg.W(objA);
                zBooleanValue = ((Boolean) objA).booleanValue();
                i = r1h.a[behavioral2.ordinal()];
                if (i != 2) {
                    q1hVar = q1h.OwnsPlus;
                } else {
                    q1hVar = q1h.OwnsPlus;
                }
                i2 = r1h.b[q1hVar.ordinal()];
                if (i2 != 1) {
                    s9 s9Var = this.b;
                    s9Var.getClass();
                    ws10Var = s9Var.a.k;
                    ws10Var.getClass();
                    if (ws10Var.s()) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                } else {
                    if (i2 == 2) {
                        k530.a();
                        return null;
                    }
                    z2 = this.d.c() instanceof e3r;
                }
                return Boolean.valueOf((z2 || !z || zBooleanValue) ? false : true);
            }
            if (i4 != 3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = s1hVar.i;
            behavioral2 = s1hVar.h;
            hzg.W(objA);
            zBooleanValue = ((Boolean) objA).booleanValue();
            i = r1h.a[behavioral2.ordinal()];
            if (i != 2 || i == 3) {
                q1hVar = q1h.OwnsPlus;
            } else {
                q1hVar = q1h.Free;
            }
            i2 = r1h.b[q1hVar.ordinal()];
            if (i2 != 1) {
                s9 s9Var2 = this.b;
                s9Var2.getClass();
                ws10Var = s9Var2.a.k;
                ws10Var.getClass();
                if (ws10Var.s() || !ws10Var.t()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } else {
                if (i2 == 2) {
                    k530.a();
                    return null;
                }
                z2 = this.d.c() instanceof e3r;
            }
            return Boolean.valueOf((z2 || !z || zBooleanValue) ? false : true);
        }
        behavioral = s1hVar.h;
        hzg.W(objA);
        boolean zBooleanValue2 = ((Boolean) objA).booleanValue();
        if (r1h.a[behavioral.ordinal()] == 1) {
            s1hVar.h = behavioral;
            s1hVar.i = zBooleanValue2;
            s1hVar.l = 2;
            Object objB = b(s1hVar);
            if (objB != obj) {
                behavioral2 = behavioral;
                z = zBooleanValue2;
                objA = objB;
                zBooleanValue = ((Boolean) objA).booleanValue();
                i = r1h.a[behavioral2.ordinal()];
                if (i != 2) {
                    q1hVar = q1h.OwnsPlus;
                } else {
                    q1hVar = q1h.OwnsPlus;
                }
                i2 = r1h.b[q1hVar.ordinal()];
                if (i2 != 1) {
                    s9 s9Var3 = this.b;
                    s9Var3.getClass();
                    ws10Var = s9Var3.a.k;
                    ws10Var.getClass();
                    if (ws10Var.s()) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                } else {
                    if (i2 == 2) {
                        k530.a();
                        return null;
                    }
                    z2 = this.d.c() instanceof e3r;
                }
                return Boolean.valueOf((z2 || !z || zBooleanValue) ? false : true);
            }
        } else {
            s1hVar.h = behavioral;
            s1hVar.i = zBooleanValue2;
            s1hVar.l = 3;
            Object objA2 = ((i3h) this.a).a(behavioral, s1hVar);
            if (objA2 != obj) {
                behavioral2 = behavioral;
                z = zBooleanValue2;
                objA = objA2;
                zBooleanValue = ((Boolean) objA).booleanValue();
                i = r1h.a[behavioral2.ordinal()];
                if (i != 2) {
                    q1hVar = q1h.OwnsPlus;
                } else {
                    q1hVar = q1h.OwnsPlus;
                }
                i2 = r1h.b[q1hVar.ordinal()];
                if (i2 != 1) {
                    s9 s9Var4 = this.b;
                    s9Var4.getClass();
                    ws10Var = s9Var4.a.k;
                    ws10Var.getClass();
                    if (ws10Var.s()) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                } else {
                    if (i2 == 2) {
                        k530.a();
                        return null;
                    }
                    z2 = this.d.c() instanceof e3r;
                }
                return Boolean.valueOf((z2 || !z || zBooleanValue) ? false : true);
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        t1h t1hVar;
        if (yk6Var instanceof t1h) {
            t1hVar = (t1h) yk6Var;
            int i = t1hVar.j;
            if ((i & Level.ALL_INT) != 0) {
                t1hVar.j = i - Level.ALL_INT;
            } else {
                t1hVar = new t1h(this, yk6Var);
            }
        } else {
            t1hVar = new t1h(this, yk6Var);
        }
        Object objF = t1hVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = t1hVar.j;
        if (i2 == 0) {
            hzg.W(objF);
            t1hVar.j = 1;
            objF = this.e.a.f(ghu.h, t1hVar);
            if (objF != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(objF);
                return objF;
            }
            if (i2 == 3) {
                hzg.W(objF);
                return objF;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objF);
        boolean z = ((hhu) objF) == hhu.TREATMENT;
        f3h f3hVar = this.a;
        if (z) {
            UpsellTrigger.Behavioral behavioral = UpsellTrigger.Behavioral.TrailAddedToSavedTDP;
            t1hVar.j = 2;
            Object objA = ((i3h) f3hVar).a(behavioral, t1hVar);
            if (objA != vo6Var) {
                return objA;
            }
        } else {
            UpsellTrigger.Behavioral behavioral2 = UpsellTrigger.Behavioral.TrailAddedToSaved;
            t1hVar.j = 3;
            Object objA2 = ((i3h) f3hVar).a(behavioral2, t1hVar);
            if (objA2 != vo6Var) {
                return objA2;
            }
        }
        return vo6Var;
    }
}
