package defpackage;

import io.netty.handler.codec.http.HttpHeaders;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rbv {
    public static final rbv Info;
    public static final rbv Warning;
    public static final /* synthetic */ rbv[] b;
    public static final /* synthetic */ yra c;

    static {
        rbv rbvVar = new rbv("Info", 0);
        Info = rbvVar;
        rbv rbvVar2 = new rbv(HttpHeaders.Names.WARNING, 1);
        Warning = rbvVar2;
        rbv[] rbvVarArr = {rbvVar, rbvVar2};
        b = rbvVarArr;
        c = new yra(rbvVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static rbv valueOf(String str) {
        return (rbv) Enum.valueOf(rbv.class, str);
    }

    public static rbv[] values() {
        return (rbv[]) b.clone();
    }
}
