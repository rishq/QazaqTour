package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oiq extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kiq b;
    public final /* synthetic */ piq c;

    public /* synthetic */ oiq(piq piqVar, kiq kiqVar, byte b) {
        this.a = b;
        this.c = piqVar;
        this.b = kiqVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kiq kiqVar = this.b;
        piq piqVar = this.c;
        switch (b) {
            case 0:
                piqVar.i(1);
                if (piqVar.C) {
                    kiqVar.post(piqVar.t);
                    piqVar.C = false;
                }
                break;
            case 1:
                piqVar.i(2);
                if (piqVar.C) {
                    kiqVar.post(piqVar.t);
                    piqVar.C = false;
                }
                break;
            default:
                piqVar.i(2);
                if (piqVar.C) {
                    kiqVar.post(piqVar.t);
                    piqVar.C = false;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        piq piqVar = this.c;
        switch (b) {
            case 0:
                piqVar.i(3);
                break;
            case 1:
                piqVar.i(3);
                break;
            default:
                piqVar.i(3);
                break;
        }
    }
}
