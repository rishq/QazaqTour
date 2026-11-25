package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class kr5 {
    public static volatile ccw a;

    static {
        ecw ecwVar = qr5.a;
        a = zjr.a(new ecw("env variables", -1, -1, sbo.ENV_VARIABLE, null, null, null), System.getenv().entrySet());
    }
}
