package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zk7 extends gl7 {
    public static final zk7 f;

    static {
        mx8 mx8Var = mx8.a;
        ex8 ex8Var = ex8.t;
        bpy bpyVar = new bpy(R.string.internet_connection_error_toast);
        c39 c39Var = c39.SHORT;
        f = new zk7("network_offline", ex8Var, null, bpyVar, true);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof zk7);
    }

    public final int hashCode() {
        return 222969028;
    }

    public final String toString() {
        return "NetworkOffline";
    }
}
