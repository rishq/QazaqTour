package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class j6h implements Function0 {
    public final /* synthetic */ byte b;
    public final b6h c;

    public /* synthetic */ j6h(b6h b6hVar, byte b) {
        this.b = b;
        this.c = b6hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        b6h b6hVar = this.c;
        switch (b) {
            case 0:
                return new oq8(b6hVar.f);
            default:
                return nie.t(b6hVar, false);
        }
    }
}
