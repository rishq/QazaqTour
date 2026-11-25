package androidx.profileinstaller;

import android.content.Context;
import android.view.Choreographer;
import defpackage.c66;
import defpackage.klg;
import defpackage.vik;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements klg {
    @Override // defpackage.klg
    public final Object create(Context context) {
        Choreographer.getInstance().postFrameCallback(new vik(this, context.getApplicationContext()));
        return new c66((byte) 23);
    }

    @Override // defpackage.klg
    public final List dependencies() {
        return Collections.EMPTY_LIST;
    }
}
