package defpackage;

import androidx.compose.runtime.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yth {
    public final float a;
    public final int b;
    public final uhl c;
    public final uhl d;
    public final fqw e;

    public yth(int i, float f) {
        this.a = f;
        this.b = i;
        vlf vlfVar = vlf.t;
        this.c = b.d(null, vlfVar);
        this.d = b.d(Boolean.FALSE, vlfVar);
        this.e = b.a(0.0f);
    }

    public final boolean a(int i) {
        Integer num = (Integer) ((nqw) this.c).getValue();
        return num != null && i == num.intValue() && ((Boolean) ((nqw) this.d).getValue()).booleanValue();
    }
}
