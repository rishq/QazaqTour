package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class llj extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ mlj i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ llj(mlj mljVar, byte b) {
        super(0);
        this.h = b;
        this.i = mljVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        boolean z = false;
        mlj mljVar = this.i;
        switch (b) {
            case 0:
                return Boolean.valueOf((((elj) ((nqw) mljVar.c).getValue()) == null && ((Throwable) ((nqw) mljVar.d).getValue()) == null) ? false : true);
            case 1:
                return Boolean.valueOf(((Throwable) ((nqw) mljVar.d).getValue()) != null);
            case 2:
                if (((elj) ((nqw) mljVar.c).getValue()) == null && ((Throwable) ((nqw) mljVar.d).getValue()) == null) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                return Boolean.valueOf(((elj) ((nqw) mljVar.c).getValue()) != null);
        }
    }
}
