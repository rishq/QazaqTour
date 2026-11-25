package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class va6 implements Function0 {
    public static final va6 c = new va6(0);
    public static final va6 d = new va6(1);
    public static final va6 e = new va6(2);
    public final /* synthetic */ byte b;

    public /* synthetic */ va6(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return new vz4(vz4.b);
            case 1:
                hp8 hp8Var = tw8.a;
                hp8Var.getClass();
                return new sw8(hp8Var);
            default:
                return null;
        }
    }
}
