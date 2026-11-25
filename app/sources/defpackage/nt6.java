package defpackage;

import android.graphics.drawable.Drawable;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.list.createactivity.CreateListFragment;
import com.google.android.material.textfield.TextInputLayout;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nt6 extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ CreateListFragment i;
    public final /* synthetic */ TextInputLayout j;
    public final /* synthetic */ short k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public nt6(CreateListFragment createListFragment, TextInputLayout textInputLayout, int i, Continuation continuation) {
        super(2, continuation);
        this.i = createListFragment;
        this.j = textInputLayout;
        this.k = i;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        nt6 nt6Var = new nt6(this.i, this.j, this.k, continuation);
        nt6Var.h = obj;
        return nt6Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((nt6) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Pair pair = (Pair) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        String str = (String) pair.b;
        int iIntValue = ((Number) pair.c).intValue();
        str.getClass();
        fv5 fv5Var = CreateListFragment.k;
        TextInputLayout textInputLayout = this.j;
        if (iIntValue != R.string.empty) {
            textInputLayout.getClass();
            c8j.g0(textInputLayout, textInputLayout.getContext().getString(iIntValue));
            textInputLayout.setCounterEnabled(false);
        } else {
            int length = str.length();
            CreateListFragment createListFragment = this.i;
            if (length > this.k) {
                textInputLayout.setError(createListFragment.requireContext().getString(R.string.list_name_character_limit_exceeded_error));
                textInputLayout.setCounterEnabled(true);
                textInputLayout.setErrorIconDrawable((Drawable) null);
                textInputLayout.setErrorEnabled(true);
                createListFragment.a0().A.setEnabled(false);
            } else {
                textInputLayout.setError(null);
                textInputLayout.setCounterEnabled(false);
                textInputLayout.setErrorIconDrawable((Drawable) null);
                textInputLayout.setErrorEnabled(false);
                createListFragment.a0().A.setEnabled(true);
            }
        }
        return Unit.a;
    }
}
