package defpackage;

import com.qazaqtour.infra.deeplink.navtypes.LogbookEntryPoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class rwn extends ywn {
    public static final qwn Companion = new qwn();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new c3n(15))};
    public final LogbookEntryPoint b;

    public /* synthetic */ rwn(int i, LogbookEntryPoint logbookEntryPoint) {
        if (1 == (i & 1)) {
            this.b = logbookEntryPoint;
        } else {
            waj.j0(i, 1, pwn.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rwn) && this.b == ((rwn) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "LogBook(entryPoint=" + this.b + ")";
    }

    public rwn(LogbookEntryPoint logbookEntryPoint) {
        logbookEntryPoint.getClass();
        this.b = logbookEntryPoint;
    }
}
