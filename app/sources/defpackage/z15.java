package defpackage;

import android.animation.ValueAnimator;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.qazaqtour.seemoreview.ExpandableTextView;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z15 extends ClickableSpan {
    public final /* synthetic */ byte b;
    public final Object c;

    public z15(idi idiVar) {
        this.b = (byte) 1;
        this.c = idiVar;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        byte b = this.b;
        Object obj = this.c;
        OnClickBytecodeEntrypoint.onClick(view);
        switch (b) {
            case 0:
                view.getClass();
                d25 d25Var = ((a25) obj).e;
                d25Var.c.invoke(Long.valueOf(d25Var.a.getAuthor().getRemoteId()));
                break;
            case 1:
                ze9 ze9VarA = ((idi) obj).a();
                if (ze9VarA != null) {
                    ze9VarA.a.invoke();
                }
                break;
            case 2:
                view.getClass();
                ExpandableTextView expandableTextView = (ExpandableTextView) obj;
                byte b2 = 1;
                if (Intrinsics.f(expandableTextView.d, expandableTextView.m)) {
                    expandableTextView.h = !expandableTextView.h;
                } else {
                    int height = expandableTextView.getHeight();
                    expandableTextView.setText(expandableTextView.h ? expandableTextView.d : expandableTextView.m);
                    expandableTextView.measure(View.MeasureSpec.makeMeasureSpec(expandableTextView.getWidth(), Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(expandableTextView.getHeight(), 0));
                    int measuredHeight = expandableTextView.getMeasuredHeight();
                    ValueAnimator valueAnimator = expandableTextView.j;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    long jAbs = ((long) Math.abs(measuredHeight - height)) * 2;
                    if (jAbs > 300) {
                        jAbs = 300;
                    }
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, measuredHeight);
                    valueAnimatorOfInt.setInterpolator(new kbc((byte) 1));
                    valueAnimatorOfInt.setDuration(jAbs);
                    valueAnimatorOfInt.addUpdateListener(new or8(expandableTextView, b2));
                    valueAnimatorOfInt.addListener(new bc(expandableTextView, (byte) 3));
                    valueAnimatorOfInt.start();
                    expandableTextView.j = valueAnimatorOfInt;
                }
                Function0 function0 = expandableTextView.n;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 3:
                view.getClass();
                ((tck) obj).invoke();
                break;
            default:
                view.getClass();
                ((pbs) obj).invoke();
                break;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        switch (this.b) {
            case 0:
                textPaint.getClass();
                break;
            default:
                super.updateDrawState(textPaint);
                break;
        }
    }

    public /* synthetic */ z15(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
