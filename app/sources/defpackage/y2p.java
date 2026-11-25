package defpackage;

import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class y2p extends ut3 {
    public final /* synthetic */ byte c;
    public final Method d;
    public final int e;
    public final boolean f;

    public /* synthetic */ y2p(byte b, int i, Method method, boolean z) {
        this.c = b;
        this.d = method;
        this.e = i;
        this.f = z;
    }

    @Override // defpackage.ut3
    public final void S(v6t v6tVar, Object obj) {
        byte b = this.c;
        boolean z = this.f;
        Method method = this.d;
        int i = this.e;
        switch (b) {
            case 0:
                Map map = (Map) obj;
                if (map == null) {
                    throw vbh.Z(method, i, "Field map was null.", new Object[0]);
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str == null) {
                        throw vbh.Z(method, i, "Field map contained null key.", new Object[0]);
                    }
                    Object value = entry.getValue();
                    if (value == null) {
                        throw vbh.Z(method, i, d6e.B("Field map contained null value for key '", str, "'."), new Object[0]);
                    }
                    String string = value.toString();
                    if (string == null) {
                        throw vbh.Z(method, i, "Field map value '" + value + "' converted to null by " + oo3.class.getName() + " for key '" + str + "'.", new Object[0]);
                    }
                    v6tVar.a(str, string, z);
                }
                return;
            case 1:
                Map map2 = (Map) obj;
                if (map2 == null) {
                    throw vbh.Z(method, i, "Header map was null.", new Object[0]);
                }
                for (Map.Entry entry2 : map2.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    if (str2 == null) {
                        throw vbh.Z(method, i, "Header map contained null key.", new Object[0]);
                    }
                    Object value2 = entry2.getValue();
                    if (value2 == null) {
                        throw vbh.Z(method, i, d6e.B("Header map contained null value for key '", str2, "'."), new Object[0]);
                    }
                    v6tVar.b(str2, value2.toString(), z);
                }
                return;
            default:
                Map map3 = (Map) obj;
                if (map3 == null) {
                    throw vbh.Z(method, i, "Query map was null", new Object[0]);
                }
                for (Map.Entry entry3 : map3.entrySet()) {
                    String str3 = (String) entry3.getKey();
                    if (str3 == null) {
                        throw vbh.Z(method, i, "Query map contained null key.", new Object[0]);
                    }
                    Object value3 = entry3.getValue();
                    if (value3 == null) {
                        throw vbh.Z(method, i, d6e.B("Query map contained null value for key '", str3, "'."), new Object[0]);
                    }
                    String string2 = value3.toString();
                    if (string2 == null) {
                        throw vbh.Z(method, i, "Query map value '" + value3 + "' converted to null by " + oo3.class.getName() + " for key '" + str3 + "'.", new Object[0]);
                    }
                    v6tVar.c(str3, string2, z);
                }
                return;
        }
    }
}
