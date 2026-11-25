package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dm8 implements a98 {
    public final Context a;
    public final a98 b;

    public dm8(Context context, m4g m4gVar) {
        this.a = context.getApplicationContext();
        m4gVar.getClass();
        this.b = m4gVar;
    }

    @Override // defpackage.a98
    public final d98 a() {
        return new em8(this.a, this.b.a());
    }
}
