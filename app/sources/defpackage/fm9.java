package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fm9 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;

    public /* synthetic */ fm9(float f, byte b) {
        this.b = b;
        this.c = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        float f = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(f);
            case 1:
                return Boolean.valueOf(f == 1.0f);
            case 2:
                return Float.valueOf(f);
            default:
                return Float.valueOf(f);
        }
    }
}
