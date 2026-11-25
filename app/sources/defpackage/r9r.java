package defpackage;

import com.alltrails.alltrails.ui.contentlist.collablists.privacy.PrivateContentsInListModalDialog;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r9r implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ PrivateContentsInListModalDialog c;

    public /* synthetic */ r9r(PrivateContentsInListModalDialog privateContentsInListModalDialog, byte b) {
        this.b = b;
        this.c = privateContentsInListModalDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        PrivateContentsInListModalDialog privateContentsInListModalDialog = this.c;
        switch (b) {
            case 0:
                pu4 pu4Var = (pu4) obj;
                pu4Var.getClass();
                Long lValueOf = Long.valueOf(((t9r) privateContentsInListModalDialog.v.getValue()).b);
                String str = pu4Var.a;
                String str2 = pu4Var.b;
                ke0 ke0Var = pu4Var.c;
                me0 me0Var = pu4Var.d;
                Boolean bool = pu4Var.f;
                str2.getClass();
                ke0Var.getClass();
                me0Var.getClass();
                return new pu4(str, str2, ke0Var, me0Var, lValueOf, bool);
            default:
                su4 su4Var = (su4) obj;
                Long lValueOf2 = Long.valueOf(((t9r) privateContentsInListModalDialog.v.getValue()).b);
                String str3 = su4Var.a;
                String str4 = su4Var.b;
                me0 me0Var2 = su4Var.c;
                Boolean bool2 = su4Var.e;
                str4.getClass();
                me0Var2.getClass();
                return new su4(str3, str4, me0Var2, lValueOf2, bool2);
        }
    }
}
