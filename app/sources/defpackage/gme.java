package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.infra.network.service.download.area.EndpointPostAreaDownloadBoundary;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gme {
    public final uov a;
    public final yza b;

    public gme(uov uovVar, yza yzaVar) {
        uovVar.getClass();
        yzaVar.getClass();
        this.a = uovVar;
        this.b = yzaVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(zle zleVar, Continuation continuation) {
        eme emeVar;
        Object objB;
        uz1 uz1Var;
        if (continuation instanceof eme) {
            emeVar = (eme) continuation;
            int i = emeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                emeVar.j = i - Level.ALL_INT;
            } else {
                emeVar = new eme(this, (yk6) continuation);
            }
        } else {
            emeVar = new eme(this, (yk6) continuation);
        }
        Object obj = emeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = emeVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            fme fmeVar = new fme(this, zleVar, null);
            emeVar.j = 1;
            objB = this.b.b(fmeVar, emeVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objB = ((gct) obj).b;
        }
        Throwable thB = gct.b(objB);
        if (thB != null) {
            return new ame(thB);
        }
        EndpointPostAreaDownloadBoundary.b bVar = (EndpointPostAreaDownloadBoundary.b) objB;
        int i3 = dme.a[bVar.getDownloadBoundary().a.ordinal()];
        if (i3 == 1) {
            uz1Var = uz1.Polygon;
        } else {
            if (i3 != 2) {
                k530.a();
                return null;
            }
            uz1Var = uz1.MultiPolygon;
        }
        List list = bVar.getDownloadBoundary().b;
        h010 h010Var = i010.Companion;
        return new bme(new vz1(uz1Var, list, bVar.getTrailIds(), bVar.getExcludedTrailIds()));
    }
}
