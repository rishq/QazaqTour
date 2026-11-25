package defpackage;

import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u11 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ d21 c;

    public /* synthetic */ u11(d21 d21Var, byte b) {
        this.b = b;
        this.c = d21Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        d21 d21Var = this.c;
        switch (b) {
            case 0:
                return d21Var.d();
            case 1:
                return new Pair(d21Var.d(), d21Var.h.getValue());
            case 2:
                return Float.valueOf(d21Var.g());
            default:
                Boolean bool = (Boolean) ((nqw) d21Var.g).getValue();
                bool.booleanValue();
                return bool;
        }
    }
}
