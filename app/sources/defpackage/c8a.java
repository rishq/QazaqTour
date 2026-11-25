package defpackage;

import android.content.Context;
import java.io.File;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c8a implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ zt9 c;

    public /* synthetic */ c8a(zt9 zt9Var, byte b) {
        this.b = b;
        this.c = zt9Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        zt9 zt9Var = this.c;
        switch (b) {
            case 0:
                return ((Context) zt9Var.c).getCacheDir();
            case 1:
                File file = new File(((Context) zt9Var.c).getFilesDir(), "embrace");
                try {
                    file.mkdirs();
                    if (!file.exists()) {
                        file = null;
                    }
                } catch (SecurityException unused) {
                }
                if (file != null) {
                    return file;
                }
                Object value = ((v2y) zt9Var.f).getValue();
                value.getClass();
                return (File) value;
            case 2:
                return new File((File) ((v2y) zt9Var.g).getValue(), "embrace_crash_marker");
            default:
                return new File((File) ((v2y) zt9Var.g).getValue(), "embrace_crash_marker");
        }
    }
}
