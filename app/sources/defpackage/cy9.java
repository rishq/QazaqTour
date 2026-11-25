package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cy9 extends View {
    public final /* synthetic */ by9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cy9(by9 by9Var, Context context) {
        super(context);
        this.b = by9Var;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        this.b.run();
    }
}
