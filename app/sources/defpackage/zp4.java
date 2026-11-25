package defpackage;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import ch.qos.logback.classic.Level;
import java.lang.ref.WeakReference;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zp4 {
    public final WeakReference a;

    public zp4(View view) {
        this.a = new WeakReference(view);
        if (!view.hasOnClickListeners()) {
            view.setOnClickListener(new xp4());
        }
        view.setOnTouchListener(new View.OnTouchListener() { // from class: yp4
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                ObjectAnimator duration;
                WeakReference weakReference = this.b.a;
                int action = motionEvent.getAction();
                if (action == 0) {
                    PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 1.0f, 0.96f);
                    PropertyValuesHolder propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 1.0f, 0.96f);
                    View view3 = (View) weakReference.get();
                    duration = view3 != null ? ObjectAnimator.ofPropertyValuesHolder(view3, propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2).setDuration(200L) : null;
                    if (duration == null) {
                        return false;
                    }
                    duration.start();
                    return false;
                }
                if (action != 1 && action != 3) {
                    return false;
                }
                PropertyValuesHolder propertyValuesHolderOfFloat3 = PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 0.96f, 1.0f);
                PropertyValuesHolder propertyValuesHolderOfFloat4 = PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 0.96f, 1.0f);
                View view4 = (View) weakReference.get();
                duration = view4 != null ? ObjectAnimator.ofPropertyValuesHolder(view4, propertyValuesHolderOfFloat3, propertyValuesHolderOfFloat4).setDuration(200L) : null;
                if (duration == null) {
                    return false;
                }
                duration.start();
                return false;
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(yk6 yk6Var) {
        fa8 fa8Var;
        if (yk6Var instanceof fa8) {
            fa8Var = (fa8) yk6Var;
            int i = fa8Var.j;
            if ((i & Level.ALL_INT) != 0) {
                fa8Var.j = i - Level.ALL_INT;
            } else {
                fa8Var = new fa8(this, yk6Var);
            }
        } else {
            fa8Var = new fa8(this, yk6Var);
        }
        Object obj = fa8Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = fa8Var.j;
        if (i2 == 0) {
            hzg.W(obj);
            Context context = (Context) this.a.get();
            if (context == null) {
                return Unit.a;
            }
            k98 k98VarA = l98.a(context);
            tr1 tr1Var = new tr1((byte) 28);
            fa8Var.j = 1;
            if (k98VarA.a(tr1Var, fa8Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    public zp4(Context context) {
        this.a = new WeakReference(context);
    }
}
