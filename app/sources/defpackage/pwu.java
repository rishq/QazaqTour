package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class pwu extends v4e implements Function1 {
    public static final pwu b = new pwu(1, StackTraceElement.class, "toString", "toString()Ljava/lang/String;", 0);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        StackTraceElement stackTraceElement = (StackTraceElement) obj;
        stackTraceElement.getClass();
        return stackTraceElement.toString();
    }
}
