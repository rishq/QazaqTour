package defpackage;

import com.qazaqtour.qazaqtour.ui.authentication.authbottomsheet.AuthBottomSheetFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gsk {
    public final AuthBottomSheetFragment a;
    public final al5 b;
    public final ry7 c;
    public final ry7 d;

    public gsk(AuthBottomSheetFragment authBottomSheetFragment, sr1 sr1Var, n030 n030Var, j6b j6bVar, n030 n030Var2, mq50 mq50Var, pxm pxmVar, ko40 ko40Var, kvf kvfVar, g3i g3iVar, anc ancVar) {
        this.a = authBottomSheetFragment;
        al5 al5Var = new al5();
        this.b = al5Var;
        this.c = new ry7(authBottomSheetFragment, sr1Var, n030Var, j6bVar, pxmVar, ko40Var, kvfVar, g3iVar, al5Var, new rrk(this, (byte) 0), new rrk(this, (byte) 1), ancVar);
        this.d = new ry7(authBottomSheetFragment, sr1Var, n030Var, j6bVar, n030Var2, mq50Var, kvfVar, g3iVar, al5Var, new rrk(this, (byte) 2), new rrk(this, (byte) 3), ancVar);
        authBottomSheetFragment.getLifecycle().a(new xn2(this, (byte) 2));
    }
}
