package defpackage;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wc2 implements Function {
    public final /* synthetic */ byte a;

    public /* synthetic */ wc2(byte b) {
        this.a = b;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Integer.bitCount(((Integer) obj).intValue()));
            case 1:
                return new ConcurrentHashMap();
            case 2:
                return new ConcurrentHashMap();
            case 3:
                return new ConcurrentHashMap();
            case 4:
                return new ConcurrentHashMap();
            case 5:
                return ((Map.Entry) obj).getValue().toString();
            case 6:
                return (String) ((Map.Entry) obj).getValue();
            case 7:
                return ((Long) obj).toString();
            case 8:
                if (obj == null) {
                    return "null";
                }
                rbc.f();
                return null;
            case 9:
                return new p3l();
            default:
                ((yps) obj).getClass();
                return null;
        }
    }
}
