package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tfz {
    public final zd8 a;
    public final tyk b;
    public final ti00 c;

    public tfz(zd8 zd8Var, tyk tykVar, ti00 ti00Var) {
        zd8Var.getClass();
        tykVar.getClass();
        ti00Var.getClass();
        this.a = zd8Var;
        this.b = tykVar;
        this.c = ti00Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(b40 b40Var, yk6 yk6Var) {
        rfz rfzVar;
        Object fctVar;
        cpy apyVar;
        String name;
        tfg tfgVarH;
        ryk rykVar;
        if (yk6Var instanceof rfz) {
            rfzVar = (rfz) yk6Var;
            int i = rfzVar.k;
            if ((i & Level.ALL_INT) != 0) {
                rfzVar.k = i - Level.ALL_INT;
            } else {
                rfzVar = new rfz(this, yk6Var);
            }
        } else {
            rfzVar = new rfz(this, yk6Var);
        }
        Object objB = rfzVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = rfzVar.k;
        if (i2 == 0) {
            hzg.W(objB);
            rfzVar.h = b40Var;
            rfzVar.k = 1;
            objB = b(b40Var, rfzVar);
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b40Var = rfzVar.h;
            hzg.W(objB);
        }
        String name2 = (String) objB;
        if (name2 == null && ((name2 = b40Var.getName()) == null || StringsKt.T(name2))) {
            name2 = null;
        }
        zd8 zd8Var = this.a;
        String createdAt = b40Var.getMetadata().getCreatedAt();
        if (createdAt != null) {
            try {
                ect ectVar = gct.c;
                nop nopVar = nop.YearMonthDay;
                zd8Var.getClass();
                fctVar = new apy(zd8.a(zd8.b(createdAt, nopVar), oud.MonthDayYear));
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            if (gct.b(fctVar) != null) {
                y.c("TrailActivityCardViewStateMapper", "Could not format date " + createdAt + " for remote map id " + b40Var.getRemoteId(), true);
                fctVar = null;
            }
            apyVar = (apy) fctVar;
        } else {
            apyVar = null;
        }
        ggz activity = b40Var.getActivity();
        if (activity == null || (name = activity.getName()) == null || StringsKt.T(name)) {
            name = null;
        }
        if (name != null) {
            apyVar = apyVar == null ? new apy(name) : dpy.e(R.string.share_memory_activity_type_and_date, new apy(name), apyVar);
        }
        tyk tykVar = this.b;
        tykVar.getClass();
        cck mapSummaryStats = b40Var.getMapSummaryStats();
        if (mapSummaryStats != null) {
            Double distanceTotal = mapSummaryStats.getDistanceTotal();
            ryk rykVarB = distanceTotal != null ? tykVar.b(distanceTotal.doubleValue()) : null;
            Double elevationGain = mapSummaryStats.getElevationGain();
            ryk rykVarC = elevationGain != null ? tykVar.c(elevationGain.doubleValue()) : null;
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
            tfgVarH = isg.c0(w52.v(new ryk[]{rykVarB, rykVarC, rykVar}));
        } else {
            tfgVarH = isg.H(new ryk[0]);
        }
        if (name2 == null || apyVar == null || tfgVarH.b.isEmpty()) {
            return null;
        }
        return new qfz(new apy(name2), apyVar, tfgVarH);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(b40 b40Var, yk6 yk6Var) {
        sfz sfzVar;
        String str;
        if (yk6Var instanceof sfz) {
            sfzVar = (sfz) yk6Var;
            int i = sfzVar.j;
            if ((i & Level.ALL_INT) != 0) {
                sfzVar.j = i - Level.ALL_INT;
            } else {
                sfzVar = new sfz(this, yk6Var);
            }
        } else {
            sfzVar = new sfz(this, yk6Var);
        }
        Object objB = sfzVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = sfzVar.j;
        if (i2 == 0) {
            hzg.W(objB);
            Long l = new Long(b40Var.getTrailId());
            if (l.longValue() == 0) {
                l = null;
            }
            if (l != null) {
                yh00 yh00Var = new yh00(l.longValue(), oxe.TrailActivityCardViewStateMapper, null, null, 20);
                sfzVar.j = 1;
                objB = this.c.b(yh00Var, sfzVar);
                if (objB == vo6Var) {
                    return vo6Var;
                }
            }
            return null;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objB);
        t60 t60VarO = aij.O((xkz) objB);
        if (t60VarO == null || (str = t60VarO.c.c) == null || StringsKt.T(str)) {
            return null;
        }
        return str;
    }
}
