package defpackage;

import android.webkit.MimeTypeMap;
import java.io.File;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kwc implements cvc {
    public final File a;

    public kwc(File file) {
        this.a = file;
    }

    @Override // defpackage.cvc
    public final Object a(Continuation continuation) {
        String str = oqp.c;
        File file = this.a;
        return new htw(new nwc(pk5.F(file), mxc.b, null, null), MimeTypeMap.getSingleton().getMimeTypeFromExtension(byc.i(file)), b98.DISK);
    }
}
