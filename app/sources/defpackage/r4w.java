package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r4w implements bih {
    public final LinkedHashMap b = new LinkedHashMap();

    @Override // defpackage.bih
    public final void U0(String str, Map map) {
        this.b.put(str, new s4w(map, new suu(str, map, (byte) 23)));
    }

    @Override // defpackage.bih
    public final void W0(String str, Integer num) {
        str.getClass();
        this.b.put(str, new s4w(num, new suu(str, num, (byte) 25)));
    }

    @Override // defpackage.bih
    public final void d1(Long l) {
        this.b.put("io.embrace.installtimestamp", new s4w(l, new i8a(l, (byte) 1)));
    }

    @Override // defpackage.bih
    public final void putString(String str, String str2) {
        str.getClass();
        this.b.put(str, new s4w(str2, new uf(str, str2, (byte) 8)));
    }

    @Override // defpackage.bih
    public final void putStringSet(String str, Set set) {
        this.b.put(str, new s4w(set, new suu(str, set, (byte) 24)));
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
