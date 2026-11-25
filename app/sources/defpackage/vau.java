package defpackage;

import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.list.createactivity.CreateListActivity;
import com.alltrails.alltrails.ui.saved.SavedActivity;
import com.alltrails.cmty.collab.lists.ui.ListLeaveArguments;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vau extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vau(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Exception {
        switch (this.b) {
            case 0:
                ((lf7) this.receiver).R1();
                return Unit.a;
            case 1:
                ((lf7) this.receiver).q4();
                return Unit.a;
            case 2:
                ((giu) this.receiver).K5();
                return Unit.a;
            case 3:
                ((giu) this.receiver).z();
                return Unit.a;
            case 4:
                SavedActivity savedActivity = ((imu) ((hmu) this.receiver)).a;
                int i = CreateListActivity.q;
                ck0 ck0Var = ck0.SavedTab;
                ListLeaveArguments.DeleteList deleteList = ListLeaveArguments.DeleteList.b;
                savedActivity.startActivity(cv5.f(savedActivity, null, rt6.b, fu6.None, ck0Var, ListLeaveArguments.DeleteList.b));
                return Unit.a;
            case 5:
                ((y) this.receiver).X();
                return Unit.a;
            case 6:
                ((cku) this.receiver).s5();
                return Unit.a;
            case 7:
                ((cku) this.receiver).s5();
                return Unit.a;
            case 8:
                ((cku) this.receiver).K0();
                return Unit.a;
            case 9:
                ((cku) this.receiver).K0();
                return Unit.a;
            case 10:
                ((cku) this.receiver).K0();
                return Unit.a;
            case 11:
                ((cku) this.receiver).K0();
                return Unit.a;
            case 12:
                ((cku) this.receiver).K0();
                return Unit.a;
            case 13:
                ((mmu) this.receiver).y();
                return Unit.a;
            case 14:
                ((mmu) this.receiver).i1();
                return Unit.a;
            case 15:
                ((mmu) this.receiver).s2();
                return Unit.a;
            case 16:
                ((mmu) this.receiver).s2();
                return Unit.a;
            case 17:
                ((mmu) this.receiver).s2();
                return Unit.a;
            case 18:
                ((mmu) this.receiver).s2();
                return Unit.a;
            case 19:
                ((mmu) this.receiver).s2();
                return Unit.a;
            case 20:
                ((mmu) this.receiver).s2();
                return Unit.a;
            case 21:
                ((epu) ((iou) this.receiver)).a();
                return Unit.a;
            case 22:
                epu epuVar = (epu) ((iou) this.receiver);
                e6x e6xVar = epuVar.g;
                if (!((jpu) e6xVar.getValue()).a) {
                    epuVar.m = null;
                    e6xVar.m(null, new jpu(6));
                    epuVar.C6();
                    epuVar.d.a.b(new uln((byte) 25));
                }
                return Unit.a;
            case 23:
                imi imiVar = (imi) this.receiver;
                ofy ofyVar = imiVar.g.b;
                caz cazVar = jli.c;
                ofyVar.f(cazVar);
                try {
                    new laz(ofyVar, cazVar).a(new tz0(new fen(wn0.ExploreTrails, yn0.SavedTabRecentlyViewed, ao0.NoContent, null, 17)));
                    ofyVar.c(cazVar);
                    gn.d(((imu) imiVar.f).a);
                    return Unit.a;
                } catch (Exception e) {
                    ofyVar.e(cazVar);
                    throw e;
                }
            case 24:
                ((epu) ((iou) this.receiver)).C6();
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((kpu) this.receiver).a();
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((jru) this.receiver).a();
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((jru) this.receiver).a();
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((jru) this.receiver).a();
                return Unit.a;
            default:
                ((jru) this.receiver).a();
                return Unit.a;
        }
    }
}
