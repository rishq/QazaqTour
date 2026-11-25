package defpackage;

import android.os.StatFs;
import ch.qos.logback.core.rolling.SizeBasedTriggeringPolicy;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ih9 {
    public oqp a;
    public final qdh b = mxc.b;
    public double c = 0.02d;
    public final yn8 d;

    public ih9() {
        pi9 pi9Var = pi9.a;
        this.d = yn8.b;
    }

    public final s1s a() {
        long jF;
        oqp oqpVar = this.a;
        if (oqpVar == null) {
            k530.f("directory == null");
            return null;
        }
        if (this.c > 0.0d) {
            try {
                File file = oqpVar.toFile();
                file.mkdir();
                StatFs statFs = new StatFs(file.getAbsolutePath());
                jF = ixr.f((long) (this.c * statFs.getBlockCountLong() * statFs.getBlockSizeLong()), SizeBasedTriggeringPolicy.DEFAULT_MAX_FILE_SIZE, 262144000L);
            } catch (Exception unused) {
                jF = SizeBasedTriggeringPolicy.DEFAULT_MAX_FILE_SIZE;
            }
        } else {
            jF = 0;
        }
        return new s1s(jF, this.d, this.b, oqpVar);
    }
}
