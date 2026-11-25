package io.netty.channel.unix;

import defpackage.u;
import io.netty.util.internal.EmptyArrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class PeerCredentials {
    private final int[] gids;
    private final int pid;
    private final int uid;

    public PeerCredentials(int i, int i2, int... iArr) {
        this.pid = i;
        this.uid = i2;
        this.gids = iArr == null ? EmptyArrays.EMPTY_INTS : iArr;
    }

    public int[] gids() {
        return (int[]) this.gids.clone();
    }

    public int pid() {
        return this.pid;
    }

    public String toString() {
        StringBuilder sbR = u.r(128, "UserCredentials[pid=");
        sbR.append(this.pid);
        sbR.append("; uid=");
        sbR.append(this.uid);
        sbR.append("; gids=[");
        int[] iArr = this.gids;
        if (iArr.length > 0) {
            sbR.append(iArr[0]);
            for (int i = 1; i < this.gids.length; i++) {
                sbR.append(", ");
                sbR.append(this.gids[i]);
            }
        }
        sbR.append(']');
        return sbR.toString();
    }

    public int uid() {
        return this.uid;
    }
}
