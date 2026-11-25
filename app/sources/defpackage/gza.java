package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public interface gza {
    static {
        iwg.b("exception.type");
        iwg.b("exception.message");
        iwg.b("exception.stacktrace");
    }

    static fv5 getDefault() {
        Boolean.parseBoolean(yqk.w("otel.experimental.sdk.jvm_stacktrace"));
        return new fv5();
    }
}
