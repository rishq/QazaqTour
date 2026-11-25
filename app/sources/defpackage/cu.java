package defpackage;

import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.ui.user.contentlist.UserContentListActivity;
import com.qazaqtour.cmty.saving.ui.SaveToListItem;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cu {
    public final hm2 a;
    public final mk1 b;
    public final u8h c;

    public cu(hm2 hm2Var, mk1 mk1Var, u8h u8hVar) {
        hm2Var.getClass();
        u8hVar.getClass();
        this.a = hm2Var;
        this.b = mk1Var;
        this.c = u8hVar;
    }

    public final void a(long j, long j2) {
        u8h u8hVar = this.c;
        mk1 mk1Var = this.b;
        if (j2 == 1000) {
            int i = UserContentListActivity.Q;
            mk1Var.startActivity(b3j.A(mk1Var, u8hVar, hzi.INSTANCE));
        } else {
            int i2 = UserContentListActivity.Q;
            mk1Var.startActivity(b3j.A(mk1Var, u8hVar, new kzi(this.a.k.p(), true, j, j2, 32)));
        }
    }

    public final void b(SaveToListItem saveToListItem) {
        saveToListItem.getClass();
        mk1 mk1Var = this.b;
        y supportFragmentManager = mk1Var.getSupportFragmentManager();
        supportFragmentManager.getClass();
        hj30.T(mk1Var, supportFragmentManager, new u8(saveToListItem, (byte) 8), "SaveToListBottomSheetFragment");
    }
}
