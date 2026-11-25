package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tiq {
    public static final tiq c;
    public final String a;
    public final sb6 b;

    static {
        new tiq("");
        c = new tiq(LinkHeader.Rel.PreLoad);
    }

    public tiq(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new sb6((byte) 2) : null;
    }

    public final synchronized LogSessionId a() {
        sb6 sb6Var;
        sb6Var = this.b;
        sb6Var.getClass();
        return (LogSessionId) sb6Var.b;
    }
}
