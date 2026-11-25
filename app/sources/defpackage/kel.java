package defpackage;

import android.graphics.PointF;
import android.view.MotionEvent;
import com.mapbox.maps.ScreenCoordinate;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kel extends jel {
    public short p;
    public float q;
    public boolean r;
    public boolean s;
    public int t;

    @Override // defpackage.jel, defpackage.h33
    public final boolean a(MotionEvent motionEvent) {
        super.a(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        boolean z = false;
        boolean z2 = true;
        if (actionMasked == 1) {
            if (b(4)) {
                ble bleVar = (ble) this.h;
                int i = this.t;
                bleVar.getClass();
                fle fleVar = bleVar.a;
                if (fleVar.V.i && i == 2) {
                    m04 m04Var = fleVar.l;
                    if (m04Var == null) {
                        Intrinsics.l("cameraAnimationsPlugin");
                        throw null;
                    }
                    ((z04) m04Var).a(CollectionsKt.M0(fleVar.m));
                    ScreenCoordinate screenCoordinate = fleVar.V.k;
                    if (screenCoordinate != null) {
                        fleVar.l(false, screenCoordinate);
                    } else {
                        PointF pointF = this.n;
                        fleVar.l(false, new ScreenCoordinate(pointF.x, pointF.y));
                    }
                    z = true;
                }
            }
            g();
            return z;
        }
        if (actionMasked != 2) {
            if (actionMasked == 5) {
                if (this.s) {
                    this.r = true;
                }
                this.t = this.l.size();
                return false;
            }
            if (actionMasked == 6) {
                this.s = true;
                return false;
            }
        } else if (!this.r) {
            for (iel ielVar : this.m.values()) {
                float fAbs = Math.abs(ielVar.a() - ielVar.d());
                float fAbs2 = Math.abs(ielVar.c() - ielVar.e());
                float f = this.q;
                boolean z3 = fAbs > f || fAbs2 > f;
                this.r = z3;
                if (z3) {
                    this.r = z2;
                    return false;
                }
            }
            z2 = false;
            this.r = z2;
            return false;
        }
        return false;
    }

    @Override // defpackage.jel, defpackage.h33
    public final boolean b(int i) {
        return this.t > 1 && !this.r && this.f < ((long) this.p) && super.b(4);
    }

    @Override // defpackage.jel
    public final void g() {
        this.t = 0;
        this.r = false;
        this.s = false;
    }
}
