package defpackage;

import android.animation.ValueAnimator;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.threading.AnimationThreadController;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class y04 extends unh implements Function0 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y04(boolean z, fqu fquVar, String str) {
        super(0);
        this.i = z;
        this.j = fquVar;
        this.k = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        Object obj = this.k;
        Object obj2 = this.j;
        boolean z = this.i;
        switch (b) {
            case 0:
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) obj2;
                for (ValueAnimator valueAnimator : valueAnimatorArr) {
                    if (!(valueAnimator instanceof e14)) {
                        MapboxLogger.logW("Mbgl-CameraManager", "All animators must be CameraAnimator's to be unregistered!");
                    } else {
                        AnimationThreadController.INSTANCE.postOnAnimatorThread(new x04(z, (e14) valueAnimator));
                    }
                    break;
                }
                HashSet hashSet = ((z04) obj).b;
                ArrayList arrayList = new ArrayList(valueAnimatorArr.length);
                for (ValueAnimator valueAnimator2 : valueAnimatorArr) {
                    valueAnimator2.getClass();
                    arrayList.add((e14) valueAnimator2);
                }
                hashSet.removeAll(arrayList);
                break;
            default:
                if (z) {
                    ((fqu) obj2).a.h((String) obj);
                }
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y04(ValueAnimator[] valueAnimatorArr, z04 z04Var, boolean z) {
        super(0);
        this.j = valueAnimatorArr;
        this.k = z04Var;
        this.i = z;
    }
}
