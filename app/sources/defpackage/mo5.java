package defpackage;

import android.content.res.Resources;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mo5 implements jo5 {
    public final Resources b;
    public final dgn c;
    public final n030 d;
    public final e6x e;
    public final g1s f;

    public mo5(Resources resources, dgn dgnVar, n030 n030Var) {
        resources.getClass();
        this.b = resources;
        this.c = dgnVar;
        this.d = n030Var;
        e6x e6xVarO = al6.O(null);
        this.e = e6xVarO;
        this.f = oo3.s(e6xVarO);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    public final Object a(bmo bmoVar, Continuation continuation) {
        Object objA6;
        qlo qloVarA;
        if (bmoVar instanceof zlo) {
            return Unit.a;
        }
        if (!(bmoVar instanceof amo)) {
            k530.a();
            return null;
        }
        e6x e6xVar = this.e;
        yho yhoVar = (yho) e6xVar.getValue();
        if (yhoVar == null || (qloVarA = yhoVar.a()) == null) {
            objA6 = Unit.a;
        } else {
            e6xVar.m(null, new who(qloVarA));
            objA6 = a6(luv.b(qloVarA), false, continuation);
            if (objA6 != vo6.COROUTINE_SUSPENDED) {
                objA6 = Unit.a;
            }
        }
        return objA6 == vo6.COROUTINE_SUSPENDED ? objA6 : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.jo5
    public final Object a6(Set set, boolean z, Continuation continuation) {
        lo5 lo5Var;
        if (continuation instanceof lo5) {
            lo5Var = (lo5) continuation;
            int i = lo5Var.k;
            if ((i & Level.ALL_INT) != 0) {
                lo5Var.k = i - Level.ALL_INT;
            } else {
                lo5Var = new lo5(this, (yk6) continuation);
            }
        } else {
            lo5Var = new lo5(this, (yk6) continuation);
        }
        Object objN = lo5Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = lo5Var.k;
        if (i2 == 0) {
            hzg.W(objN);
            Set set2 = set;
            boolean z2 = set2 instanceof Collection;
            e6x e6xVar = this.e;
            if (!z2 || !set2.isEmpty()) {
                Iterator it = set2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        e6xVar.l(null);
                        break;
                    }
                    if (ipo.E1.contains((qlo) it.next())) {
                        qlo qloVar = qlo.HeatmapOverlay;
                        boolean zContains = set.contains(qloVar);
                        n030 n030Var = this.d;
                        if (zContains) {
                            Map map = zmf.a;
                            Resources resources = this.b;
                            e6xVar.m(null, f9j.I(zmf.a(iz4.j(resources.getString(R.string.map_layer_menu_heatmap_legend_low), resources.getString(R.string.map_layer_menu_heatmap_legend_high)), z, resources), n030Var.k(), qloVar));
                            break;
                        }
                        qlo qloVar2 = qlo.SlopeAngleOverlay;
                        if (set.contains(qloVar2)) {
                            e6xVar.m(null, f9j.I(xjw.a(), n030Var.k(), qloVar2));
                            break;
                        }
                        lo5Var.h = set;
                        lo5Var.k = 1;
                        objN = this.c.n(lo5Var);
                        if (objN == vo6Var) {
                            return vo6Var;
                        }
                    }
                }
            } else {
                e6xVar.l(null);
                break;
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        set = lo5Var.h;
        hzg.W(objN);
        return Unit.a;
    }
}
