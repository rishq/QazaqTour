package defpackage;

import android.animation.TimeAnimator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bfr implements fjf {
    public final long a;
    public final Function0 b;
    public final Function1 c;
    public final Function2 d;
    public final long e;
    public final Function0 f;
    public TimeAnimator g;
    public boolean h = true;
    public double i;

    public bfr(long j, Function0 function0, Function1 function1, Function2 function2, long j2, Function0 function3) {
        this.a = j;
        this.b = function0;
        this.c = function1;
        this.d = function2;
        this.e = j2;
        this.f = function3;
    }

    @Override // defpackage.fjf
    public final void a() {
        TimeAnimator timeAnimator = this.g;
        if (timeAnimator != null) {
            timeAnimator.cancel();
        }
        this.g = null;
        this.i = 0.0d;
        this.h = true;
    }

    public final void b() {
        TimeAnimator timeAnimator = new TimeAnimator();
        timeAnimator.setTimeListener(new TimeAnimator.TimeListener() { // from class: yer
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator2, long j, long j2) {
                bfr bfrVar = this.a;
                double dDoubleValue = ((Number) bfrVar.c.invoke(new zer(j))).doubleValue();
                if (dDoubleValue > 1.0d) {
                    bfrVar.a();
                    bfrVar.b.invoke();
                } else {
                    bfrVar.d.invoke(new afr(dDoubleValue), new zer(j));
                }
                bfrVar.i = dDoubleValue;
            }
        });
        timeAnimator.setDuration(this.a);
        long j = this.e;
        timeAnimator.setStartDelay(j);
        if (j > 0) {
            this.d.invoke(new afr(((Number) this.c.invoke(new zer(0L))).doubleValue()), new zer(0L));
        }
        timeAnimator.addListener(new rjd(this, (byte) 4));
        timeAnimator.start();
        this.g = timeAnimator;
        this.h = false;
    }
}
