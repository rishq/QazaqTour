package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.qazaqtour.qazaqtour.R;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ua30 {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:26:0x007e  */
    /* JADX WARN: Code duplicated, block: B:29:0x008f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0094  */
    public static final qa30 a(b2 b2Var, mk5 mk5Var, gh5 gh5Var) {
        a41 a41Var;
        qa30 qa30Var;
        if (b1f.a.compareAndSet(false, true)) {
            sm3 sm3VarI = ut3.I(1, null, null, 6);
            ln1.f0(al6.J((CoroutineContext) aa1.l.getValue()), null, null, new ed1(sm3VarI, null), 3);
            y31 y31Var = new y31(sm3VarI, HttpConstants.CR);
            synchronized (cqw.c) {
                cqw.i = CollectionsKt.t0(cqw.i, y31Var);
                Unit unit = Unit.a;
            }
            cqw.c();
        }
        if (b2Var.getChildCount() > 0) {
            View childAt = b2Var.getChildAt(0);
            a41Var = childAt instanceof a41 ? (a41) childAt : null;
            if (a41Var != null) {
                a41Var.setComposeViewContext(mk5Var);
            }
            if (a41Var == null) {
                a41Var = new a41(b2Var.getContext(), mk5Var);
                b2Var.addView(a41Var.getView(), a);
            }
            a41Var.setComposeViewContext(mk5Var);
            if (b2Var.getComposeViewContext$ui() != null) {
                mk5Var.s();
                a41Var.setComposeViewContextIncrementedDuringInit$ui(true);
            }
            Object tag = a41Var.getTag(R.id.wrapped_composition_tag);
            qa30Var = tag instanceof qa30 ? (qa30) tag : null;
            if (qa30Var == null) {
                qa30Var = new qa30(a41Var, new cm5(mk5Var.h(), new w810(a41Var.getRoot())));
                a41Var.setTag(R.id.wrapped_composition_tag, qa30Var);
            }
            qa30Var.a(gh5Var);
            a41Var.setFrameEndScheduler$ui(new ta30(mk5Var.h()));
            return qa30Var;
        }
        b2Var.removeAllViews();
        a41Var = null;
        if (a41Var == null) {
            a41Var = new a41(b2Var.getContext(), mk5Var);
            b2Var.addView(a41Var.getView(), a);
        }
        a41Var.setComposeViewContext(mk5Var);
        if (b2Var.getComposeViewContext$ui() != null) {
            mk5Var.s();
            a41Var.setComposeViewContextIncrementedDuringInit$ui(true);
        }
        Object tag2 = a41Var.getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof qa30) {
        }
        if (qa30Var == null) {
            qa30Var = new qa30(a41Var, new cm5(mk5Var.h(), new w810(a41Var.getRoot())));
            a41Var.setTag(R.id.wrapped_composition_tag, qa30Var);
        }
        qa30Var.a(gh5Var);
        a41Var.setFrameEndScheduler$ui(new ta30(mk5Var.h()));
        return qa30Var;
    }
}
