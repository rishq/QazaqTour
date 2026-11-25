package io.netty.channel;

import defpackage.d6e;
import defpackage.k530;
import defpackage.u;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class WriteBufferWaterMark {
    private static final int DEFAULT_HIGH_WATER_MARK = 65536;
    private final int high;
    private final int low;
    private static final int DEFAULT_LOW_WATER_MARK = 32768;
    public static final WriteBufferWaterMark DEFAULT = new WriteBufferWaterMark(DEFAULT_LOW_WATER_MARK, 65536, false);

    public WriteBufferWaterMark(int i, int i2, boolean z) {
        if (z) {
            ObjectUtil.checkPositiveOrZero(i, "low");
            if (i2 < i) {
                k530.l(d6e.l("write buffer's high water mark cannot be less than  low water mark (", i, i2, "): "));
                throw null;
            }
        }
        this.low = i;
        this.high = i2;
    }

    public int high() {
        return this.high;
    }

    public int low() {
        return this.low;
    }

    public String toString() {
        StringBuilder sbR = u.r(55, "WriteBufferWaterMark(low: ");
        sbR.append(this.low);
        sbR.append(", high: ");
        return d6e.q(sbR, ")", this.high);
    }

    public WriteBufferWaterMark(int i, int i2) {
        this(i, i2, true);
    }
}
