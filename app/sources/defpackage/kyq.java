package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class kyq implements Function1 {
    public final /* synthetic */ byte b;
    public final String c;

    public /* synthetic */ kyq(String str, byte b) {
        this.b = b;
        this.c = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        String str = this.c;
        switch (b) {
            case 0:
                ibw ibwVar = (ibw) obj;
                ibwVar.getClass();
                ibwVar.c(str, lyq.b);
                break;
            case 1:
                ibw ibwVar2 = (ibw) obj;
                ibwVar2.getClass();
                c7h c7hVar = lyq.b;
                ibwVar2.c(str, c7hVar, c7hVar);
                jdt jdtVar = jdt.MustUse;
                break;
            case 2:
                ibw ibwVar3 = (ibw) obj;
                ibwVar3.getClass();
                c7h c7hVar2 = lyq.b;
                ibwVar3.a(str, c7hVar2, c7hVar2);
                break;
            case 3:
                ibw ibwVar4 = (ibw) obj;
                ibwVar4.getClass();
                ibwVar4.a(str, lyq.b);
                break;
            case 4:
                ibw ibwVar5 = (ibw) obj;
                ibwVar5.getClass();
                ibwVar5.a(str, lyq.b);
                break;
            case 5:
                ibw ibwVar6 = (ibw) obj;
                ibwVar6.getClass();
                ibwVar6.c(str, lyq.b);
                break;
            case 6:
                ibw ibwVar7 = (ibw) obj;
                ibwVar7.getClass();
                ibwVar7.c(str, lyq.b);
                break;
            default:
                Throwable th = (Throwable) obj;
                th.getClass();
                y.b("TrackRecorderClient", "updateStats send failed for node " + str, th);
                break;
        }
        return Unit.a;
    }
}
