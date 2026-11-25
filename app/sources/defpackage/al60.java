package defpackage;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class al60 implements ict {
    public final Status b;
    public final String c;

    public al60(Status status, String str) {
        this.b = status;
        this.c = str;
    }

    @Override // defpackage.ict
    public final Status getStatus() {
        return this.b;
    }
}
