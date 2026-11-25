package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import android.util.Log;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.ExoTimeoutException;
import com.google.android.gms.tasks.Task;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dx9 implements ux9, x3e, vo00, t3e, vpi, etg, wk6, b5o, f7c {
    public final /* synthetic */ byte b;

    public /* synthetic */ dx9(n030 n030Var) {
        this.b = (byte) 6;
    }

    public static /* bridge */ /* synthetic */ DynamicRangeProfiles f(Object obj) {
        return (DynamicRangeProfiles) obj;
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        switch (this.b) {
            case 3:
                Throwable th = (Throwable) obj;
                th.getClass();
                return new myi(th);
            case 6:
                String strE = rrv.b.e((qrv) obj);
                strE.getClass();
                Log.d("EventGDTLogger", "Session Event: ".concat(strE));
                byte[] bytes = strE.getBytes(Charsets.UTF_8);
                bytes.getClass();
                return bytes;
            default:
                return new cl8((h3y) obj);
        }
    }

    @Override // defpackage.etg
    public i3 b(st2 st2Var, h1v h1vVar, g1v g1vVar) {
        switch (this.b) {
            case 15:
                return new l5c(st2Var, g1vVar);
            default:
                return new n5c(st2Var, g1vVar);
        }
    }

    @Override // defpackage.f7c
    public c7c[] c() {
        return new c7c[]{new r5d()};
    }

    @Override // defpackage.ux9
    public float d(float f) {
        if (f < 0.36363637f) {
            return 7.5625f * f * f;
        }
        if (f < 0.72727275f) {
            float f2 = f - 0.54545456f;
            return h18.a(f2, 7.5625f, f2, 0.75f);
        }
        if (f < 0.90909094f) {
            float f3 = f - 0.8181818f;
            return h18.a(f3, 7.5625f, f3, 0.9375f);
        }
        float f4 = f - 0.95454544f;
        return h18.a(f4, 7.5625f, f4, 0.984375f);
    }

    @Override // defpackage.vpi
    public void invoke(Object obj) {
        xhq xhqVar = (xhq) obj;
        switch (this.b) {
            case 10:
                xhqVar.w(new ExoPlaybackException(2, new ExoTimeoutException("Player release timed out."), 1003));
                break;
            default:
                xhqVar.n();
                break;
        }
    }

    @Override // defpackage.wk6
    public Object l(Task task) {
        return 403;
    }

    @Override // defpackage.b5o
    public void p(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    public /* synthetic */ dx9(byte b) {
        this.b = b;
    }
}
