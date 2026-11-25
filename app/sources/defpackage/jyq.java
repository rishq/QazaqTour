package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class jyq implements Function1 {
    public final /* synthetic */ byte b;
    public final String c;
    public final String d;

    public /* synthetic */ jyq(String str, String str2, byte b) {
        this.b = b;
        this.c = str;
        this.d = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        String str = this.d;
        String str2 = this.c;
        ibw ibwVar = (ibw) obj;
        switch (b) {
            case 0:
                ibwVar.getClass();
                c7h c7hVar = lyq.b;
                ibwVar.a(str2, c7hVar);
                c7h c7hVar2 = lyq.a;
                ibwVar.a(str, c7hVar, c7hVar, c7hVar2, c7hVar2);
                ibwVar.c(str2, c7hVar2);
                break;
            case 1:
                ibwVar.getClass();
                c7h c7hVar3 = lyq.b;
                ibwVar.a(str2, c7hVar3);
                ibwVar.a(str, c7hVar3, c7hVar3, c7hVar3);
                ibwVar.c(str2, c7hVar3);
                break;
            case 2:
                ibwVar.getClass();
                c7h c7hVar4 = lyq.b;
                ibwVar.a(str2, c7hVar4);
                c7h c7hVar5 = lyq.c;
                c7h c7hVar6 = lyq.a;
                ibwVar.a(str, c7hVar4, c7hVar4, c7hVar5, c7hVar6);
                ibwVar.c(str2, c7hVar6);
                break;
            case 3:
                ibwVar.getClass();
                c7h c7hVar7 = lyq.b;
                ibwVar.a(str2, c7hVar7);
                c7h c7hVar8 = lyq.c;
                ibwVar.a(str2, c7hVar8);
                c7h c7hVar9 = lyq.a;
                ibwVar.a(str, c7hVar7, c7hVar8, c7hVar8, c7hVar9);
                ibwVar.c(str2, c7hVar9);
                break;
            case 4:
                ibwVar.getClass();
                c7h c7hVar10 = lyq.c;
                ibwVar.a(str2, c7hVar10);
                ibwVar.c(str, lyq.b, c7hVar10);
                jdt jdtVar = jdt.MustUse;
                break;
            default:
                ibwVar.getClass();
                ibwVar.a(str2, lyq.a);
                ibwVar.c(str, lyq.b, lyq.c);
                jdt jdtVar2 = jdt.MustUse;
                break;
        }
        return Unit.a;
    }
}
