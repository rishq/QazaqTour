package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m9a implements cig {
    public final boolean b;

    public m9a(boolean z) {
        this.b = z;
    }

    @Override // defpackage.cig
    public final z4n getList() {
        return null;
    }

    @Override // defpackage.cig
    public final boolean isActive() {
        return this.b;
    }

    public final String toString() {
        return u.o(new StringBuilder("Empty{"), this.b ? "Active" : "New", CoreConstants.CURLY_RIGHT);
    }
}
