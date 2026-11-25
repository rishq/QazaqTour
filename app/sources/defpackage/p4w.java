package defpackage;

import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class p4w implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ t4w c;
    public final /* synthetic */ String d;

    public /* synthetic */ p4w(t4w t4wVar, String str, byte b) {
        this.b = b;
        this.c = t4wVar;
        this.d = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        String str = this.d;
        t4w t4wVar = this.c;
        switch (b) {
            case 0:
                String string = t4wVar.a.getString(str, null);
                if (string == null) {
                    return null;
                }
                t7a t7aVar = t4wVar.b;
                ydi ydiVar = t4w.e;
                t7aVar.getClass();
                ydiVar.getClass();
                return (Map) c7a.a().b(ydiVar, string);
            case 1:
                return t4wVar.a.getString(str, null);
            case 2:
                int i = t4wVar.a.getInt(str, -1);
                if (i == -1) {
                    return null;
                }
                return Integer.valueOf(i);
            default:
                return t4wVar.a.getStringSet(str, null);
        }
    }
}
