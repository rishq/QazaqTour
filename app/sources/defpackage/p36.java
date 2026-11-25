package defpackage;

import android.os.Bundle;
import com.qazaqtour.invalid.localmunity.connections.connectpage.ConnectionsFragment;
import com.qazaqtour.invalid.localmunity.service.privacy.a;
import com.qazaqtour.qazaqtour.ui.list.createactivity.CreateListFragment;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p36 implements x3e, nyq, wk6, ryd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ p36(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                vs5 vs5Var = ConnectionsFragment.r;
                obj.getClass();
                return (List) ((o36) obj2).invoke(obj);
            case 1:
                vs5 vs5Var2 = ConnectionsFragment.r;
                obj.getClass();
                return (qyi) ((r36) obj2).invoke(obj);
            case 2:
                vs5 vs5Var3 = ConnectionsFragment.r;
                obj.getClass();
                return (qyi) ((r36) obj2).invoke(obj);
            case 3:
                vs5 vs5Var4 = ConnectionsFragment.r;
                obj.getClass();
                return (List) ((n36) obj2).invoke(obj);
            case 4:
                vs5 vs5Var5 = ConnectionsFragment.r;
                obj.getClass();
                return (List) ((ai) obj2).invoke(obj);
            case 5:
                vs5 vs5Var6 = ConnectionsFragment.r;
                obj.getClass();
                return (Boolean) ((r36) obj2).invoke(obj);
            case 6:
                obj.getClass();
                return (v1p) ((vj2) obj2).invoke(obj);
            case 7:
                obj.getClass();
                return (p0p) ((r36) obj2).invoke(obj);
            case 8:
                obj.getClass();
                return (p0p) ((z64) obj2).invoke(obj);
            case 9:
                obj.getClass();
                return (njn) ((v56) obj2).invoke(obj);
            case 10:
                obj.getClass();
                return (njn) ((v56) obj2).invoke(obj);
            case 11:
                obj.getClass();
                return (List) ((r36) obj2).invoke(obj);
            case 12:
                obj.getClass();
                return (njn) ((v56) obj2).invoke(obj);
            case 13:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            default:
                obj.getClass();
                return (njn) ((yt6) obj2).invoke(obj);
            case 14:
                obj.getClass();
                return (List) ((r36) obj2).invoke(obj);
            case 15:
                obj.getClass();
                return (njn) ((v56) obj2).invoke(obj);
            case 16:
                obj.getClass();
                return (njn) ((v56) obj2).invoke(obj);
            case 17:
                obj.getClass();
                return (k36) ((r36) obj2).invoke(obj);
            case 18:
                obj.getClass();
                return (njn) ((v56) obj2).invoke(obj);
            case 19:
                obj.getClass();
                return (nsy) ((z64) obj2).invoke(obj);
            case 20:
                obj.getClass();
                return (List) ((id6) obj2).invoke(obj);
            case 21:
                obj.getClass();
                return (njn) ((id6) obj2).invoke(obj);
            case 22:
                obj.getClass();
                return (lgw) ((id6) obj2).invoke(obj);
            case 23:
                obj.getClass();
                return (njn) ((id6) obj2).invoke(obj);
            case 24:
                obj.getClass();
                return (List) ((r36) obj2).invoke(obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                obj.getClass();
                return (Pair) ((z64) obj2).invoke(obj);
        }
    }

    @Override // defpackage.ryd
    public void d(Bundle bundle, String str) {
        CreateListFragment createListFragment = (CreateListFragment) this.c;
        fv5 fv5Var = CreateListFragment.k;
        bundle.getClass();
        r6r r6rVar = (r6r) q6c.k(bundle, "privacy_preference_result", r6r.class);
        if (r6rVar != null) {
            du6 du6VarC0 = createListFragment.c0();
            mgl mglVar = du6VarC0.l;
            gu6 gu6VarC6 = du6VarC0.C6();
            a aVar = r6rVar.c;
            gu6VarC6.getClass();
            aVar.getClass();
            mglVar.k(gu6.a(gu6VarC6, null, null, null, null, 0, aVar, false, null, 959));
        }
    }

    @Override // defpackage.wk6
    public Object l(Task task) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return (Task) ((vp6) obj).call();
            default:
                ((Runnable) obj).run();
                return Tasks.d(null);
        }
    }

    @Override // defpackage.nyq
    public boolean test(Object obj) {
        r36 r36Var = (r36) this.c;
        obj.getClass();
        return ((Boolean) r36Var.invoke(obj)).booleanValue();
    }
}
