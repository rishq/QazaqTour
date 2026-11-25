package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.alltrails.alltrails.R;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wkm implements hhm, uo6 {
    public static final List j = iz4.j("scramble", "via-ferrata", "off-trail");
    public final Context b;
    public final n030 c;
    public final e6x d;
    public final g1s e;
    public final e6x f;
    public final e6x g;
    public final e6x h;
    public final e6x i;

    public wkm(n030 n030Var, Context context) {
        this.b = context;
        this.c = n030Var;
        e6x e6xVarO = al6.O(null);
        this.d = e6xVarO;
        this.e = oo3.s(e6xVarO);
        this.f = al6.O(null);
        this.g = al6.O(x3u.a);
        this.h = al6.O(skm.a);
        this.i = al6.O(rnm.b);
    }

    public static vei a(f5x f5xVar, f5x f5xVar2, f5x f5xVar3, h5x h5xVar) {
        vei veiVarB = a.b();
        mx8 mx8Var = mx8.a;
        veiVarB.add(new y5u(dx8.o, f5xVar, new bpy(R.string.navigator_stat_label_distance), 4));
        ax8 ax8Var = ax8.h;
        veiVarB.add(new y5u(ax8Var, f5xVar2, new bpy(R.string.elevation_gain_label), 4));
        if (f5xVar3 != null) {
            veiVarB.add(new y5u(ax8Var, f5xVar3, 90.0f, new bpy(R.string.elevation_loss_label)));
        }
        wu9 wu9Var = h5xVar.a;
        if (wu9Var != null) {
            long j2 = wu9Var.b;
            wu9.c.getClass();
            if (wu9.d(j2, 0L)) {
                wu9Var = null;
            }
            if (wu9Var != null) {
                veiVarB.add(new y5u(hx8.m, h5xVar, new bpy(R.string.navigator_stat_label_time), 4));
            }
        }
        return a.a(veiVarB);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        fhmVar.getClass();
        if (fhmVar instanceof e68) {
            this.f.l(((e68) fhmVar).b);
            return;
        }
        if (fhmVar instanceof g68) {
            return;
        }
        if (fhmVar instanceof qkm) {
            this.h.l(((qkm) fhmVar).b);
        } else if (fhmVar instanceof rkm) {
            this.g.l(((rkm) fhmVar).b);
        } else if (fhmVar instanceof tnm) {
            this.i.m(null, fhmVar);
        }
    }

    public final hfv b(t60 t60Var, b40 b40Var, boolean z, boolean z2) {
        h5x h5xVar;
        f5x f5xVar = null;
        if (t60Var == null) {
            return null;
        }
        l80 l80Var = t60Var.l.b;
        cck mapSummaryStats = b40Var.getMapSummaryStats();
        Double elevationLoss = mapSummaryStats != null ? mapSummaryStats.getElevationLoss() : null;
        cc10 cc10Var = ggg.a;
        q3l q3lVar = q3l.a;
        cc10 cc10Var2 = z ? q3lVar : cc10Var;
        Context context = this.b;
        Resources resources = context.getResources();
        resources.getClass();
        f5x f5xVar2 = new f5x(null, cc10Var2.f(resources, l80Var.a, bc10.SINGLE_PLACE));
        cc10 cc10Var3 = z ? q3lVar : cc10Var;
        Resources resources2 = context.getResources();
        resources2.getClass();
        double d = l80Var.b.b;
        bc10 bc10Var = bc10.WHOLE_NUMBER;
        f5x f5xVar3 = new f5x(null, cc10Var3.g(resources2, d, bc10Var));
        if (elevationLoss != null) {
            double dDoubleValue = elevationLoss.doubleValue();
            if (z) {
                cc10Var = q3lVar;
            }
            Resources resources3 = context.getResources();
            resources3.getClass();
            f5xVar = new f5x(null, cc10Var.g(resources3, dDoubleValue, bc10Var));
        }
        List list = t60Var.g().c;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    h5xVar = new h5x(new wu9(l80Var.c));
                    break;
                }
                if (j.contains(((g70) it.next()).b())) {
                    wu9.c.getClass();
                    h5xVar = new h5x(new wu9(0L));
                    break;
                }
            }
        } else {
            h5xVar = new h5x(new wu9(l80Var.c));
            break;
        }
        return new hfv(t60Var.c.c, a(f5xVar2, f5xVar3, f5xVar, h5xVar), t60Var.d.f && !z2, t60Var.f);
    }

    public final ifv c(b40 b40Var, String str, boolean z) {
        h5x h5xVar;
        Long timeTotal;
        Double elevationLoss;
        Double elevationGain;
        Double distanceTotal;
        wu9 wu9Var = null;
        if (b40Var == null) {
            return null;
        }
        cck mapSummaryStats = b40Var.getMapSummaryStats();
        cc10 cc10Var = ggg.a;
        q3l q3lVar = q3l.a;
        cc10 cc10Var2 = z ? q3lVar : cc10Var;
        Context context = this.b;
        Resources resources = context.getResources();
        resources.getClass();
        double dDoubleValue = 0.0d;
        f5x f5xVar = new f5x(null, cc10Var2.f(resources, (mapSummaryStats == null || (distanceTotal = mapSummaryStats.getDistanceTotal()) == null) ? 0.0d : distanceTotal.doubleValue(), bc10.SINGLE_PLACE));
        cc10 cc10Var3 = z ? q3lVar : cc10Var;
        Resources resources2 = context.getResources();
        resources2.getClass();
        double dDoubleValue2 = (mapSummaryStats == null || (elevationGain = mapSummaryStats.getElevationGain()) == null) ? 0.0d : elevationGain.doubleValue();
        bc10 bc10Var = bc10.WHOLE_NUMBER;
        f5x f5xVar2 = new f5x(null, cc10Var3.g(resources2, dDoubleValue2, bc10Var));
        if (z) {
            cc10Var = q3lVar;
        }
        Resources resources3 = context.getResources();
        resources3.getClass();
        if (mapSummaryStats != null && (elevationLoss = mapSummaryStats.getElevationLoss()) != null) {
            dDoubleValue = elevationLoss.doubleValue();
        }
        f5x f5xVar3 = new f5x(null, cc10Var.g(resources3, dDoubleValue, bc10Var));
        List<ggz> obstacles = b40Var.getObstacles();
        if (obstacles == null) {
            obstacles = y9a.b;
        }
        List<ggz> list = obstacles;
        if ((list instanceof Collection) && list.isEmpty()) {
            if (mapSummaryStats != null) {
                wu9Var = new wu9(bb20.H0(timeTotal.longValue(), cv9.SECONDS));
            }
            h5xVar = new h5x(wu9Var);
        } else {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    if (mapSummaryStats != null && (timeTotal = mapSummaryStats.getTimeTotal()) != null) {
                        wu9Var = new wu9(bb20.H0(timeTotal.longValue(), cv9.SECONDS));
                    }
                    h5xVar = new h5x(wu9Var);
                } else if (j.contains(((ggz) it.next()).getUid())) {
                    wu9.c.getClass();
                    h5xVar = new h5x(new wu9(0L));
                }
            }
        }
        vei veiVarA = a(f5xVar, f5xVar2, f5xVar3, h5xVar);
        return b40Var.isRecording() ? new ffv(str, veiVarA, b40Var.getRemoteId()) : new gfv(str, veiVarA, j0k.toMapIdentifier(b40Var));
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        ln1.f0(mr4Var, null, null, new wdj((Object) this, (Continuation) null, (byte) 20), 3);
    }
}
