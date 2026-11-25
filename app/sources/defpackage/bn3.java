package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bn3 {
    public static final bn3 a = new bn3();
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;

    static {
        int i = Build.VERSION.SDK_INT;
        b = i >= 30 ? an3.a.a(30) : 0;
        c = i >= 30 ? an3.a.a(31) : 0;
        d = i >= 30 ? an3.a.a(33) : 0;
        e = i >= 30 ? an3.a.a(1000000) : 0;
    }

    private bn3() {
    }

    public static final boolean a() {
        return Build.VERSION.SDK_INT >= 36 && zm3.a() >= 3600001;
    }
}
