package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sya implements eor {
    public final /* synthetic */ byte a;

    public /* synthetic */ sya(byte b) {
        this.a = b;
    }

    @Override // defpackage.eor
    public final Object get() {
        switch (this.a) {
            case 0:
                return Integer.valueOf(mwu.e);
            case 1:
                return new bif(Executors.newSingleThreadExecutor(), (byte) 1);
            default:
                qyx qyxVar = new qyx((byte) 5);
                HashMap map = new HashMap();
                n5r n5rVar = n5r.DEFAULT;
                Set set = Collections.EMPTY_SET;
                if (set == null) {
                    k530.j("Null flags");
                    return null;
                }
                map.put(n5rVar, new uu2(30000L, CoreConstants.MILLIS_IN_ONE_DAY, set));
                n5r n5rVar2 = n5r.HIGHEST;
                if (set == null) {
                    k530.j("Null flags");
                    return null;
                }
                map.put(n5rVar2, new uu2(1000L, CoreConstants.MILLIS_IN_ONE_DAY, set));
                n5r n5rVar3 = n5r.VERY_LOW;
                if (set == null) {
                    k530.j("Null flags");
                    return null;
                }
                Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(svu.DEVICE_IDLE)));
                if (setUnmodifiableSet == null) {
                    k530.j("Null flags");
                    return null;
                }
                map.put(n5rVar3, new uu2(CoreConstants.MILLIS_IN_ONE_DAY, CoreConstants.MILLIS_IN_ONE_DAY, setUnmodifiableSet));
                if (map.keySet().size() >= n5r.values().length) {
                    new HashMap();
                    return new tu2(qyxVar, map);
                }
                k530.f("Not all priorities have been configured");
                return null;
        }
    }
}
