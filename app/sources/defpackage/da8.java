package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.io.File;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class da8 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Context c;

    public /* synthetic */ da8(ea8 ea8Var, Context context) {
        this.b = (byte) 1;
        this.c = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                return al6.B0(context, "settings_store");
            case 1:
                String str = oqp.c;
                context.getClass();
                String absolutePath = a930.B(context, "user.pb").getAbsolutePath();
                absolutePath.getClass();
                return pk5.E(absolutePath, false);
            default:
                Bitmap.Config[] configArr = i.a;
                File cacheDir = context.getCacheDir();
                if (cacheDir != null) {
                    cacheDir.mkdirs();
                    return cacheDir;
                }
                k530.f("cacheDir == null");
                return null;
        }
    }

    public /* synthetic */ da8(Context context, byte b) {
        this.b = b;
        this.c = context;
    }
}
