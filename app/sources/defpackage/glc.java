package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class glc {
    private final int count;
    private final jlc kind;
    private final List<klc> links;

    /* JADX INFO: renamed from: me, reason: collision with root package name */
    private final boolean f1me;

    public glc(int i, boolean z, jlc jlcVar, List<klc> list) {
        jlcVar.getClass();
        list.getClass();
        this.count = i;
        this.f1me = z;
        this.kind = jlcVar;
        this.links = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ glc copy$default(glc glcVar, int i, boolean z, jlc jlcVar, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = glcVar.count;
        }
        if ((i2 & 2) != 0) {
            z = glcVar.f1me;
        }
        if ((i2 & 4) != 0) {
            jlcVar = glcVar.kind;
        }
        if ((i2 & 8) != 0) {
            list = glcVar.links;
        }
        return glcVar.copy(i, z, jlcVar, list);
    }

    public final int component1() {
        return this.count;
    }

    public final boolean component2() {
        return this.f1me;
    }

    public final jlc component3() {
        return this.kind;
    }

    public final List<klc> component4() {
        return this.links;
    }

    public final glc copy(int i, boolean z, jlc jlcVar, List<klc> list) {
        jlcVar.getClass();
        list.getClass();
        return new glc(i, z, jlcVar, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof glc)) {
            return false;
        }
        glc glcVar = (glc) obj;
        return this.count == glcVar.count && this.f1me == glcVar.f1me && this.kind == glcVar.kind && Intrinsics.f(this.links, glcVar.links);
    }

    public final int getCount() {
        return this.count;
    }

    public final jlc getKind() {
        return this.kind;
    }

    public final List<klc> getLinks() {
        return this.links;
    }

    public final boolean getMe() {
        return this.f1me;
    }

    public int hashCode() {
        return this.links.hashCode() + ((this.kind.hashCode() + jg3.b(Integer.hashCode(this.count) * 31, 31, this.f1me)) * 31);
    }

    public String toString() {
        return "FeedItemReaction(count=" + this.count + ", me=" + this.f1me + ", kind=" + this.kind + ", links=" + this.links + ")";
    }
}
