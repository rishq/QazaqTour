package defpackage;

import com.qazaqtour.qazaqtour.ui.trail.recordings.TrailDetailsRecordingListFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d48 implements o61 {
    public final /* synthetic */ byte a;
    public final p28 b;
    public final xs4 c;

    public /* synthetic */ d48(p28 p28Var, xs4 xs4Var, byte b) {
        this.a = b;
        this.b = p28Var;
        this.c = xs4Var;
    }

    @Override // defpackage.o61
    public final p61 a(Object obj) {
        switch (this.a) {
            case 0:
                return new n18(this.b, this.c, new pk5((byte) 27));
            default:
                igu iguVar = new igu((byte) 6);
                pk5 pk5Var = new pk5((byte) 27);
                return new wx7(this.b, this.c, iguVar, pk5Var, (TrailDetailsRecordingListFragment) obj);
        }
    }
}
