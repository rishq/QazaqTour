package defpackage;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sw40 implements dw40 {
    public final Context a;
    public final mp60 b = g470.A.g.d();

    public sw40(Context context) {
        this.a = context;
    }

    @Override // defpackage.dw40
    public final void a(HashMap map) {
        String str;
        if (map.isEmpty() || (str = (String) map.get("gad_idless")) == null) {
            return;
        }
        boolean z = Boolean.parseBoolean(str);
        this.b.c(z);
        if (z) {
            x2j.s0(this.a);
        }
    }
}
