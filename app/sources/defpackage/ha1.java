package defpackage;

import android.os.Build;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ha1 implements zj20 {
    public final ViewConfiguration a;

    public ha1(ViewConfiguration viewConfiguration) {
        this.a = viewConfiguration;
    }

    @Override // defpackage.zj20
    public final long a() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // defpackage.zj20
    public final long b() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // defpackage.zj20
    public final float c() {
        return this.a.getScaledMinimumFlingVelocity();
    }

    @Override // defpackage.zj20
    public final float d() {
        if (Build.VERSION.SDK_INT >= 34) {
            return n7.j(this.a);
        }
        return 2.0f;
    }

    @Override // defpackage.zj20
    public final float f() {
        return this.a.getScaledMaximumFlingVelocity();
    }

    @Override // defpackage.zj20
    public final float g() {
        return this.a.getScaledTouchSlop();
    }

    @Override // defpackage.zj20
    public final float h() {
        if (Build.VERSION.SDK_INT >= 34) {
            return n7.i(this.a);
        }
        return 16.0f;
    }
}
