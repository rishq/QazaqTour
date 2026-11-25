package defpackage;

import com.alltrails.alltrails.ui.trail.recordings.TrailDetailsRecordingListFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mz7 implements o61 {
    public final /* synthetic */ byte a;
    public final p28 b;
    public final tx7 c;
    public final lx7 d;

    public /* synthetic */ mz7(p28 p28Var, tx7 tx7Var, lx7 lx7Var, byte b) {
        this.a = b;
        this.b = p28Var;
        this.c = tx7Var;
        this.d = lx7Var;
    }

    @Override // defpackage.o61
    public final p61 a(Object obj) {
        byte b = this.a;
        lx7 lx7Var = this.d;
        tx7 tx7Var = this.c;
        p28 p28Var = this.b;
        switch (b) {
            case 0:
                return new ey7(p28Var, tx7Var, lx7Var, new fv5());
            case 1:
                return new xz7(p28Var, tx7Var, lx7Var, new wku((byte) 6));
            case 2:
                return new gw7(p28Var, tx7Var, lx7Var);
            default:
                igu iguVar = new igu((byte) 6);
                return new b350(this.b, this.c, this.d, iguVar, (TrailDetailsRecordingListFragment) obj);
        }
    }
}
