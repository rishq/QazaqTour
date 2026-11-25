package defpackage;

import com.alltrails.invalid.localmunity.service.feed.models.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bnc {
    public static final i9n d = new i9n((byte) 6);
    public final xpc a;
    public final int b;
    public final a c;

    public bnc(xpc xpcVar, int i, a aVar) {
        this.a = xpcVar;
        this.b = i;
        this.c = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bnc)) {
            return false;
        }
        bnc bncVar = (bnc) obj;
        return this.a.equals(bncVar.a) && this.b == bncVar.b && this.c.equals(bncVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d6e.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "FeedPostData(feedUiModel=" + this.a + ", index=" + this.b + ", feedSection=" + this.c + ")";
    }
}
