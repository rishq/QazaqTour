package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.invalid.localmunity.service.privacy.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class w120 {
    public final o220 a;
    public final muj b;

    public w120(p120 p120Var, o220 o220Var) {
        p120Var.getClass();
        o220Var.getClass();
        this.a = o220Var;
        this.b = ((v78) p120Var).p;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(long j, long j2, long j3, yk6 yk6Var, x120 x120Var) {
        r120 r120Var;
        if (yk6Var instanceof r120) {
            r120Var = (r120) yk6Var;
            int i = r120Var.j;
            if ((i & Level.ALL_INT) != 0) {
                r120Var.j = i - Level.ALL_INT;
            } else {
                r120Var = new r120(this, yk6Var);
            }
        } else {
            r120Var = new r120(this, yk6Var);
        }
        r120 r120Var2 = r120Var;
        Object obj = r120Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = r120Var2.j;
        if (i2 == 0) {
            hzg.W(obj);
            r120Var2.j = 1;
            if (((p320) this.a).a(j2, j, j3, r120Var2, x120Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            Object obj2 = ((gct) obj).b;
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Serializable b(long j, long j2, yk6 yk6Var) {
        s120 s120Var;
        Object objF;
        if (yk6Var instanceof s120) {
            s120Var = (s120) yk6Var;
            int i = s120Var.j;
            if ((i & Level.ALL_INT) != 0) {
                s120Var.j = i - Level.ALL_INT;
            } else {
                s120Var = new s120(this, yk6Var);
            }
        } else {
            s120Var = new s120(this, yk6Var);
        }
        s120 s120Var2 = s120Var;
        Object obj = s120Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = s120Var2.j;
        if (i2 == 0) {
            hzg.W(obj);
            s120Var2.j = 1;
            objF = ((p320) this.a).f(j, j2, s120Var2);
            if (objF == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objF = ((gct) obj).b;
        }
        return gct.b(objF) == null ? qz4.G((List) objF, h020.class) : y9a.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(long j, yk6 yk6Var) {
        t120 t120Var;
        Object objH;
        if (yk6Var instanceof t120) {
            t120Var = (t120) yk6Var;
            int i = t120Var.j;
            if ((i & Level.ALL_INT) != 0) {
                t120Var.j = i - Level.ALL_INT;
            } else {
                t120Var = new t120(this, yk6Var);
            }
        } else {
            t120Var = new t120(this, yk6Var);
        }
        Object obj = t120Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = t120Var.j;
        if (i2 == 0) {
            hzg.W(obj);
            t120Var.j = 1;
            objH = ((p320) this.a).h(j, t120Var);
            if (objH == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objH = ((gct) obj).b;
        }
        if (gct.b(objH) == null) {
            return (j020) objH;
        }
        return null;
    }

    public final a d(long j, x120 x120Var) {
        a aVarB;
        int i = q120.a[x120Var.ordinal()];
        if (i == 1 || i == 2) {
            ekk ekkVarG = this.b.g(j);
            return (ekkVarG == null || (aVarB = l7r.b(ekkVarG.B)) == null) ? a.Companion.getPUBLIC() : aVarB;
        }
        if (i == 3) {
            return a.Companion.getPUBLIC();
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object e(long j, long j2, yk6 yk6Var) {
        u120 u120Var;
        Object objJ;
        if (yk6Var instanceof u120) {
            u120Var = (u120) yk6Var;
            int i = u120Var.j;
            if ((i & Level.ALL_INT) != 0) {
                u120Var.j = i - Level.ALL_INT;
            } else {
                u120Var = new u120(this, yk6Var);
            }
        } else {
            u120Var = new u120(this, yk6Var);
        }
        u120 u120Var2 = u120Var;
        Object obj = u120Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = u120Var2.j;
        if (i2 == 0) {
            hzg.W(obj);
            u120Var2.j = 1;
            objJ = ((p320) this.a).j(j, j2, u120Var2);
            if (objJ == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objJ = ((gct) obj).b;
        }
        if (gct.b(objJ) != null) {
            return jaa.b;
        }
        List list = (List) objJ;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(j220.a(((j020) it.next()).e()));
        }
        return CollectionsKt.Q0(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object f(long j, long j2, yk6 yk6Var) {
        v120 v120Var;
        if (yk6Var instanceof v120) {
            v120Var = (v120) yk6Var;
            int i = v120Var.j;
            if ((i & Level.ALL_INT) != 0) {
                v120Var.j = i - Level.ALL_INT;
            } else {
                v120Var = new v120(this, yk6Var);
            }
        } else {
            v120Var = new v120(this, yk6Var);
        }
        v120 v120Var2 = v120Var;
        Object obj = v120Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = v120Var2.j;
        if (i2 == 0) {
            hzg.W(obj);
            v120Var2.j = 1;
            if (((p320) this.a).o(j, j2, v120Var2) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            Object obj2 = ((gct) obj).b;
        }
        return Unit.a;
    }
}
