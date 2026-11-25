package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.KeyEvent;
import android.widget.ImageButton;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.constraintlayout.widget.ConstraintLayout;
import co.datadome.sdk.ChallengeActivity;
import com.mapbox.common.LifecycleUtils;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pd2 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pd2(j3h j3hVar, IOException iOException, boolean z) {
        this.b = (byte) 5;
        this.d = j3hVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.b) {
            case 0:
                vd2 vd2Var = (vd2) this.d;
                boolean z = this.c;
                g2b g2bVar = vd2Var.b;
                String str = va20.a;
                m2b m2bVar = g2bVar.b;
                if (m2bVar.c0 == z) {
                    return;
                }
                m2bVar.c0 = z;
                m2bVar.m.f(23, new z1b(z, (byte) 1));
                return;
            case 1:
                ay3 ay3Var = (ay3) this.d;
                boolean z2 = this.c;
                if (ay3Var.a == z2) {
                    return;
                }
                ay3Var.a = z2;
                if (!z2) {
                    CameraControl$OperationCanceledException cameraControl$OperationCanceledException = new CameraControl$OperationCanceledException("The camera control has became inactive.");
                    tw3 tw3Var = (tw3) ay3Var.g;
                    if (tw3Var != null) {
                        tw3Var.b(cameraControl$OperationCanceledException);
                        ay3Var.g = null;
                        return;
                    }
                    return;
                }
                if (ay3Var.b) {
                    ky3 ky3Var = (ky3) ay3Var.c;
                    tw3 tw3Var2 = new tw3();
                    tw3Var2.c = new k8t();
                    ww3 ww3Var = new ww3(tw3Var2);
                    tw3Var2.b = ww3Var;
                    tw3Var2.a = cy3.class;
                    try {
                        ky3Var.c.execute(new dy3(ky3Var, tw3Var2, b));
                        tw3Var2.a = "updateSessionConfigAsync";
                        break;
                    } catch (Exception e) {
                        ww3Var.a(e);
                    }
                    k4q.U(ww3Var).k(new a7(ay3Var, (byte) 15), (dmv) ay3Var.d);
                    ay3Var.b = false;
                    return;
                }
                return;
            case 2:
                bz3 bz3Var = (bz3) this.d;
                boolean z3 = this.c;
                bz3Var.I = z3;
                if (z3) {
                    if (bz3Var.f == xy3.PENDING_OPEN || bz3Var.f == xy3.OPENING_WITH_ERROR) {
                        bz3Var.I(false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                boolean z4 = this.c;
                ChallengeActivity challengeActivity = (ChallengeActivity) this.d;
                dgh[] dghVarArr = ChallengeActivity.n;
                if (z4) {
                    challengeActivity.overridePendingTransition(0, 0);
                }
                i94 i94Var = challengeActivity.c;
                if (i94Var == null) {
                    Intrinsics.l("binding");
                    throw null;
                }
                ((ConstraintLayout) i94Var.b).setAlpha(z4 ? 0.0f : 1.0f);
                challengeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(z4 ? 0 : -1));
                return;
            case 4:
                LifecycleUtils.hasServiceRunningInForeground$lambda$15$lambda$14$lambda$13((Function1) this.d, this.c);
                return;
            case 5:
                j3h j3hVar = (j3h) this.d;
                boolean z5 = this.c;
                xp30 xp30Var = (xp30) ((vl40) j3hVar.c).g;
                xp30Var.getClass();
                ivf ivfVar = (ivf) xp30Var.b;
                ln1.F(ivfVar.c);
                if (z5 && ((sfg) ivfVar.k) == null) {
                    ivfVar.m();
                    return;
                }
                return;
            default:
                boolean z6 = this.c;
                ImageButton imageButton = (ImageButton) this.d;
                if (z6) {
                    return;
                }
                imageButton.setVisibility(4);
                return;
        }
    }

    public /* synthetic */ pd2(Object obj, boolean z, byte b) {
        this.b = b;
        this.d = obj;
        this.c = z;
    }

    public /* synthetic */ pd2(boolean z, KeyEvent.Callback callback, byte b) {
        this.b = b;
        this.c = z;
        this.d = callback;
    }
}
