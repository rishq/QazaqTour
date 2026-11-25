package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class owc implements hih {
    public final boolean a;

    public owc(boolean z) {
        this.a = z;
    }

    @Override // defpackage.hih
    public final String a(Object obj, dbo dboVar) {
        File file = (File) obj;
        if (!this.a) {
            return file.getPath();
        }
        return file.getPath() + CoreConstants.COLON_CHAR + file.lastModified();
    }
}
