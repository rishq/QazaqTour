package defpackage;

import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import com.mapbox.maps.threading.AnimationThreadController;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class npr extends ValueAnimator {
    public static final LinearInterpolator f = new LinearInterpolator();
    public Function1 b;
    public final ValueAnimator c;
    public t9j d;
    public boolean e;

    public npr(TypeEvaluator typeEvaluator) {
        setObjectValues(new Object[0]);
        super.setEvaluator(typeEvaluator);
        super.addUpdateListener(new n04(this, (byte) 3));
        setDuration(1000L);
        setInterpolator(f);
        ValueAnimator valueAnimatorClone = clone();
        this.c = valueAnimatorClone;
        valueAnimatorClone.setDuration(getDuration());
    }

    public final void a(Object[] objArr, Function1 function1) {
        b();
        if (function1 == null) {
            setObjectValues(Arrays.copyOf(objArr, objArr.length));
            AnimationThreadController.INSTANCE.postOnAnimatorThread(new mpr(this, (byte) 0));
        } else {
            ValueAnimator valueAnimator = this.c;
            function1.invoke(valueAnimator);
            valueAnimator.setObjectValues(Arrays.copyOf(objArr, objArr.length));
            AnimationThreadController.INSTANCE.postOnAnimatorThread(new mpr(this, (byte) 1));
        }
    }

    public final void b() {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new mpr(this, (byte) 2));
    }

    public abstract void c(Object obj, float f2);

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final ValueAnimator clone() {
        ValueAnimator valueAnimatorClone = super.clone();
        valueAnimatorClone.getClass();
        return valueAnimatorClone;
    }

    @Override // android.animation.ValueAnimator
    public final void setObjectValues(Object... objArr) {
        objArr.getClass();
        super.setObjectValues(Arrays.copyOf(objArr, objArr.length));
    }
}
