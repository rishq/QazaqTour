package defpackage;

import com.alltrails.alltrails.R;
import java.text.DecimalFormat;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tyk {
    public static final DecimalFormat b;
    public static final DecimalFormat c;
    public final n030 a;

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        decimalFormat.setMaximumFractionDigits(1);
        b = decimalFormat;
        DecimalFormat decimalFormat2 = new DecimalFormat();
        decimalFormat2.setMaximumFractionDigits(0);
        c = decimalFormat2;
    }

    public tyk(n030 n030Var) {
        this.a = n030Var;
    }

    public final tfg a(b40 b40Var) {
        ryk rykVar;
        b40Var.getClass();
        cck mapSummaryStats = b40Var.getMapSummaryStats();
        if (mapSummaryStats == null) {
            return isg.H(new ryk[0]);
        }
        Double distanceTotal = mapSummaryStats.getDistanceTotal();
        ryk rykVarB = distanceTotal != null ? b(distanceTotal.doubleValue()) : null;
        Long timeMoving = mapSummaryStats.getTimeMoving();
        if (timeMoving == null) {
            Long duration = mapSummaryStats.getDuration();
            timeMoving = duration != null ? Long.valueOf(duration.longValue() * 60) : null;
        }
        if (timeMoving != null) {
            long jLongValue = timeMoving.longValue();
            bpy bpyVar = new bpy(R.string.share_memory_stat_label_time);
            String strF = ec10.f(jLongValue);
            strF.getClass();
            rykVar = new ryk(bpyVar, new of1(strF));
        } else {
            rykVar = null;
        }
        Double elevationGain = mapSummaryStats.getElevationGain();
        return isg.c0(w52.v(new ryk[]{rykVarB, rykVar, elevationGain != null ? c(elevationGain.doubleValue()) : null}));
    }

    public final ryk b(double d) {
        qf1 mf1Var;
        bpy bpyVar = new bpy(R.string.share_memory_stat_label_distance);
        int i = syk.a[this.a.k().ordinal()];
        DecimalFormat decimalFormat = b;
        if (i == 1) {
            String str = decimalFormat.format(n3l.j(d));
            str.getClass();
            mf1Var = new mf1(str);
        } else {
            if (i != 2) {
                k530.a();
                return null;
            }
            String str2 = decimalFormat.format(n3l.i(d));
            str2.getClass();
            mf1Var = new kf1(str2);
        }
        return new ryk(bpyVar, mf1Var);
    }

    public final ryk c(double d) {
        qf1 jf1Var;
        bpy bpyVar = new bpy(R.string.share_memory_stat_label_elevation_gain);
        int i = syk.a[this.a.k().ordinal()];
        DecimalFormat decimalFormat = c;
        if (i == 1) {
            String str = decimalFormat.format(n3l.h(d));
            str.getClass();
            jf1Var = new jf1(str);
        } else {
            if (i != 2) {
                k530.a();
                return null;
            }
            String str2 = decimalFormat.format(d);
            str2.getClass();
            jf1Var = new lf1(str2);
        }
        return new ryk(bpyVar, jf1Var);
    }
}
