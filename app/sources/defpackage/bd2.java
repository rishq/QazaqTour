package defpackage;

import android.media.AudioFocusRequest;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bd2 {
    public final int a;
    public final xc2 b;
    public final Handler c;
    public final pc2 d;
    public final boolean e;
    public final AudioFocusRequest f;

    public bd2(int i, xc2 xc2Var, Handler handler, pc2 pc2Var, boolean z, boolean z2) {
        this.a = i;
        this.c = handler;
        this.d = pc2Var;
        this.e = z;
        this.b = xc2Var;
        this.f = new AudioFocusRequest.Builder(i).setAudioAttributes(pc2Var.a()).setWillPauseWhenDucked(z).setOnAudioFocusChangeListener(xc2Var, handler).setAcceptsDelayedFocusGain(z2).build();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bd2) {
            bd2 bd2Var = (bd2) obj;
            if (this.a == bd2Var.a && this.e == bd2Var.e && this.b == bd2Var.b && this.c.equals(bd2Var.c) && Objects.equals(this.d, bd2Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), this.b, this.c, this.d, Boolean.valueOf(this.e));
    }
}
