package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.shared.tooltips.domain.Tooltip;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zk9 {
    public final hgc a;

    public zk9(j6b j6bVar, hgc hgcVar) {
        j6bVar.getClass();
        hgcVar.getClass();
        this.a = hgcVar;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Tooltip tooltip, yk6 yk6Var) {
        yk9 yk9Var;
        int i;
        boolean zBooleanValue;
        if (yk6Var instanceof yk9) {
            yk9Var = (yk9) yk6Var;
            int i2 = yk9Var.k;
            if ((i2 & Level.ALL_INT) != 0) {
                yk9Var.k = i2 - Level.ALL_INT;
            } else {
                yk9Var = new yk9(this, yk6Var);
            }
        } else {
            yk9Var = new yk9(this, yk6Var);
        }
        Object objB = yk9Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = yk9Var.k;
        ggc ggcVar = null;
        if (i3 == 0) {
            hzg.W(objB);
            if (tooltip != null && ((tooltip instanceof Tooltip.ForYou.ProfileMoved) || (tooltip instanceof Tooltip.Activity.ProfileMoved) || (tooltip instanceof Tooltip.Saved.ProfileMoved))) {
                ggcVar = ggc.ProfileMovedTooltip;
            }
            if (ggcVar != null) {
                yk9Var.h = 1;
                yk9Var.k = 2;
                objB = this.a.b(ggcVar, yk9Var);
                if (objB == vo6Var) {
                    return vo6Var;
                }
                i = 1;
            } else {
                i = 1;
                zBooleanValue = true;
            }
            return Boolean.valueOf(i == 0 && zBooleanValue);
        }
        if (i3 == 1) {
            hzg.W(objB);
            throw null;
        }
        if (i3 != 2) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = yk9Var.h;
        hzg.W(objB);
        zBooleanValue = ((Boolean) objB).booleanValue();
        return Boolean.valueOf(i == 0 && zBooleanValue);
    }
}
