package defpackage;

import android.media.AudioAttributes;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pc2 {
    public static final pc2 c = new pc2(0);
    public final byte a;
    public AudioAttributes b;

    static {
        cy3.p(0, 1, 2, 3, 4);
        va20.L(5);
        va20.L(6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public pc2(int i) {
        this.a = i;
    }

    public final AudioAttributes a() {
        AudioAttributes audioAttributes = this.b;
        if (audioAttributes != null) {
            return audioAttributes;
        }
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.a).setFlags(0).setUsage(1);
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            j61.p0(usage);
            j61.u0(usage);
        }
        if (i >= 32) {
            oc2.b(usage);
            oc2.a(usage);
        }
        AudioAttributes audioAttributesBuild = usage.build();
        this.b = audioAttributesBuild;
        return audioAttributesBuild;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && pc2.class == obj.getClass() && this.a == ((pc2) obj).a;
    }

    public final int hashCode() {
        return ((((((527 + this.a) * 961) + 1) * 31) + 1) * 29791) + 1;
    }
}
