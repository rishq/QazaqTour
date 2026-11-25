package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ueo {
    public final weo a;

    public ueo(int i, Surface surface) {
        if (Build.VERSION.SDK_INT >= 33) {
            this.a = new xeo(new OutputConfiguration(i, surface));
        } else {
            this.a = new weo(new veo(new OutputConfiguration(i, surface)));
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ueo)) {
            return false;
        }
        return this.a.equals(((ueo) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public ueo(weo weoVar) {
        this.a = weoVar;
    }
}
