package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class t3o {
    public static final Logger a = Logger.getLogger("okio.Okio");

    public static final d82 a(File file) {
        file.getClass();
        return new d82(new FileInputStream(file), evy.d);
    }

    public static final d82 b(InputStream inputStream) {
        inputStream.getClass();
        return new d82(inputStream, new evy());
    }
}
