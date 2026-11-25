package defpackage;

import android.os.Bundle;
import com.alltrails.alltrails.ui.list.createactivity.CreateListFragment;
import com.google.android.material.textfield.TextInputEditText;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gt6 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ CreateListFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gt6(CreateListFragment createListFragment, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = createListFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        CreateListFragment createListFragment = this.j;
        switch (b) {
            case 0:
                gt6 gt6Var = new gt6(createListFragment, continuation, (byte) 0);
                gt6Var.i = obj;
                return gt6Var;
            default:
                gt6 gt6Var2 = new gt6(createListFragment, continuation, (byte) 1);
                gt6Var2.i = obj;
                return gt6Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((gt6) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((gt6) create((tt6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006b  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        fu6 fu6Var;
        byte b = this.h;
        CreateListFragment createListFragment = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                Pair pair = (Pair) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                String str = (String) pair.b;
                String str2 = (String) pair.c;
                if (!createListFragment.i) {
                    createListFragment.i = true;
                    createListFragment.a0().w.setText(str);
                    createListFragment.a0().t.setText(str2);
                    Bundle arguments = createListFragment.getArguments();
                    if (arguments != null) {
                        fu6Var = fu6.values()[arguments.getInt("CreateListActivity.Keys.StartFocus", fu6.values()[0].ordinal())];
                        if (fu6Var == null) {
                            fu6Var = fu6.None;
                        }
                    } else {
                        fu6Var = fu6.None;
                    }
                    int i = zs6.a[fu6Var.ordinal()];
                    if (i == 1) {
                        TextInputEditText textInputEditText = createListFragment.a0().w;
                        textInputEditText.getClass();
                        c8j.K(textInputEditText);
                        createListFragment.a0().w.setSelection(createListFragment.a0().w.length());
                    } else if (i == 2) {
                        TextInputEditText textInputEditText2 = createListFragment.a0().t;
                        textInputEditText2.getClass();
                        c8j.K(textInputEditText2);
                        createListFragment.a0().t.setSelection(createListFragment.a0().t.length());
                    } else if (i != 3) {
                        k530.a();
                        return null;
                    }
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (((tt6) obj2) instanceof st6) {
                    fv5 fv5Var = CreateListFragment.k;
                    createListFragment.a0().z.setVisibility(8);
                }
                return Unit.a;
        }
    }
}
