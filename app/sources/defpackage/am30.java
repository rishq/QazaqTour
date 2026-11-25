package defpackage;

import com.userleap.internal.data.ReplayRequest;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class am30 {
    public final int a;
    public final ReplayRequest b;

    public am30(int i, ReplayRequest replayRequest) {
        this.a = i;
        this.b = replayRequest;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof am30)) {
            return false;
        }
        am30 am30Var = (am30) obj;
        return this.a == am30Var.a && this.b.equals(am30Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "QueueRecord(id=" + this.a + ", replayRequest=" + this.b + ")";
    }
}
