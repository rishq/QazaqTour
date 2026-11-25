package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yn10 {
    public final k98 a;
    public final tfj b;

    public yn10(k98 k98Var, tfj tfjVar) {
        k98Var.getClass();
        tfjVar.getClass();
        this.a = k98Var;
        this.b = tfjVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum a(yk6 yk6Var) {
        un10 un10Var;
        if (yk6Var instanceof un10) {
            un10Var = (un10) yk6Var;
            int i = un10Var.j;
            if ((i & Level.ALL_INT) != 0) {
                un10Var.j = i - Level.ALL_INT;
            } else {
                un10Var = new un10(this, yk6Var);
            }
        } else {
            un10Var = new un10(this, yk6Var);
        }
        Object objM = un10Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = un10Var.j;
        try {
            if (i2 == 0) {
                hzg.W(objM);
                ycd data = this.a.getData();
                un10Var.j = 1;
                objM = cn3.M(data, un10Var);
                if (objM == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objM);
            }
            Integer num = (Integer) ((ghl) objM).c(new d0r("is_back_online_low_resolution_map_key"));
            if (num == null) {
                return null;
            }
            int iIntValue = num.intValue();
            zx2.Companion.getClass();
            zx2 zx2Var = (zx2) zx2.c.get(Integer.valueOf(iIntValue));
            return zx2Var == null ? zx2.DoNotShow : zx2Var;
        } catch (Exception e) {
            tfj.k(this.b, "UpsellSessionTrackingRepository", "Error reading isBackOnlineSessionKey from Datastore", e, null, null, 24);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        vn10 vn10Var;
        if (yk6Var instanceof vn10) {
            vn10Var = (vn10) yk6Var;
            int i = vn10Var.j;
            if ((i & Level.ALL_INT) != 0) {
                vn10Var.j = i - Level.ALL_INT;
            } else {
                vn10Var = new vn10(this, yk6Var);
            }
        } else {
            vn10Var = new vn10(this, yk6Var);
        }
        Object objA = vn10Var.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = vn10Var.j;
        if (i2 == 0) {
            hzg.W(objA);
            vn10Var.j = 1;
            objA = a(vn10Var);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        zx2 zx2Var = (zx2) objA;
        if (zx2Var != null) {
            return Boolean.valueOf(zx2Var.isNextSession());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(yk6 yk6Var) {
        wn10 wn10Var;
        if (yk6Var instanceof wn10) {
            wn10Var = (wn10) yk6Var;
            int i = wn10Var.j;
            if ((i & Level.ALL_INT) != 0) {
                wn10Var.j = i - Level.ALL_INT;
            } else {
                wn10Var = new wn10(this, yk6Var);
            }
        } else {
            wn10Var = new wn10(this, yk6Var);
        }
        Object objA = wn10Var.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = wn10Var.j;
        if (i2 == 0) {
            hzg.W(objA);
            wn10Var.j = 1;
            objA = a(wn10Var);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        zx2 zx2Var = (zx2) objA;
        if (zx2Var != null) {
            return Boolean.valueOf(zx2Var.isThisSession());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(yk6 yk6Var) {
        xn10 xn10Var;
        if (yk6Var instanceof xn10) {
            xn10Var = (xn10) yk6Var;
            int i = xn10Var.j;
            if ((i & Level.ALL_INT) != 0) {
                xn10Var.j = i - Level.ALL_INT;
            } else {
                xn10Var = new xn10(this, yk6Var);
            }
        } else {
            xn10Var = new xn10(this, yk6Var);
        }
        Object objM = xn10Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xn10Var.j;
        try {
            if (i2 == 0) {
                hzg.W(objM);
                ycd data = this.a.getData();
                xn10Var.j = 1;
                objM = cn3.M(data, xn10Var);
                if (objM == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objM);
            }
            return (Boolean) ((ghl) objM).c(new d0r("is_first_app_session_key"));
        } catch (Exception e) {
            tfj.k(this.b, "UpsellSessionTrackingRepository", "Error reading isFirstAppSession from Datastore", e, null, null, 24);
            return null;
        }
    }

    public final Object e(int i, yk6 yk6Var) {
        Object objL = p9q.L(this.a, new d0r("is_back_online_low_resolution_map_key"), new Integer(i), new tn10(this, (byte) 0), yk6Var);
        return objL == vo6.COROUTINE_SUSPENDED ? objL : Unit.a;
    }
}
