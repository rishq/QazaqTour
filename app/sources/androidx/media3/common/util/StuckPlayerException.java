package androidx.media3.common.util;

import defpackage.d6e;
import defpackage.ea20;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class StuckPlayerException extends IllegalStateException {
    public final byte b;
    public final int c;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public StuckPlayerException(int i, int i2) {
        String strH;
        if (i == 0) {
            strH = d6e.h(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            strH = d6e.h(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            strH = d6e.h(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            strH = d6e.h(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                ea20.q();
                throw null;
            }
            strH = d6e.h(i2, "Player stuck suppressed for ", " ms");
        }
        super(strH);
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || StuckPlayerException.class != obj.getClass()) {
            return false;
        }
        StuckPlayerException stuckPlayerException = (StuckPlayerException) obj;
        return this.b == stuckPlayerException.b && this.c == stuckPlayerException.c;
    }

    public final int hashCode() {
        return ((527 + this.b) * 31) + this.c;
    }
}
