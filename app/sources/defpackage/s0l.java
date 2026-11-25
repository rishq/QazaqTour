package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class s0l implements xg6 {
    public final r0l a;
    public final boolean b;

    public s0l(String str, r0l r0lVar, boolean z) {
        this.a = r0lVar;
        this.b = z;
    }

    @Override // defpackage.xg6
    public final ja6 a(ylj yljVar, elj eljVar, v33 v33Var) {
        if (yljVar.n.z(cmj.MergePathsApi19)) {
            return new u0l(this);
        }
        ygj.b("Animation contains merge paths but they are disabled.");
        return null;
    }

    public final String toString() {
        return "MergePaths{mode=" + this.a + CoreConstants.CURLY_RIGHT;
    }
}
