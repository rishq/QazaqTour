package defpackage;

import java.util.Comparator;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tz4 implements Comparator {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tz4(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                return ((Number) ((xx4) obj3).invoke(obj, obj2)).intValue();
            case 1:
                qpk qpkVar = (qpk) obj3;
                return qpkVar.h(obj2) - qpkVar.h(obj);
            case 2:
                return ((Number) ((sau) obj3).invoke(obj, obj2)).intValue();
            default:
                return ((Number) ((Function2) obj3).invoke(obj, obj2)).intValue();
        }
    }
}
