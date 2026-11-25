package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bvv {
    public final dte a;
    public final xmx b;
    public final g1e c;

    public bvv(dte dteVar, xmx xmxVar, g1e g1eVar) {
        dteVar.getClass();
        xmxVar.getClass();
        g1eVar.getClass();
        this.a = dteVar;
        this.b = xmxVar;
        this.c = g1eVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(f3r f3rVar, Continuation continuation) {
        avv avvVar;
        if (continuation instanceof avv) {
            avvVar = (avv) continuation;
            int i = avvVar.j;
            if ((i & Level.ALL_INT) != 0) {
                avvVar.j = i - Level.ALL_INT;
            } else {
                avvVar = new avv(this, continuation);
            }
        } else {
            avvVar = new avv(this, continuation);
        }
        Object objA = avvVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = avvVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            if (f3rVar != null) {
                if ((f3rVar instanceof c3r) || (f3rVar instanceof d3r)) {
                    return xuv.a;
                }
                if (f3rVar instanceof e3r) {
                    return new yuv(new bpy(R.string.settings_upgrade_to_pro));
                }
                if (f3rVar instanceof b3r) {
                    avvVar.j = 1;
                    objA = nw4.A(((b3r) f3rVar).a, this.b, new kiu(this, (byte) 20), new ibc(new bpy(R.string.unlock_more_with_plus), new bpy(R.string.try_plus_free)), avvVar);
                    if (objA == vo6Var) {
                        return vo6Var;
                    }
                }
            }
            k530.a();
            return null;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objA);
        return new yuv((cpy) objA);
    }
}
