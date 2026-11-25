package defpackage;

import com.alltrails.alltrails.ui.contentlist.ContentListFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f28 implements o61 {
    public final /* synthetic */ byte a;
    public final p28 b;
    public final e28 c;

    public /* synthetic */ f28(p28 p28Var, e28 e28Var, byte b) {
        this.a = b;
        this.b = p28Var;
        this.c = e28Var;
    }

    @Override // defpackage.o61
    public final p61 a(Object obj) {
        byte b = this.a;
        e28 e28Var = this.c;
        p28 p28Var = this.b;
        switch (b) {
            case 0:
                return new ko40(p28Var, e28Var, (byte) 17);
            case 1:
                return new gw7(p28Var, e28Var);
            case 2:
                return new mq50(p28Var, e28Var, (byte) 19);
            case 3:
                sx5 sx5Var = new sx5();
                vo5 vo5Var = new vo5();
                wku wkuVar = new wku((byte) 4);
                igu iguVar = new igu((byte) 8);
                dbu dbuVar = new dbu((byte) 7);
                return new p38(this.b, this.c, sx5Var, vo5Var, wkuVar, iguVar, dbuVar, (ContentListFragment) obj);
            case 4:
                return new ko40(p28Var, e28Var, (byte) 19);
            case 5:
                return new mq50(p28Var, e28Var, (byte) 21);
            case 6:
                return new ey7(p28Var, e28Var, new vo5());
            case 7:
                return new k3l(p28Var, e28Var);
            case 8:
                return new pl40(p28Var, e28Var);
            default:
                return new ko40(p28Var, e28Var, (byte) 20);
        }
    }
}
