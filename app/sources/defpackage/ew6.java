package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ew6 implements eor {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ ew6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.eor
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return new rt60((Context) ((ew6) obj).b, new qyx((byte) 5), new qyx((byte) 4));
            case 1:
                String packageName = ((Context) ((ew6) obj).b).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                k530.j("Cannot return null from a non-@Nullable @Provides method");
                return null;
            case 2:
                return new mwu((Context) ((ew6) obj).b, ((Integer) szr.c.get()).intValue(), "com.google.android.datatransport.events");
            default:
                return (Context) obj;
        }
    }
}
