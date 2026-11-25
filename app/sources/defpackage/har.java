package defpackage;

import android.app.Activity;
import ch.qos.logback.classic.Level;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class har {
    public final ukq a;
    public final swf b;
    public final baw c;

    public har(ukq ukqVar, swf swfVar, baw bawVar) {
        bawVar.getClass();
        this.a = ukqVar;
        this.b = swfVar;
        this.c = bawVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Activity activity, Long l, yk6 yk6Var) {
        gar garVar;
        Activity activity2;
        long j;
        Activity activity3;
        if (yk6Var instanceof gar) {
            garVar = (gar) yk6Var;
            int i = garVar.l;
            if ((i & Level.ALL_INT) != 0) {
                garVar.l = i - Level.ALL_INT;
            } else {
                garVar = new gar(this, yk6Var);
            }
        } else {
            garVar = new gar(this, yk6Var);
        }
        Object objD = garVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = garVar.l;
        if (i2 != 0) {
            if (i2 == 1) {
                j = garVar.i;
                activity2 = garVar.h;
                hzg.W(objD);
            } else {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                activity3 = garVar.h;
                hzg.W(objD);
            }
            if (((Boolean) objD).booleanValue()) {
                ((car) this.c).c(activity3, UpsellTrigger.Behavioral.BackpackingTrailDownloaded, null);
            }
            return Unit.a;
        }
        hzg.W(objD);
        if (l == null) {
            return Unit.a;
        }
        long jLongValue = l.longValue();
        garVar.h = activity;
        garVar.i = jLongValue;
        garVar.l = 1;
        Object objA = this.a.a.a(UpsellTrigger.Behavioral.BackpackingTrailDownloaded, garVar);
        if (objA != vo6Var) {
            activity2 = activity;
            j = jLongValue;
            objD = objA;
        }
        return vo6Var;
        if (((Boolean) objD).booleanValue()) {
            garVar.h = activity2;
            garVar.i = j;
            garVar.l = 2;
            objD = this.b.D(j, garVar);
            if (objD != vo6Var) {
                activity3 = activity2;
                if (((Boolean) objD).booleanValue()) {
                    ((car) this.c).c(activity3, UpsellTrigger.Behavioral.BackpackingTrailDownloaded, null);
                }
            }
            return vo6Var;
        }
        return Unit.a;
    }
}
