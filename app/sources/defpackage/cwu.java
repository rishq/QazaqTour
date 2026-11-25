package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cwu implements eor {
    public final /* synthetic */ byte a;
    public final eor b;
    public final eor c;
    public final eor d;

    public /* synthetic */ cwu(eor eorVar, eor eorVar2, eor eorVar3, byte b) {
        this.a = b;
        this.b = eorVar;
        this.c = eorVar2;
        this.d = eorVar3;
    }

    @Override // defpackage.eor
    public final Object get() {
        byte b = this.a;
        eor eorVar = this.d;
        eor eorVar2 = this.c;
        eor eorVar3 = this.b;
        switch (b) {
            case 0:
                return new rt60((Context) ((ew6) eorVar3).b, (tfu) eorVar2.get(), (tu2) ((sya) eorVar).get());
            default:
                return new br00(new qyx((byte) 5), new qyx((byte) 4), (kq8) ((lq8) eorVar3).get(), (iu) ((ei10) eorVar2).get(), (m930) ((v830) eorVar).get());
        }
    }
}
