package defpackage;

import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class iaw extends mir {
    public static final HashSet y;
    public float v;
    public float w;
    public float x;

    static {
        HashSet hashSet = new HashSet();
        y = hashSet;
        hashSet.add(14);
    }

    @Override // defpackage.jel, defpackage.h33
    public final boolean b(int i) {
        return Math.abs(this.x) >= this.w && super.b(14);
    }

    @Override // defpackage.jel
    public final boolean c() {
        MotionEvent motionEvent = this.e;
        ArrayList arrayList = this.l;
        float x = motionEvent.getX(motionEvent.findPointerIndex(((Integer) arrayList.get(0)).intValue()));
        MotionEvent motionEvent2 = this.e;
        float x2 = (motionEvent2.getX(motionEvent2.findPointerIndex(((Integer) arrayList.get(1)).intValue())) + x) / 2.0f;
        MotionEvent motionEvent3 = this.d;
        float x3 = motionEvent3.getX(motionEvent3.findPointerIndex(((Integer) arrayList.get(0)).intValue()));
        MotionEvent motionEvent4 = this.d;
        float x4 = ((motionEvent4.getX(motionEvent4.findPointerIndex(((Integer) arrayList.get(1)).intValue())) + x3) / 2.0f) - x2;
        this.x += x4;
        if (this.q && x4 != 0.0f) {
            fbu.u(this.h);
            throw null;
        }
        if (!b(14)) {
            return false;
        }
        fbu.u(this.h);
        throw null;
    }

    @Override // defpackage.jel
    public final boolean e() {
        if (!super.e()) {
            ArrayList arrayList = this.l;
            iel ielVar = (iel) this.m.get(new lsq((Integer) arrayList.get(0), (Integer) arrayList.get(1)));
            if (Math.abs(Math.toDegrees(Math.abs(Math.atan2(ielVar.c(), ielVar.a()))) - 90.0d) <= this.v) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.jel
    public final void g() {
        this.x = 0.0f;
    }

    @Override // defpackage.mir
    public final void i() {
        super.i();
        fbu.u(this.h);
        throw null;
    }

    @Override // defpackage.mir
    public final HashSet j() {
        return y;
    }
}
