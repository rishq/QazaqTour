package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class atr implements v6l {
    public final Context a;
    public final Class b;

    public atr(Context context, Class cls) {
        this.a = context;
        this.b = cls;
    }

    @Override // defpackage.v6l
    public final u6l a(pl40 pl40Var) {
        Class cls = this.b;
        return new ctr(this.a, pl40Var.b(File.class, cls), pl40Var.b(Uri.class, cls), cls);
    }
}
