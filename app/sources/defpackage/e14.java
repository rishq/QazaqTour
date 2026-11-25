package defpackage;

import android.animation.Animator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.threading.AnimationThreadController;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class e14 extends ValueAnimator {
    public static final ScreenCoordinate n = new ScreenCoordinate(0.0d, 0.0d);
    public final TypeEvaluator b;
    public String c;
    public final Object d;
    public final Object[] e;
    public boolean f;
    public n04 g;
    public t04 h;
    public final CopyOnWriteArraySet i;
    public final CopyOnWriteArraySet j;
    public boolean k;
    public boolean l;
    public boolean m;

    public e14(TypeEvaluator typeEvaluator, f14 f14Var) {
        typeEvaluator.getClass();
        this.b = typeEvaluator;
        this.c = f14Var.c;
        this.d = f14Var.b;
        Object[] objArr = f14Var.a;
        this.e = objArr;
        this.i = new CopyOnWriteArraySet();
        this.j = new CopyOnWriteArraySet();
        Object obj = objArr[0];
        setObjectValues(obj, obj);
        super.setEvaluator(typeEvaluator);
    }

    @Override // android.animation.Animator
    public final void addListener(Animator.AnimatorListener animatorListener) {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new b14(this, animatorListener));
    }

    @Override // android.animation.ValueAnimator
    public final void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new c14(this, animatorUpdateListener));
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new d14(this, (byte) 0));
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        if (getDuration() == 0 && getStartDelay() == 0) {
            Object objJ = w52.J(this.e);
            objJ.getClass();
            return objJ;
        }
        Object animatedValue = super.getAnimatedValue();
        animatedValue.getClass();
        return animatedValue;
    }

    public final void i(t04 t04Var) {
        super.removeAllListeners();
        this.f = true;
        this.h = t04Var;
        super.addListener(t04Var);
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            super.addListener((Animator.AnimatorListener) it.next());
        }
    }

    public final void j(n04 n04Var) {
        super.removeAllUpdateListeners();
        this.g = n04Var;
        super.addUpdateListener(n04Var);
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            super.addUpdateListener((ValueAnimator.AnimatorUpdateListener) it.next());
        }
    }

    public abstract g14 k();

    public final void l() {
        super.removeListener(this.h);
        this.h = null;
        this.f = false;
    }

    public final void m() {
        super.removeUpdateListener(this.g);
        this.g = null;
    }

    public Object[] n(Object obj) {
        obj.getClass();
        Object[] objArr = this.e;
        int length = objArr.length + 1;
        Object[] objArr2 = new Object[length];
        int i = 0;
        while (i < length) {
            objArr2[i] = i == 0 ? obj : objArr[i - 1];
            i++;
        }
        return objArr2;
    }

    @Override // android.animation.Animator
    public final void removeAllListeners() {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new q04(this, (byte) 2));
    }

    @Override // android.animation.ValueAnimator
    public final void removeAllUpdateListeners() {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new q04(this, (byte) 3));
    }

    @Override // android.animation.Animator
    public final void removeListener(Animator.AnimatorListener animatorListener) {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new b14(animatorListener, this));
    }

    @Override // android.animation.ValueAnimator
    public final void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new c14(animatorUpdateListener, this));
    }

    @Override // android.animation.ValueAnimator
    public final void setObjectValues(Object... objArr) {
        objArr.getClass();
        super.setObjectValues(Arrays.copyOf(objArr, objArr.length));
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void start() {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new d14(this, (byte) 1));
    }
}
