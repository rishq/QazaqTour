package defpackage;

import android.view.KeyEvent;
import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ihh {
    public final KeyEvent a;

    public /* synthetic */ ihh(KeyEvent keyEvent) {
        this.a = keyEvent;
    }

    public static final /* synthetic */ ihh a(KeyEvent keyEvent) {
        return new ihh(keyEvent);
    }

    public final /* synthetic */ KeyEvent b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ihh) {
            return Intrinsics.f(this.a, ((ihh) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
