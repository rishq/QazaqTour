package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.runtime.a;
import androidx.compose.ui.node.Owner;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xa1 extends unh implements Function0 {
    public final /* synthetic */ Context h;
    public final /* synthetic */ Function1 i;
    public final /* synthetic */ wl5 j;
    public final /* synthetic */ iju k;
    public final /* synthetic */ int l;
    public final /* synthetic */ View m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa1(Context context, Function1 function1, a aVar, iju ijuVar, int i, View view) {
        super(0);
        this.h = context;
        this.i = function1;
        this.j = aVar;
        this.k = ijuVar;
        this.l = i;
        this.m = view;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KeyEvent.Callback callback = this.m;
        callback.getClass();
        return new ik20(this.h, this.i, this.j, this.k, this.l, (Owner) callback).getLayoutNode();
    }
}
