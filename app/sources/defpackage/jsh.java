package defpackage;

import io.netty.handler.codec.http.HttpHeaders;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jsh {
    public static final jsh Location;
    public static final /* synthetic */ jsh[] b;
    public static final /* synthetic */ yra c;

    static {
        jsh jshVar = new jsh(HttpHeaders.Names.LOCATION, 0);
        Location = jshVar;
        jsh[] jshVarArr = {jshVar};
        b = jshVarArr;
        c = new yra(jshVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static jsh valueOf(String str) {
        return (jsh) Enum.valueOf(jsh.class, str);
    }

    public static jsh[] values() {
        return (jsh[]) b.clone();
    }

    public final String getId() {
        return "highlight.location";
    }
}
