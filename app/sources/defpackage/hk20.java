package defpackage;

import android.text.Editable;
import com.google.android.material.textfield.TextInputEditText;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hk20 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ TextInputEditText k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hk20(TextInputEditText textInputEditText, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = textInputEditText;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        TextInputEditText textInputEditText = this.k;
        switch (b) {
            case 0:
                hk20 hk20Var = new hk20(textInputEditText, continuation, (byte) 0);
                hk20Var.j = obj;
                return hk20Var;
            default:
                hk20 hk20Var2 = new hk20(textInputEditText, continuation, (byte) 1);
                hk20Var2.j = obj;
                return hk20Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((hk20) create((acr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((hk20) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        String string;
        byte b = this.h;
        TextInputEditText textInputEditText = this.k;
        switch (b) {
            case 0:
                acr acrVar = (acr) this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    xo4 xo4Var = new xo4(acrVar, (byte) 4);
                    textInputEditText.addTextChangedListener(xo4Var);
                    xp10 xp10Var = new xp10(textInputEditText, xo4Var, (byte) 5);
                    this.j = null;
                    this.i = true;
                    if (hzg.f(acrVar, xp10Var, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                add addVar = (add) this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    Editable text = textInputEditText.getText();
                    if (text == null || (string = text.toString()) == null) {
                        string = "";
                    }
                    this.j = null;
                    this.i = true;
                    if (addVar.emit(string, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
