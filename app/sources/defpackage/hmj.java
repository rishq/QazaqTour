package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hmj {
    public final elj a;
    public final Throwable b;

    public hmj(elj eljVar) {
        this.a = eljVar;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hmj)) {
            return false;
        }
        hmj hmjVar = (hmj) obj;
        elj eljVar = this.a;
        if (eljVar != null && eljVar == hmjVar.a) {
            return true;
        }
        Throwable th = this.b;
        if (th == null || hmjVar.b == null) {
            return false;
        }
        return th.toString().equals(th.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public hmj(Throwable th) {
        this.b = th;
        this.a = null;
    }
}
