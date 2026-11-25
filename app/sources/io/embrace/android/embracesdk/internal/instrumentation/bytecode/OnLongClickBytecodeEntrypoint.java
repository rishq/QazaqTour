package io.embrace.android.embracesdk.internal.instrumentation.bytecode;

import android.view.View;
import defpackage.fdy;
import defpackage.hvo;
import defpackage.qks;
import defpackage.qri;
import defpackage.xsr;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lio/embrace/android/embracesdk/internal/instrumentation/bytecode/OnLongClickBytecodeEntrypoint;", "", "<init>", "()V", "onLongClick", "", "view", "Landroid/view/View;", "embrace-android-instrumentation-taps"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OnLongClickBytecodeEntrypoint {
    public static final OnLongClickBytecodeEntrypoint INSTANCE = new OnLongClickBytecodeEntrypoint();

    private OnLongClickBytecodeEntrypoint() {
    }

    public static final void onLongClick(View view) {
        view.getClass();
        xsr xsrVar = qri.a;
        if (xsrVar != null) {
            fdy fdyVar = fdy.LONG_PRESS;
            fdyVar.getClass();
            hvo.r(xsrVar, null, new qks(view, xsrVar, fdyVar, (byte) 22), 3);
        }
    }
}
