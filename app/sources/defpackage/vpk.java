package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
import androidx.media3.exoplayer.ExoPlaybackException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vpk implements Handler.Callback {
    public final Handler b;
    public final /* synthetic */ wpk c;

    public vpk(wpk wpkVar, gpk gpkVar) {
        this.c = wpkVar;
        Handler handlerQ = va20.q(this);
        this.b = handlerQ;
        gpkVar.F(this, handlerQ);
    }

    public final void a(long j) {
        Surface surface;
        wpk wpkVar = this.c;
        vd2 vd2Var = wpkVar.h2;
        if (this != wpkVar.V2 || wpkVar.M == null) {
            return;
        }
        if (j == Long.MAX_VALUE) {
            wpkVar.R1 = true;
            return;
        }
        try {
            wpkVar.F0(j);
            pi20 pi20Var = wpkVar.Q2;
            if (!pi20Var.equals(pi20.d) && !pi20Var.equals(wpkVar.R2)) {
                wpkVar.R2 = pi20Var;
                vd2Var.b(pi20Var);
            }
            wpkVar.T1.f++;
            oh20 oh20Var = wpkVar.k2;
            boolean z = oh20Var.e != 3;
            oh20Var.e = 3;
            oh20Var.k.getClass();
            oh20Var.g = va20.Q(SystemClock.elapsedRealtime());
            if (z && (surface = wpkVar.A2) != null) {
                Handler handler = vd2Var.a;
                if (handler != null) {
                    handler.post(new li((Object) vd2Var, (Object) surface, SystemClock.elapsedRealtime(), (byte) 5));
                }
                wpkVar.D2 = true;
            }
            wpkVar.k0(j);
        } catch (ExoPlaybackException e) {
            wpkVar.S1 = e;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        String str = va20.a;
        a(((((long) i) & 4294967295L) << 32) | (4294967295L & ((long) i2)));
        return true;
    }
}
