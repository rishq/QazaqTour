package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import java.time.ZoneId;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class z4l {
    public static final ZoneId a;
    public static final List b;

    static {
        ZoneId zoneIdOf = ZoneId.of("America/Denver");
        zoneIdOf.getClass();
        a = zoneIdOf;
        b = iz4.j(95, 80, 0, Integer.valueOf(SyslogConstants.LOG_ALERT), 64, 125, 37, 0, 101, 18);
    }
}
