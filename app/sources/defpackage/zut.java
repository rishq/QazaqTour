package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class zut {
    public void a(q0e q0eVar) {
        q0eVar.getClass();
    }

    public void b(q0e q0eVar) {
        q0eVar.getClass();
    }

    public void c(q0e q0eVar) {
        q0eVar.getClass();
        q0eVar.a();
        try {
            q0eVar.g("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + (System.currentTimeMillis() - CoreConstants.MILLIS_IN_ONE_DAY) + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
            q0eVar.w();
        } finally {
            q0eVar.f();
        }
    }
}
