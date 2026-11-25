package defpackage;

import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class oo30 extends so30 {
    public final /* synthetic */ Intent b;
    public final /* synthetic */ g8i c;

    public oo30(Intent intent, g8i g8iVar) {
        this.b = intent;
        this.c = g8iVar;
    }

    @Override // defpackage.so30
    public final void a() {
        Intent intent = this.b;
        if (intent != null) {
            this.c.startActivityForResult(intent, 2);
        }
    }
}
