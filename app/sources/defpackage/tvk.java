package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class tvk implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uvk c;

    public /* synthetic */ tvk(uvk uvkVar, byte b) {
        this.b = b;
        this.c = uvkVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        uvk uvkVar = this.c;
        switch (b) {
            case 0:
                return Boolean.valueOf(((Number) uvkVar.b.getValue()).floatValue() < 0.5f);
            default:
                return Float.valueOf(((Number) uvkVar.a.getValue()).floatValue());
        }
    }
}
