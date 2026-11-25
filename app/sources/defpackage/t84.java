package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t84 implements b94 {
    public final KTypeProjection b;
    public ArrayList c;

    public t84(KTypeProjection kTypeProjection) {
        this.b = kTypeProjection;
    }

    public final String toString() {
        return "CapturedType(" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
