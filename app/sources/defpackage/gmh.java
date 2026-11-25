package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class gmh implements Function0 {
    public final /* synthetic */ byte b;
    public final hmh c;

    public /* synthetic */ gmh(hmh hmhVar, byte b) {
        this.b = b;
        this.c = hmhVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                hmh hmhVar = this.c;
                rkh rkhVar = hmhVar.H().g.i;
                return rkhVar != null ? new cmh(hmhVar, rkhVar, hmhVar.H().a().size(), ufh.VALUE, (a410) hmhVar.H().l.getValue()) : new oq8(hmhVar.H());
            default:
                return d0f.I(this.c, false);
        }
    }
}
