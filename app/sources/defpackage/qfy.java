package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class qfy implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ufy c;

    public /* synthetic */ qfy(ufy ufyVar, byte b) {
        this.b = b;
        this.c = ufyVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ufy ufyVar = this.c;
        switch (b) {
            case 0:
                fru fruVar = ufyVar.e;
                if (fruVar == null) {
                    return null;
                }
                fruVar.invoke();
                return Unit.a;
            default:
                fru fruVar2 = ufyVar.e;
                if (fruVar2 == null) {
                    return null;
                }
                fruVar2.invoke();
                return Unit.a;
        }
    }
}
