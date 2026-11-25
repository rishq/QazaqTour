package defpackage;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tjq extends io3 {
    public final bte a;

    public tjq(bte bteVar) {
        bteVar.getClass();
        this.a = bteVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.cj10
    public final Object b(List list, y20 y20Var, yk6 yk6Var) {
        sjq sjqVar;
        y20 y20Var2;
        vei veiVar;
        vei veiVar2;
        if (yk6Var instanceof sjq) {
            sjqVar = (sjq) yk6Var;
            int i = sjqVar.m;
            if ((i & Level.ALL_INT) != 0) {
                sjqVar.m = i - Level.ALL_INT;
            } else {
                sjqVar = new sjq(this, yk6Var);
            }
        } else {
            sjqVar = new sjq(this, yk6Var);
        }
        Object obj = sjqVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = sjqVar.m;
        Continuation continuation = null;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(obj);
            vei veiVarB = a.b();
            veiVarB.add(new tl10(sl10.Start));
            y20Var.getClass();
            bpy bpyVar = new bpy(R.string.mod_upsell_title_plus_downgrade);
            sm10 sm10Var = new sm10(new voy(R.string.mod_upsell_pricing_plus_downgrade, new apy(y20Var.b().b.c)));
            y20.Companion.getClass();
            veiVarB.add(new qm10(bpyVar, new nm10(chj.Z(b20.c(y20Var.a()))), sm10Var, 8));
            evg evgVar = evg.j;
            riq riqVar = new riq(this, continuation, b);
            sjqVar.h = y20Var;
            sjqVar.i = veiVarB;
            sjqVar.j = veiVarB;
            sjqVar.m = 1;
            Object objE = evgVar.E(y20Var, true, riqVar, sjqVar);
            if (objE == vo6Var) {
                return vo6Var;
            }
            y20Var2 = y20Var;
            veiVar = veiVarB;
            obj = objE;
            veiVar2 = veiVar;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            veiVar2 = sjqVar.j;
            veiVar = sjqVar.i;
            y20Var2 = sjqVar.h;
            hzg.W(obj);
        }
        veiVar2.add((wl10) obj);
        veiVar2.add(new jm10());
        veiVar2.add(new wm10(dpy.g(R.string.privacy_and_terms_links, new bpy(R.string.link_privacy), new bpy(R.string.link_terms))));
        tfg tfgVarC0 = isg.c0(a.a(veiVar));
        y20Var2.getClass();
        return new qp10(tfgVarC0, new cm10(sz6.a(y20Var2), new bpy(R.string.mod_upsell_sticky_subtitle_default), SyslogConstants.LOG_CLOCK));
    }
}
