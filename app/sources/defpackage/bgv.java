package defpackage;

import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bgv {
    public static final mfv a = e3o.p;

    public static final mfv a() {
        return a;
    }

    public static final boolean b(msq msqVar) {
        MotionEvent motionEventA;
        List list = msqVar.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((ssq) list.get(i)).i != 2) {
                MotionEvent motionEventA2 = msqVar.a();
                if ((motionEventA2 == null || !motionEventA2.isFromSource(8194)) && ((motionEventA = msqVar.a()) == null || !motionEventA.isFromSource(1048584))) {
                    return false;
                }
            }
        }
        return true;
    }
}
