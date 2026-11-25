package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class lmh implements Function0 {
    public final /* synthetic */ byte b;
    public final nmh c;

    public /* synthetic */ lmh(nmh nmhVar, byte b) {
        this.b = b;
        this.c = nmhVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        nmh nmhVar = this.c;
        switch (b) {
            case 0:
                return new mmh(nmhVar);
            default:
                return nmhVar.E();
        }
    }
}
