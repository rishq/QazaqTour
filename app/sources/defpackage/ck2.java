package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ck2 extends x0 {
    public final long d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck2() {
        super(new bpy(R.string.offline_snackbar_text), (byte) 4);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.d = jCurrentTimeMillis;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ck2) && this.d == ((ck2) obj).d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d);
    }

    @Override // defpackage.x0
    public final String toString() {
        return d6e.j(this.d, "OfflineError(key=", ")");
    }
}
