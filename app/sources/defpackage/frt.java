package defpackage;

import com.alltrails.review.flow.ui.ReviewFlowConfig;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class frt implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ nrt c;

    public /* synthetic */ frt(nrt nrtVar, oit oitVar) {
        this.b = (byte) 0;
        this.c = nrtVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        nrt nrtVar = this.c;
        switch (b) {
            case 0:
                ((prt) obj).getClass();
                cv5 cv5Var = nrtVar.d;
                prt prtVarU4 = nrtVar.U4();
                cv5Var.getClass();
                prtVarU4.getClass();
                return prt.c(prtVarU4, null, null, rc0.a(prtVarU4.e, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, 131067), null, null, null, null, null, null, null, false, 32751);
            case 1:
                ((prt) obj).getClass();
                cv5 cv5Var2 = nrtVar.d;
                prt prtVarU5 = nrtVar.U4();
                cv5Var2.getClass();
                prtVarU5.getClass();
                return prt.c(prtVarU5, null, null, rc0.a(prtVarU5.e, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, 65535), null, null, null, null, null, null, null, false, 32751);
            default:
                cv5 cv5Var3 = nrtVar.d;
                prt prtVarU6 = nrtVar.U4();
                ReviewFlowConfig reviewFlowConfig = nrtVar.m;
                long j = reviewFlowConfig.c;
                qr0 qr0Var = reviewFlowConfig.f;
                mr0 mr0Var = reviewFlowConfig.g;
                cv5Var3.getClass();
                prtVarU6.getClass();
                qr0Var.getClass();
                return prt.c(prtVarU6, null, null, rc0.a(prtVarU6.e, Long.valueOf(j), 0, qr0Var, mr0Var, null, null, null, null, null, null, null, null, null, null, 131046), null, null, null, null, null, null, null, false, 32751);
        }
    }

    public /* synthetic */ frt(nrt nrtVar, byte b) {
        this.b = b;
        this.c = nrtVar;
    }
}
