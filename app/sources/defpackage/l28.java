package defpackage;

import com.alltrails.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostFragment;
import com.alltrails.alltrails.ui.connections.ConnectionsListFragment;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l28 implements o61 {
    public final /* synthetic */ byte a;
    public final p28 b;
    public final d28 c;

    public /* synthetic */ l28(p28 p28Var, d28 d28Var, byte b) {
        this.a = b;
        this.b = p28Var;
        this.c = d28Var;
    }

    @Override // defpackage.o61
    public final p61 a(Object obj) {
        byte b = this.a;
        d28 d28Var = this.c;
        p28 p28Var = this.b;
        switch (b) {
            case 0:
                eew eewVar = new eew();
                vo5 vo5Var = new vo5();
                bkc bkcVar = new bkc();
                us5 us5Var = new us5((byte) 10, false);
                pk5 pk5Var = new pk5((byte) 27);
                return new m28(this.b, this.c, eewVar, vo5Var, bkcVar, us5Var, pk5Var, (SingleCommunityFeedPostFragment) obj);
            case 1:
                return new uy7(p28Var, d28Var);
            case 2:
                nv5 nv5Var = new nv5();
                vo5 vo5Var2 = new vo5();
                return new pz7(this.b, this.c, nv5Var, vo5Var2, (ConnectionsListFragment) obj);
            case 3:
                sx5 sx5Var = new sx5();
                vo5 vo5Var3 = new vo5();
                pk5 pk5Var2 = new pk5((byte) 27);
                ypu ypuVar = new ypu((byte) 7);
                igu iguVar = new igu((byte) 8);
                dbu dbuVar = new dbu((byte) 7);
                return new q38(this.b, this.c, sx5Var, vo5Var3, pk5Var2, ypuVar, iguVar, dbuVar, (ContentListFragment) obj);
            default:
                return new p18(p28Var, d28Var, new pk5((byte) 27));
        }
    }
}
