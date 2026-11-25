package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.shared.tooltips.domain.Tooltip;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ok9 {
    public static final /* synthetic */ dgh[] f = {new khl(ok9.class, "lastCooldownStartForPlusUser", "getLastCooldownStartForPlusUser()J", 0)};
    public static final np g;
    public final s9 a;
    public final y1h b;
    public final ly6 c;
    public final vu d;
    public final v0s e;

    static {
        vu9 vu9Var = wu9.c;
        wu9.f(bb20.G0(48, cv9.HOURS));
        g = new np((byte) 10);
    }

    public ok9(ozq ozqVar, s9 s9Var, y1h y1hVar, g4y g4yVar, ly6 ly6Var, vu vuVar) {
        ozqVar.getClass();
        s9Var.getClass();
        g4yVar.getClass();
        this.a = s9Var;
        this.b = y1hVar;
        this.c = ly6Var;
        this.d = vuVar;
        this.e = ozqVar.c(g, 0L, kzq.Apply);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(Tooltip tooltip, yk6 yk6Var) {
        nk9 nk9Var;
        boolean zBooleanValue;
        boolean z;
        Object objD;
        if (yk6Var instanceof nk9) {
            nk9Var = (nk9) yk6Var;
            int i = nk9Var.l;
            if ((i & Level.ALL_INT) != 0) {
                nk9Var.l = i - Level.ALL_INT;
            } else {
                nk9Var = new nk9(this, yk6Var);
            }
        } else {
            nk9Var = new nk9(this, yk6Var);
        }
        nk9 nk9Var2 = nk9Var;
        Object obj = nk9Var2.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = nk9Var2.l;
        boolean zB = false;
        if (i2 == 0) {
            hzg.W(obj);
            y1h y1hVar = this.b;
            try {
                zBooleanValue = ((Boolean) new ojd(y1hVar, (byte) 26).invoke(y1hVar.a.a.k)).booleanValue();
            } catch (Exception e) {
                tfj.k(y1hVar.c.a(), "IsUserNewForTooltips", "Error determining if user is new", e, null, null, 24);
                zBooleanValue = false;
            }
            ws10 ws10Var = this.a.a.k;
            ws10Var.getClass();
            onx onxVar = ws10Var.i().a;
            if (zBooleanValue) {
                z = tooltip.getVisibility().a;
            } else {
                onx.Companion.getClass();
                onxVar.getClass();
                if (onxVar instanceof jnx) {
                    z = tooltip.getVisibility().b;
                } else if (!onxVar.equals(mnx.INSTANCE)) {
                    z = onxVar.equals(lnx.INSTANCE) ? tooltip.getVisibility().d : true;
                } else if (tooltip.getVisibility().c) {
                    tooltip.getVisibility().getClass();
                } else {
                    z = false;
                }
            }
            nk9Var2.h = tooltip;
            nk9Var2.i = z;
            nk9Var2.l = 1;
            objD = vu.d(this.d, 5000L, nk9Var2);
            if (objD == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z2 = nk9Var2.i;
            Tooltip tooltip2 = nk9Var2.h;
            hzg.W(obj);
            z = z2;
            tooltip = tooltip2;
            objD = obj;
        }
        bb9 bb9Var = (bb9) objD;
        if (tooltip == null) {
            zB = z;
        } else if (tooltip instanceof Tooltip.RecordingDetail.CropRecording) {
            zB = this.c.b();
        } else if (tooltip instanceof Tooltip.TrailDetail.SendToGarmin) {
            if (z && bb9Var.a) {
                zB = true;
            }
        } else if (!(tooltip instanceof Tooltip.TrailDetail.SendToCoros)) {
            zB = z;
        } else if (z && bb9Var.b) {
            zB = true;
        }
        return Boolean.valueOf(zB);
    }
}
