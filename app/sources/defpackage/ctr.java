package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ctr implements u6l {
    public final Context a;
    public final u6l b;
    public final u6l c;
    public final Class d;

    public ctr(Context context, u6l u6lVar, u6l u6lVar2, Class cls) {
        this.a = context.getApplicationContext();
        this.b = u6lVar;
        this.c = u6lVar2;
        this.d = cls;
    }

    @Override // defpackage.u6l
    public final s6l a(Object obj, int i, int i2, bbo bboVar) {
        Uri uri = (Uri) obj;
        return new s6l(new jgn(uri), new btr(this.a, this.b, this.c, uri, i, i2, bboVar, this.d));
    }

    @Override // defpackage.u6l
    public final boolean b(Object obj) {
        return Build.VERSION.SDK_INT >= 29 && s9j.F((Uri) obj);
    }
}
