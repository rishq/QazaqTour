package defpackage;

import androidx.compose.runtime.b;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yp8 extends h0p {
    public static final fzq H = uq50.Q(new l07(7), new xb8((byte) 25));
    public final uhl G;

    public yp8(int i, float f, Function0 function0) {
        super(i, f);
        this.G = b.d(function0, vlf.t);
    }

    @Override // defpackage.h0p
    public final int m() {
        return ((Number) ((Function0) ((nqw) this.G).getValue()).invoke()).intValue();
    }

    public final uhl v() {
        return this.G;
    }
}
