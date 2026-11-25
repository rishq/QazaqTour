package defpackage;

import android.location.Location;
import ch.qos.logback.classic.Level;
import com.appsflyer.AdRevenueScheme;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n4j {
    public static final List c = iz4.j("area", "city", "state", AdRevenueScheme.COUNTRY);
    public final mq50 a;
    public final h4j b;

    public n4j(mq50 mq50Var, h4j h4jVar) {
        h4jVar.getClass();
        this.a = mq50Var;
        this.b = h4jVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, Location location, yk6 yk6Var) {
        m4j m4jVar;
        String str2;
        if (yk6Var instanceof m4j) {
            m4jVar = (m4j) yk6Var;
            int i = m4jVar.k;
            if ((i & Level.ALL_INT) != 0) {
                m4jVar.k = i - Level.ALL_INT;
            } else {
                m4jVar = new m4j(this, yk6Var);
            }
        } else {
            m4jVar = new m4j(this, yk6Var);
        }
        Object objG = m4jVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = m4jVar.k;
        if (i2 == 0) {
            hzg.W(objG);
            ywb ywbVar = new ywb(str, new xwb(location.getLatitude(), location.getLongitude()), c, false, 10);
            m4jVar.h = str;
            m4jVar.k = 1;
            objG = this.a.g(ywbVar, m4jVar);
            if (objG == vo6Var) {
                return vo6Var;
            }
            str2 = str;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = m4jVar.h;
            hzg.W(objG);
        }
        vwb vwbVar = (vwb) objG;
        if (vwbVar != null) {
            if (vwbVar instanceof uwb) {
                ArrayList arrayListB = ((rwb) this.b).b(((uwb) vwbVar).a);
                return !arrayListB.isEmpty() ? new j4j(arrayListB) : k4j.a;
            }
            boolean z = vwbVar instanceof twb;
            i4j i4jVar = i4j.a;
            if (z) {
                return i4jVar;
            }
            if (vwbVar instanceof swb) {
                y.i("LocalFeedLocationSearchRepository", d6e.B("Error fetching location suggestions for \"", str2, "\""), ((swb) vwbVar).a);
                return i4jVar;
            }
        }
        k530.a();
        return null;
    }
}
