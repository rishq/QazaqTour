package defpackage;

import io.ktor.util.StringValuesBuilderImpl;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class kdx implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ StringValuesBuilderImpl c;

    public /* synthetic */ kdx(StringValuesBuilderImpl stringValuesBuilderImpl, byte b) {
        this.b = b;
        this.c = stringValuesBuilderImpl;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        StringValuesBuilderImpl stringValuesBuilderImpl = this.c;
        String str = (String) obj;
        List list = (List) obj2;
        switch (b) {
            case 0:
                return StringValuesBuilderImpl.appendMissing$lambda$1(stringValuesBuilderImpl, str, list);
            default:
                return StringValuesBuilderImpl.appendAll$lambda$0(stringValuesBuilderImpl, str, list);
        }
    }
}
