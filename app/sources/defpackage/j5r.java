package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class j5r implements Function0 {
    public final /* synthetic */ byte b;
    public final l5r c;

    public /* synthetic */ j5r(l5r l5rVar, byte b) {
        this.b = b;
        this.c = l5rVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        l5r l5rVar = this.c;
        switch (b) {
            case 0:
                return k2x.k.a(l5rVar.b);
            default:
                return k2x.k.a(l5rVar.c);
        }
    }
}
