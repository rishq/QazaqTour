package defpackage;

import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lxx implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lxx(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return (Map) ((nqw) ((sxx) obj).i).getValue();
            case 1:
                diy diyVar = (diy) obj;
                diyVar.F = null;
                cn3.a0(diyVar);
                a930.H(diyVar);
                hzg.y(diyVar);
                return Boolean.TRUE;
            default:
                return Float.valueOf(((am3) ((wly) obj)).c);
        }
    }
}
