package defpackage;

import com.alltrails.alltrails.ui.sharing.BaseShareFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q63 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ BaseShareFragment c;
    public final /* synthetic */ r63 d;

    public /* synthetic */ q63(BaseShareFragment baseShareFragment, r63 r63Var, byte b) {
        this.b = b;
        this.c = baseShareFragment;
        this.d = r63Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        r63 r63Var = this.d;
        BaseShareFragment baseShareFragment = this.c;
        switch (b) {
            case 0:
                dgh[] dghVarArr = BaseShareFragment.r;
                baseShareFragment.n0(r63Var);
                break;
            default:
                dgh[] dghVarArr2 = BaseShareFragment.r;
                baseShareFragment.d0(r63Var);
                break;
        }
        return Unit.a;
    }
}
