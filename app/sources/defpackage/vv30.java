package defpackage;

import com.google.android.gms.common.api.Status;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vv30 implements ict {
    public final Status b;
    public final Map c;

    public vv30(Status status, HashMap map) {
        this.b = status;
        this.c = map;
    }

    @Override // defpackage.ict
    public final Status getStatus() {
        return this.b;
    }
}
