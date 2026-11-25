package defpackage;

import io.ktor.http.Url;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xp8 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ List c;

    public /* synthetic */ xp8(List list, byte b) {
        this.b = b;
        this.c = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        List list = this.c;
        switch (b) {
            case 0:
                Object obj = list.get(2);
                obj.getClass();
                return (Integer) obj;
            case 1:
                return ((fgh) list.get(0)).o();
            case 2:
                return ((fgh) list.get(0)).o();
            case 3:
                return Integer.valueOf(list.size());
            case 4:
                return Integer.valueOf(list.size());
            default:
                return Url.segments_delegate$lambda$1(list);
        }
    }
}
