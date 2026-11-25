package defpackage;

import android.app.Application;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ft3 {
    public final Application a;

    public ft3(Application application) {
        this.a = application;
    }

    public final File a(String str) {
        str.getClass();
        File file = new File(this.a.getCacheDir().getAbsolutePath(), str);
        file.mkdirs();
        return file;
    }
}
