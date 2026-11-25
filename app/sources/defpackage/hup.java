package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hup implements cj10 {
    public final cj10 a;
    public final ov9 b;
    public final j1e c;

    public hup(io3 io3Var, ov9 ov9Var, j1e j1eVar) {
        io3Var.getClass();
        j1eVar.getClass();
        this.a = io3Var;
        this.b = ov9Var;
        this.c = j1eVar;
    }

    @Override // defpackage.cj10
    public final Object a(sp10 sp10Var, y20 y20Var, v9l v9lVar) {
        return this.a.a(sp10Var, y20Var, v9lVar);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:52:0x0106  */
    /* JADX WARN: Code duplicated, block: B:53:0x012c  */
    /* JADX WARN: Code duplicated, block: B:56:0x014e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0157  */
    /* JADX WARN: Code duplicated, block: B:59:0x015b  */
    /* JADX WARN: Code duplicated, block: B:62:0x016f  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // defpackage.cj10
    public final Object b(List list, y20 y20Var, yk6 yk6Var) {
        gup gupVar;
        y20 y20Var2;
        Object objY;
        List list2;
        int i;
        y20 y20Var3;
        tp10 tp10Var;
        Iterator<E> it;
        Object next;
        vm10 vm10Var;
        sm10 sm10Var;
        Object objD;
        u20 u20Var;
        m10 m10Var;
        if (yk6Var instanceof gup) {
            gupVar = (gup) yk6Var;
            int i2 = gupVar.m;
            if ((i2 & Level.ALL_INT) != 0) {
                gupVar.m = i2 - Level.ALL_INT;
            } else {
                gupVar = new gup(this, yk6Var);
            }
        } else {
            gupVar = new gup(this, yk6Var);
        }
        Object obj = gupVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = gupVar.m;
        if (i3 == 0) {
            hzg.W(obj);
            gupVar.h = list;
            y20Var2 = y20Var;
            gupVar.i = y20Var2;
            gupVar.m = 1;
            objY = ov9.y(this.b, 0L, gupVar, 3);
            if (objY != vo6Var) {
                list2 = list;
            }
            return vo6Var;
        }
        if (i3 == 1) {
            y20 y20Var4 = gupVar.i;
            list2 = gupVar.h;
            hzg.W(obj);
            objY = ((gct) obj).b;
            y20Var2 = y20Var4;
        } else {
            if (i3 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = gupVar.j;
            y20Var3 = gupVar.i;
            List list3 = gupVar.h;
            hzg.W(obj);
        }
        tp10Var = (tp10) obj;
        if (!(tp10Var instanceof sp10)) {
            return tp10Var;
        }
        sp10 sp10Var = (sp10) tp10Var;
        it = sp10Var.i().iterator();
        do {
            if (it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((xm10) next) instanceof vm10));
        next.getClass();
        vm10Var = (vm10) next;
        if (y20Var3 instanceof u20) {
            y20.Companion.getClass();
            u20Var = (u20) y20Var3;
            m10Var = u20Var.b;
            if (Intrinsics.f(b20.c(u20Var.a), lnx.INSTANCE)) {
                sxn sxnVar = new sxn(1, this.c, j1e.class, "invoke", "invoke(Lcom/alltrails/infra/purchases/domain/subscription/AllTrailsSubscription$TrialOffer;)Lcom/alltrails/denali/core/resourceful/TextUnresolved;", 0, (byte) 25);
                y20Var3.getClass();
                sm10Var = new sm10(qri.M(y20Var3, sxnVar));
            } else if (i == 0) {
                sm10Var = new sm10(qri.M(y20Var3, new sxn(1, this.c, j1e.class, "invoke", "invoke(Lcom/alltrails/infra/purchases/domain/subscription/AllTrailsSubscription$TrialOffer;)Lcom/alltrails/denali/core/resourceful/TextUnresolved;", 0, (byte) 24)));
            } else {
                sm10Var = new sm10(new voy(R.string.mod_upsell_default_pricing_standard_offer_with_credit, new apy(m10Var.b.c), new apy(mri.H(m10Var))));
            }
        } else {
            sxn sxnVar2 = new sxn(1, this.c, j1e.class, "invoke", "invoke(Lcom/alltrails/infra/purchases/domain/subscription/AllTrailsSubscription$TrialOffer;)Lcom/alltrails/denali/core/resourceful/TextUnresolved;", 0, (byte) 25);
            y20Var3.getClass();
            sm10Var = new sm10(qri.M(y20Var3, sxnVar2));
        }
        if (vm10Var instanceof qm10) {
            objD = qm10.d((qm10) vm10Var, null, sm10Var, 11);
        } else {
            if (vm10Var instanceof um10) {
                k530.a();
                return null;
            }
            objD = um10.d((um10) vm10Var, null, sm10Var, 59);
        }
        return s2j.a0(sp10Var, new egn(objD, (byte) 16));
        ect ectVar = gct.c;
        if (objY instanceof fct) {
            objY = null;
        }
        z820 z820Var = objY instanceof z820 ? (z820) objY : null;
        int i4 = (z820Var == null || Intrinsics.f(z820Var.a.c, pkx.INSTANCE)) ? 0 : 1;
        gupVar.h = null;
        gupVar.i = y20Var2;
        gupVar.j = i4;
        gupVar.m = 2;
        Object objB = this.a.b(list2, y20Var2, gupVar);
        if (objB != vo6Var) {
            i = i4;
            y20Var3 = y20Var2;
            obj = objB;
            tp10Var = (tp10) obj;
            if (!(tp10Var instanceof sp10)) {
                return tp10Var;
            }
            sp10 sp10Var2 = (sp10) tp10Var;
            it = sp10Var2.i().iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((xm10) next) instanceof vm10));
            next.getClass();
            vm10Var = (vm10) next;
            if (y20Var3 instanceof u20) {
                y20.Companion.getClass();
                u20Var = (u20) y20Var3;
                m10Var = u20Var.b;
                if (Intrinsics.f(b20.c(u20Var.a), lnx.INSTANCE)) {
                    sxn sxnVar3 = new sxn(1, this.c, j1e.class, "invoke", "invoke(Lcom/alltrails/infra/purchases/domain/subscription/AllTrailsSubscription$TrialOffer;)Lcom/alltrails/denali/core/resourceful/TextUnresolved;", 0, (byte) 25);
                    y20Var3.getClass();
                    sm10Var = new sm10(qri.M(y20Var3, sxnVar3));
                } else if (i == 0) {
                    sm10Var = new sm10(qri.M(y20Var3, new sxn(1, this.c, j1e.class, "invoke", "invoke(Lcom/alltrails/infra/purchases/domain/subscription/AllTrailsSubscription$TrialOffer;)Lcom/alltrails/denali/core/resourceful/TextUnresolved;", 0, (byte) 24)));
                } else {
                    sm10Var = new sm10(new voy(R.string.mod_upsell_default_pricing_standard_offer_with_credit, new apy(m10Var.b.c), new apy(mri.H(m10Var))));
                }
            } else {
                sxn sxnVar4 = new sxn(1, this.c, j1e.class, "invoke", "invoke(Lcom/alltrails/infra/purchases/domain/subscription/AllTrailsSubscription$TrialOffer;)Lcom/alltrails/denali/core/resourceful/TextUnresolved;", 0, (byte) 25);
                y20Var3.getClass();
                sm10Var = new sm10(qri.M(y20Var3, sxnVar4));
            }
            if (vm10Var instanceof qm10) {
                objD = qm10.d((qm10) vm10Var, null, sm10Var, 11);
            } else {
                if (vm10Var instanceof um10) {
                    k530.a();
                    return null;
                }
                objD = um10.d((um10) vm10Var, null, sm10Var, 59);
            }
            return s2j.a0(sp10Var2, new egn(objD, (byte) 16));
        }
        return vo6Var;
    }
}
