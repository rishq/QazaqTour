package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class n2l implements eor {
    public final /* synthetic */ byte a;
    public final eor b;
    public final eor c;

    public /* synthetic */ n2l(eor eorVar, eor eorVar2, byte b) {
        this.a = b;
        this.b = eorVar;
        this.c = eorVar2;
    }

    @Override // defpackage.eor
    public final Object get() {
        byte b = this.a;
        eor eorVar = this.b;
        switch (b) {
            case 0:
                return new m2l((Context) ((ew6) eorVar).b, (rt60) ((ew6) this.c).get());
            default:
                return new tfu(new qyx((byte) 5), new qyx((byte) 4), zs2.f, (mwu) ((ew6) eorVar).get(), this.c);
        }
    }
}
