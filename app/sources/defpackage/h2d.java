package defpackage;

import android.content.res.Resources;
import com.qazaqtour.qazaqtour.R;
import io.ktor.sse.ServerSentEventKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h2d extends lwx implements d4e {
    public /* synthetic */ dez h;
    public /* synthetic */ nev i;
    public /* synthetic */ boolean j;
    public /* synthetic */ boolean k;
    public /* synthetic */ boolean l;
    public final /* synthetic */ s2d m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2d(s2d s2dVar, Continuation continuation) {
        super(6, continuation);
        this.m = s2dVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        String strN;
        String strC;
        x8g w8gVar;
        dez dezVar = this.h;
        nev nevVar = this.i;
        boolean z = this.j;
        boolean z2 = this.k;
        boolean z3 = this.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        s2d s2dVar = this.m;
        ox50 ox50Var = s2dVar.c;
        sdz stats = dezVar.getStats();
        a0a elapsedTimeInfo = dezVar.getElapsedTimeInfo();
        Resources resources = s2dVar.d.getResources();
        resources.getClass();
        elapsedTimeInfo.getClass();
        boolean z4 = ((n030) ox50Var.c).k() == vok.Metric;
        cc10 cc10Var = z4 ? q3l.a : ggg.a;
        long jH0 = bb20.H0(elapsedTimeInfo.a(), cv9.MILLISECONDS);
        vu9 vu9Var = wu9.c;
        long jQ = wu9.q(jH0, cv9.SECONDS);
        long j = jQ / 3600;
        boolean z5 = z4;
        String string = resources.getString(R.string.styled_stat_time_hr_with_space_label, String.valueOf(j));
        string.getClass();
        String string2 = resources.getString(R.string.styled_stat_time_min_label, ((jQ % 3600) / 60) + ServerSentEventKt.SPACE);
        string2.getClass();
        String string3 = resources.getString(R.string.styled_stat_time_min_label, "0 ");
        string3.getClass();
        if (jQ == 0) {
            string2 = string3;
        } else if (j > 0) {
            string2 = d6e.B(string, ServerSentEventKt.SPACE, string2);
        }
        if (stats == null || (strN = cc10Var.n(stats.getDistanceTotal(), bc10.DOUBLE_PLACE)) == null) {
            strN = cc10Var.n(0.0d, bc10.DOUBLE_PLACE);
        }
        if (stats != null) {
            double elevationGain = stats.getElevationGain();
            strC = ec10.c((z5 ? new n3l(elevationGain) : new lqc(n3l.h(elevationGain))).getValue());
            strC.getClass();
        } else {
            strC = "0";
        }
        String strH = cc10Var.h(resources);
        String string4 = resources.getString(R.string.navigator_stat_label_distance);
        string4.getClass();
        wpm wpmVar = new wpm(strN, strH, string4, cc10Var.r(resources, stats != null ? stats.getDistanceTotal() : 0.0d));
        String strD = cc10Var.d(resources);
        String string5 = resources.getString(R.string.elevation_gain_label_short);
        string5.getClass();
        wpm wpmVar2 = new wpm(strC, strD, string5, cc10Var.b(resources, stats != null ? stats.getElevationGain() : 0.0d));
        String string6 = resources.getString(R.string.navigator_stat_label_time);
        string6.getClass();
        tfg tfgVarH = isg.H(wpmVar, wpmVar2, new wpm(string2, null, string6, cc10Var.l(jH0, resources)));
        ggz activityType = r5.getActivityType();
        Integer num = activityType != null ? new Integer(fti.f0(activityType)) : null;
        ggz activityType2 = dezVar.getActivityType();
        String name = activityType2 != null ? activityType2.getName() : null;
        if (num != null) {
            w8gVar = new w8g(num.intValue());
        } else {
            mx8 mx8Var = mx8.a;
            w8gVar = fx8.j;
        }
        return new t2d(((t2d) s2dVar.r.getValue()).a, nevVar, tfgVarH, w8gVar, name != null ? new apy(name) : new apy("Hiking"), z, z2, z3);
    }

    @Override // defpackage.d4e
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj5).booleanValue();
        h2d h2dVar = new h2d(this.m, (Continuation) obj6);
        h2dVar.h = (dez) obj;
        h2dVar.i = (nev) obj2;
        h2dVar.j = zBooleanValue;
        h2dVar.k = zBooleanValue2;
        h2dVar.l = zBooleanValue3;
        return h2dVar.invokeSuspend(Unit.a);
    }
}
