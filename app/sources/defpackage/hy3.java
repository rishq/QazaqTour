package defpackage;

import android.util.ArrayMap;
import java.util.HashSet;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hy3 extends p14 {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Object c;

    public hy3(tw3 tw3Var, i34 i34Var) {
        this.b = tw3Var;
        this.c = i34Var;
    }

    @Override // defpackage.p14
    public void a(int i) {
        switch (this.a) {
            case 0:
                for (p14 p14Var : (HashSet) this.b) {
                    try {
                        ((Executor) ((ArrayMap) this.c).get(p14Var)).execute(new ci1(p14Var, i, (byte) 2));
                    } catch (RejectedExecutionException e) {
                        chj.G("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCancelled.", e);
                    }
                }
                break;
        }
    }

    @Override // defpackage.p14
    public final void b(int i, b24 b24Var) {
        switch (this.a) {
            case 0:
                for (p14 p14Var : (HashSet) this.b) {
                    try {
                        ((Executor) ((ArrayMap) this.c).get(p14Var)).execute(new gy3(p14Var, i, b24Var, (byte) 1));
                    } catch (RejectedExecutionException e) {
                        chj.G("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCompleted.", e);
                    }
                }
                break;
            default:
                ((tw3) this.b).a(null);
                ((i34) this.c).l(this);
                break;
        }
    }

    @Override // defpackage.p14
    public void c(int i, kx50 kx50Var) {
        switch (this.a) {
            case 0:
                for (p14 p14Var : (HashSet) this.b) {
                    try {
                        ((Executor) ((ArrayMap) this.c).get(p14Var)).execute(new gy3(p14Var, i, kx50Var, (byte) 0));
                    } catch (RejectedExecutionException e) {
                        chj.G("Camera2CameraControlImp", "Executor rejected to invoke onCaptureFailed.", e);
                    }
                }
                break;
        }
    }

    public /* synthetic */ hy3() {
    }
}
