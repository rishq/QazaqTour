package defpackage;

import com.alltrails.alltrails.ui.sharing.BaseShareFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p63 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ BaseShareFragment c;

    public /* synthetic */ p63(BaseShareFragment baseShareFragment, byte b) {
        this.b = b;
        this.c = baseShareFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        BaseShareFragment baseShareFragment = this.c;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                dgh[] dghVarArr = BaseShareFragment.r;
                if (!zBooleanValue) {
                    baseShareFragment.c0();
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                dgh[] dghVarArr2 = BaseShareFragment.r;
                th.getClass();
                y.b("BaseShareFragment", "Error retrieving sharing image", th);
                baseShareFragment.l0();
                baseShareFragment.c0();
                break;
        }
        return Unit.a;
    }
}
