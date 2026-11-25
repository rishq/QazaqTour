package defpackage;

import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ixy extends jxy {
    public ixy() {
        this.c = kxy.StartTag;
    }

    @Override // defpackage.jxy, defpackage.x0
    /* JADX INFO: renamed from: d2, reason: merged with bridge method [inline-methods] */
    public final jxy x1() {
        super.x1();
        this.n = null;
        return this;
    }

    @Override // defpackage.x0
    public final String toString() {
        if (!Z1() || this.n.b <= 0) {
            StringBuilder sb = new StringBuilder("<");
            String str = this.d;
            return u.p(sb, str != null ? str : "[unset]", ">");
        }
        StringBuilder sb2 = new StringBuilder("<");
        String str2 = this.d;
        sb2.append(str2 != null ? str2 : "[unset]");
        sb2.append(ServerSentEventKt.SPACE);
        sb2.append(this.n.toString());
        sb2.append(">");
        return sb2.toString();
    }
}
