package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class si40 {
    public static int a(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }

    public static void b(h7g h7gVar, Throwable th, String str) {
        vl40.e((Context) ngn.E3(h7gVar)).d(th, str, ((Double) lc40.f.e()).floatValue());
    }

    public static boolean c(byte b) {
        return b > -65;
    }

    public static int d(Object obj) {
        return a(obj == null ? 0 : obj.hashCode());
    }
}
