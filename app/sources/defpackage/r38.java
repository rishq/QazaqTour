package defpackage;

import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r38 implements o61 {
    public final /* synthetic */ byte a;
    public final p28 b;
    public final z28 c;

    public /* synthetic */ r38(p28 p28Var, z28 z28Var, byte b) {
        this.a = b;
        this.b = p28Var;
        this.c = z28Var;
    }

    @Override // defpackage.o61
    public final p61 a(Object obj) {
        byte b = this.a;
        z28 z28Var = this.c;
        p28 p28Var = this.b;
        switch (b) {
            case 0:
                sx5 sx5Var = new sx5();
                vo5 vo5Var = new vo5();
                wku wkuVar = new wku((byte) 4);
                pk5 pk5Var = new pk5((byte) 27);
                igu iguVar = new igu((byte) 8);
                dbu dbuVar = new dbu((byte) 7);
                return new s38(this.b, this.c, sx5Var, vo5Var, wkuVar, pk5Var, iguVar, dbuVar, (ContentListFragment) obj);
            case 1:
                return new tb60(p28Var, z28Var, false, (byte) 23);
            case 2:
                return new zk60(p28Var, z28Var, (byte) 23);
            case 3:
                return new e18(p28Var, z28Var, new vo5(), new pk5((byte) 27));
            case 4:
                return new xs4(p28Var, z28Var, new pk5((byte) 27));
            case 5:
                return new gw7(p28Var, z28Var);
            default:
                return new lng(p28Var, z28Var, (byte) 23);
        }
    }
}
