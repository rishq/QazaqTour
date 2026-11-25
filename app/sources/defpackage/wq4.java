package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wq4 {
    public static final boolean a;

    static {
        a = Build.VERSION.SDK_INT < 29;
    }

    public static o7l a(o7l o7lVar, float f) {
        owt owtVar = pwt.a;
        boolean z = fp9.a(f, 0.0f) > 0;
        long j = q4f.a;
        o7lVar.getClass();
        owtVar.getClass();
        if (fp9.a(f, 0.0f) > 0) {
            o7lVar = o7lVar.d(new vq4(f, owtVar, z, j, j));
        }
        return z ? hzg.i(o7lVar, owtVar) : o7lVar;
    }
}
