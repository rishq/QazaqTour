package defpackage;

import com.airbnb.lottie.LottieAnimationView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class alj implements fmj {
    public final /* synthetic */ byte a;
    public final WeakReference b;

    public alj(LottieAnimationView lottieAnimationView, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new WeakReference(lottieAnimationView);
                break;
            default:
                this.b = new WeakReference(lottieAnimationView);
                break;
        }
    }

    @Override // defpackage.fmj
    public final void onResult(Object obj) {
        byte b = this.a;
        WeakReference weakReference = this.b;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) weakReference.get();
                if (lottieAnimationView != null) {
                    int i = lottieAnimationView.h;
                    if (i != 0) {
                        lottieAnimationView.setImageResource(i);
                    }
                    fmj fmjVar = lottieAnimationView.g;
                    if (fmjVar == null) {
                        fmjVar = LottieAnimationView.r;
                    }
                    fmjVar.onResult(th);
                    break;
                }
                break;
            default:
                elj eljVar = (elj) obj;
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) weakReference.get();
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.setComposition(eljVar);
                    break;
                }
                break;
        }
    }
}
