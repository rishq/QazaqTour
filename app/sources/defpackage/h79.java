package defpackage;

import java.util.Collection;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class h79 implements Function0 {
    public final /* synthetic */ byte b;
    public final j79 c;

    public /* synthetic */ h79(j79 j79Var, byte b) {
        this.b = b;
        this.c = j79Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        j79 j79Var = this.c;
        switch (b) {
            case 0:
                g69 g69Var = g69.m;
                kuk.a.getClass();
                return j79Var.i(g69Var, x4h.y, y3n.WHEN_GET_ALL_DESCRIPTORS);
            default:
                bnh bnhVar = j79Var.g;
                n79 n79Var = j79Var.j;
                bnhVar.getClass();
                n79Var.getClass();
                Collection collectionC = ((h6) n79Var.f()).c();
                collectionC.getClass();
                return collectionC;
        }
    }
}
