package defpackage;

import java.lang.reflect.Type;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class kl6 implements Function0 {
    public final /* synthetic */ byte b;
    public final Type c;

    public /* synthetic */ kl6(Type type, byte b) {
        this.b = b;
        this.c = type;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        return this.c;
    }
}
