package defpackage;

import android.content.Context;
import androidx.media3.exoplayer.ExoPlayer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a5o implements ei20 {
    public final Context a;
    public final v2y b = myh.b(new qyn(this, (byte) 3));
    public final e6x c = al6.O(lhq.ERROR);

    public a5o(Context context) {
        this.a = context;
        al6.O(new di20(0, 0));
    }

    @Override // defpackage.ei20
    public final e6x a() {
        return this.c;
    }

    @Override // defpackage.ei20
    public final ExoPlayer d() {
        return (ExoPlayer) this.b.getValue();
    }
}
