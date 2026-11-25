package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import com.mapbox.maps.PlatformEventInfo;
import com.mapbox.maps.PlatformEventType;
import com.mapbox.maps.ScreenCoordinate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hcl extends mir {
    public static final HashSet y;
    public PointF v;
    public boolean w;
    public final HashMap x;

    static {
        HashSet hashSet = new HashSet();
        y = hashSet;
        hashSet.add(13);
    }

    public hcl(Context context, dr5 dr5Var) {
        super(context, dr5Var);
        this.x = new HashMap();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    @Override // defpackage.mir, defpackage.jel, defpackage.h33
    public final boolean a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        HashMap map = this.x;
        if (actionMasked == 0) {
            this.w = true;
            map.put(Integer.valueOf(motionEvent.getPointerId(motionEvent.getActionIndex())), new fcl(motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex())));
        } else if (actionMasked == 1 || actionMasked == 3) {
            map.clear();
        } else if (actionMasked == 5) {
            this.w = true;
            map.put(Integer.valueOf(motionEvent.getPointerId(motionEvent.getActionIndex())), new fcl(motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex())));
        } else if (actionMasked == 6) {
            this.w = true;
            map.remove(Integer.valueOf(motionEvent.getPointerId(motionEvent.getActionIndex())));
        }
        return super.a(motionEvent);
    }

    @Override // defpackage.jel, defpackage.h33
    public final boolean b(int i) {
        if (!super.b(13)) {
            return false;
        }
        Iterator it = this.x.values().iterator();
        if (!it.hasNext()) {
            return false;
        }
        fcl fclVar = (fcl) it.next();
        return Math.abs(fclVar.b()) >= 0.0f || Math.abs(fclVar.c()) >= 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0081  */
    @Override // defpackage.jel
    public final boolean c() {
        for (Integer num : this.l) {
            int iIntValue = num.intValue();
            fcl fclVar = (fcl) this.x.get(num);
            MotionEvent motionEvent = this.d;
            float x = motionEvent.getX(motionEvent.findPointerIndex(iIntValue));
            MotionEvent motionEvent2 = this.d;
            fclVar.a(x, motionEvent2.getY(motionEvent2.findPointerIndex(iIntValue)));
        }
        if (this.q) {
            PointF pointF = this.n;
            PointF pointF2 = this.v;
            float f = pointF2.x - pointF.x;
            float f2 = pointF2.y - pointF.y;
            this.v = pointF;
            if (!this.w) {
                ((wke) this.h).a(this, f, f2);
                return false;
            }
            this.w = false;
            ((wke) this.h).a(this, 0.0f, 0.0f);
            return false;
        }
        if (b(13)) {
            wke wkeVar = (wke) this.h;
            wkeVar.getClass();
            hcl hclVar = wkeVar.a;
            if (hclVar == null) {
                wkeVar.a = this;
            } else {
                if (hclVar == null) {
                    Intrinsics.l("detector");
                    throw null;
                }
                if (hclVar != this) {
                    wkeVar.a = this;
                }
            }
            fle fleVar = wkeVar.b;
            if (fleVar.V.d) {
                l0k l0kVarK = fleVar.k();
                PlatformEventType platformEventType = PlatformEventType.DRAG_BEGIN;
                PointF pointF3 = this.n;
                l0kVarK.dispatch(new PlatformEventInfo(platformEventType, new ScreenCoordinate(pointF3.x, pointF3.y)));
                h();
                this.v = this.n;
                this.w = false;
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.jel
    public final int d() {
        return 1;
    }

    @Override // defpackage.mir
    public final void i() {
        super.i();
        wke wkeVar = (wke) this.h;
        wkeVar.getClass();
        l0k l0kVarK = wkeVar.b.k();
        PlatformEventType platformEventType = PlatformEventType.DRAG_END;
        PointF pointF = this.n;
        l0kVarK.dispatch(new PlatformEventInfo(platformEventType, new ScreenCoordinate(pointF.x, pointF.y)));
    }
}
