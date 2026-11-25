package defpackage;

import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface eaz {
    public static final daz V0 = daz.a;

    default ruw asSpanRoot() {
        return new ruw(getId(), null);
    }

    /* JADX INFO: renamed from: getExpectedDuration-FghU774 */
    default wu9 mo13getExpectedDurationFghU774() {
        return null;
    }

    String getId();

    default int getInstance() {
        return 0;
    }

    Set getTargets();

    default void startWith(ofy ofyVar, Function1 function1) throws Exception {
        ofyVar.getClass();
        function1.getClass();
        ofyVar.f(this);
        try {
            function1.invoke(new laz(ofyVar, this));
            ofyVar.c(this);
        } catch (Exception e) {
            ofyVar.e(this);
            throw e;
        }
    }
}
