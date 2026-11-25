package defpackage;

import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.net.SyslogConstants;
import java.io.IOException;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vcw extends od10 implements xcw, r210 {
    @Override // defpackage.od10
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public abstract vcw h0(boolean z);

    public vcw l0(t210 t210Var) {
        t210Var.getClass();
        return this;
    }

    public String toString() throws IOException {
        StringBuilder sb = new StringBuilder();
        Iterator it = getAnnotations().iterator();
        while (it.hasNext()) {
            String[] strArr = {"[", p69.e.p((hg1) it.next(), null), "] "};
            for (int i = 0; i < 3; i++) {
                sb.append(strArr[i]);
            }
        }
        sb.append(c0());
        if (!R().isEmpty()) {
            CollectionsKt.a0(R(), sb, ", ", "<", ">", null, SyslogConstants.LOG_ALERT);
        }
        if (d0()) {
            sb.append(CallerData.NA);
        }
        return sb.toString();
    }
}
