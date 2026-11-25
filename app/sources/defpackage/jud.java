package defpackage;

import io.ktor.client.request.forms.FormDslKt;
import io.ktor.client.request.forms.MultiPartFormDataContent;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class jud implements Function0 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ jud(Object obj) {
        this.c = (byte[]) obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        byte[] bArr = this.c;
        switch (b) {
            case 0:
                return FormDslKt.formData$lambda$9$lambda$4(bArr);
            default:
                return MultiPartFormDataContent.rawParts$lambda$3$lambda$2(bArr);
        }
    }

    public /* synthetic */ jud(byte[] bArr) {
        this.c = bArr;
    }
}
