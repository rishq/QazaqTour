package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tml extends c4o {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tml(dol dolVar) {
        super(false);
        this.e = dolVar;
    }

    @Override // defpackage.c4o
    public final void b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((dol) obj).e();
                break;
            default:
                ((Function1) obj).invoke(this);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tml(Function1 function1) {
        super(true);
        this.e = function1;
    }
}
