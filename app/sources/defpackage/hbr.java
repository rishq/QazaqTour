package defpackage;

import android.app.Activity;
import ch.qos.logback.classic.Level;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hbr implements fbr {
    public final s8w a;
    public final f9w b;
    public final baw c;

    public hbr(s8w s8wVar, f9w f9wVar, baw bawVar) {
        f9wVar.getClass();
        bawVar.getClass();
        this.a = s8wVar;
        this.b = f9wVar;
        this.c = bawVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Activity activity, k6o k6oVar, yk6 yk6Var) {
        gbr gbrVar;
        Activity activity2;
        if (yk6Var instanceof gbr) {
            gbrVar = (gbr) yk6Var;
            int i = gbrVar.l;
            if ((i & Level.ALL_INT) != 0) {
                gbrVar.l = i - Level.ALL_INT;
            } else {
                gbrVar = new gbr(this, yk6Var);
            }
        } else {
            gbrVar = new gbr(this, yk6Var);
        }
        Object objB = gbrVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = gbrVar.l;
        baw bawVar = this.c;
        if (i2 == 0) {
            hzg.W(objB);
            gbrVar.h = activity;
            gbrVar.i = k6oVar;
            gbrVar.l = 1;
            objB = this.a.b(gbrVar);
            if (objB != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            k6oVar = gbrVar.i;
            activity = gbrVar.h;
            hzg.W(objB);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            activity2 = gbrVar.h;
            hzg.W(objB);
        }
        if (((Boolean) objB).booleanValue()) {
            ((car) bawVar).c(activity2, UpsellTrigger.Behavioral.SecondPageView, null);
        }
        return Unit.a;
        if (!((Boolean) objB).booleanValue()) {
            gbrVar.h = activity;
            gbrVar.i = null;
            gbrVar.l = 2;
            objB = ((j9w) this.b).b(k6oVar, gbrVar);
            if (objB != vo6Var) {
                activity2 = activity;
                if (((Boolean) objB).booleanValue()) {
                    ((car) bawVar).c(activity2, UpsellTrigger.Behavioral.SecondPageView, null);
                }
            }
            return vo6Var;
        }
        ((car) bawVar).c(activity, UpsellTrigger.Behavioral.BackOnlineUpsell, null);
        return Unit.a;
    }
}
