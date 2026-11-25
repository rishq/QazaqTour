package defpackage;

import android.view.View;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f6q implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public u8k c;

    public /* synthetic */ f6q(byte b) {
        this.b = b;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.b;
        OnClickBytecodeEntrypoint.onClick(view);
        switch (b) {
            case 0:
                u8k u8kVar = this.c;
                byte b2 = u8kVar.b;
                view.getClass();
                switch (b2) {
                    case 0:
                        ((ji3) u8kVar.g).d.y();
                        break;
                    default:
                        ((ki3) u8kVar.g).d.y();
                        break;
                }
                break;
            default:
                u8k u8kVar2 = this.c;
                byte b3 = u8kVar2.b;
                view.getClass();
                switch (b3) {
                    case 0:
                        ftg ftgVar = u8kVar2.c;
                        Object objD = ((mgl) ftgVar.f).d();
                        objD.getClass();
                        List list = (List) objD;
                        Integer num = (Integer) ((mgl) ftgVar.c).d();
                        a8k a8kVar = (a8k) list.get(num != null ? num.intValue() : 0);
                        ijc ijcVarC = u8kVar2.c();
                        a8kVar.getClass();
                        ((dsm) ijcVarC.b).h.B6(new zxl(a8kVar, (String) ijcVarC.c));
                        break;
                    default:
                        ftg ftgVar2 = u8kVar2.c;
                        Object objD2 = ((mgl) ftgVar2.g).d();
                        objD2.getClass();
                        List list2 = (List) objD2;
                        Integer num2 = (Integer) ((mgl) ftgVar2.c).d();
                        pd00 pd00Var = (pd00) list2.get(num2 != null ? num2.intValue() : 0);
                        ykg ykgVar = ((ki3) u8kVar2.g).c;
                        Object objD3 = ((mgl) ftgVar2.g).d();
                        objD3.getClass();
                        ykgVar.N(pd00Var, (List) objD3);
                        break;
                }
                break;
        }
    }
}
