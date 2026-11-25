package defpackage;

import android.content.Context;
import android.view.PointerIcon;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class m41 {
    public static final m41 a = new m41();

    public final void a(View view, qsq qsqVar) {
        Context context = view.getContext();
        PointerIcon systemIcon = qsqVar instanceof f81 ? PointerIcon.getSystemIcon(context, ((f81) qsqVar).b) : PointerIcon.getSystemIcon(context, 1000);
        if (Intrinsics.f(view.getPointerIcon(), systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
