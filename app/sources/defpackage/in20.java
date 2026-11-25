package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class in20 extends mn20 {
    public final /* synthetic */ byte k;

    @Override // defpackage.mn20
    public final boolean d(float f, long j, dhh dhhVar, View view) {
        switch (this.k) {
            case 0:
                view.setAlpha(b(f, j, dhhVar, view));
                break;
            case 1:
                view.setElevation(b(f, j, dhhVar, view));
                break;
            case 2:
                view.setRotation(b(f, j, dhhVar, view));
                break;
            case 3:
                view.setRotationX(b(f, j, dhhVar, view));
                break;
            case 4:
                view.setRotationY(b(f, j, dhhVar, view));
                break;
            case 5:
                view.setScaleX(b(f, j, dhhVar, view));
                break;
            case 6:
                view.setScaleY(b(f, j, dhhVar, view));
                break;
            case 7:
                view.setTranslationX(b(f, j, dhhVar, view));
                break;
            case 8:
                view.setTranslationY(b(f, j, dhhVar, view));
                break;
            default:
                view.setTranslationZ(b(f, j, dhhVar, view));
                break;
        }
        return this.h;
    }
}
