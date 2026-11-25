package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jgj implements zgj {
    public static final jgj b = new jgj();
    public final sgj a = sgj.INFO;

    @Override // defpackage.zgj
    public final void debug(String str) {
        if (this.a.compareTo(sgj.DEBUG) <= 0) {
            Log.d("Amplitude", str);
        }
    }

    @Override // defpackage.zgj
    public final void error(String str) {
        if (this.a.compareTo(sgj.ERROR) <= 0) {
            Log.e("Amplitude", str);
        }
    }

    @Override // defpackage.zgj
    public final void warn(String str) {
        str.getClass();
        if (this.a.compareTo(sgj.WARN) <= 0) {
            Log.w("Amplitude", str);
        }
    }
}
