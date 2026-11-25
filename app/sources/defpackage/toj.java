package defpackage;

import ch.qos.logback.classic.net.SyslogAppender;
import com.mapbox.common.LogConfiguration;
import com.mapbox.common.LoggingLevel;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class toj extends b1 {
    public final MapView f;

    public toj(MapView mapView) {
        super(new xvt());
        this.f = mapView;
    }

    public static void u(String str, String str2, t5k t5kVar) {
        MapboxLogger.logD(str, str2 + " - " + t5kVar);
        Iterator it = t5kVar.a.iterator();
        while (it.hasNext()) {
            u(str, str2.concat(SyslogAppender.DEFAULT_STACKTRACE_PATTERN), (t5k) it.next());
        }
    }

    @Override // defpackage.dr1
    public final void a(int i, int i2, int i3) {
        StringBuilder sbS = d6e.s(i, i2, "move: ", ", ", ", ");
        sbS.append(i3);
        MapboxLogger.logD("MapApplier", sbS.toString());
        ArrayList arrayList = ((t5k) this.d).a;
        int i4 = i > i2 ? i2 : i2 - i3;
        if (i3 != 1) {
            List listSubList = arrayList.subList(i, i3 + i);
            ArrayList arrayListO0 = CollectionsKt.O0(listSubList);
            listSubList.clear();
            arrayList.addAll(i4, arrayListO0);
        } else if (i == i2 + 1 || i == i2 - 1) {
            arrayList.set(i, arrayList.set(i2, arrayList.get(i)));
        } else {
            arrayList.add(i4, arrayList.remove(i));
        }
        Iterator it = ((t5k) this.d).a.iterator();
        while (it.hasNext()) {
            ((t5k) it.next()).f((t5k) this.d);
        }
        t("MapNodeMoved");
    }

    @Override // defpackage.dr1
    public final void c(int i, int i2) {
        Object obj;
        MapboxLogger.logD("MapApplier", "remove: " + i + ", " + i2);
        int i3 = 0;
        boolean z = false;
        while (true) {
            obj = this.d;
            if (i3 >= i2) {
                break;
            }
            t5k t5kVar = (t5k) ((t5k) obj).a.get(i + i3);
            t5kVar.g((t5k) this.d);
            z |= t5kVar instanceof rth;
            i3++;
        }
        ArrayList arrayList = ((t5k) obj).a;
        if (i2 == 1) {
            arrayList.remove(i);
        } else {
            arrayList.subList(i, i2 + i).clear();
        }
        if (z) {
            s(i);
        }
        t("MapNodeRemoved");
    }

    @Override // defpackage.dr1
    public final void f(int i, Object obj) {
        ((t5k) obj).getClass();
    }

    @Override // defpackage.dr1
    public final void k(int i, Object obj) {
        t5k t5kVar = (t5k) obj;
        t5kVar.getClass();
        MapboxLogger.logD("MapApplier", "insertBottomUp: " + i + ", " + t5kVar);
        ((t5k) this.d).a.add(i, t5kVar);
        t5kVar.d((t5k) this.d);
        if (t5kVar instanceof rth) {
            s(i + 1);
        }
        t("MapNodeInserted");
    }

    @Override // defpackage.b1
    public final void o() {
        MapboxLogger.logD("MapApplier", "onClear: current=" + this.d);
        t5k t5kVar = (t5k) this.c;
        Iterator it = t5kVar.a.iterator();
        while (it.hasNext()) {
            ((t5k) it.next()).e();
        }
        t5kVar.a.clear();
        t("MapNodeCleared");
    }

    public final void s(int i) {
        int size = ((t5k) this.d).a.size();
        while (i < size) {
            if (((t5k) this.d).a.get(i) instanceof rth) {
                ((t5k) ((t5k) this.d).a.get(i)).f((t5k) this.d);
                return;
            }
            i++;
        }
    }

    public final void t(String str) {
        LoggingLevel loggingLevel = LogConfiguration.getLoggingLevel(str);
        if (loggingLevel == null || loggingLevel.ordinal() > LoggingLevel.DEBUG.ordinal()) {
            return;
        }
        u(str, SyslogAppender.DEFAULT_STACKTRACE_PATTERN, (t5k) this.c);
    }
}
