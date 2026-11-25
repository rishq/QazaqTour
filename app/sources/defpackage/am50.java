package defpackage;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class am50 implements sl60 {
    public final wl60 a;
    public final wl60 b;
    public final wl60 c;

    public am50(rl60 rl60Var, rl60 rl60Var2, iu40 iu40Var) {
        this.a = rl60Var;
        this.b = rl60Var2;
        this.c = iu40Var;
    }

    @Override // defpackage.wl60
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final yl50 g() {
        return new yl50((ApplicationInfo) this.a.g(), (PackageInfo) this.b.g(), ((iu40) this.c).a());
    }
}
