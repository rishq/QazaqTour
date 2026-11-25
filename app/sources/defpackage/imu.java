package defpackage;

import com.alltrails.alltrails.ui.saved.SavedActivity;
import com.alltrails.alltrails.ui.user.contentlist.UserContentListActivity;
import com.alltrails.byot.ui.CustomRouteEditorActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class imu implements hmu {
    public final SavedActivity a;
    public final u8h b;
    public final baw c;

    public imu(SavedActivity savedActivity, u8h u8hVar, baw bawVar) {
        this.a = savedActivity;
        this.b = u8hVar;
        this.c = bawVar;
    }

    public final void a() {
        int i = CustomRouteEditorActivity.z;
        mg0 mg0Var = mg0.SavedListCta;
        SavedActivity savedActivity = this.a;
        savedActivity.startActivity(vs5.i(savedActivity, mg0Var, this.b, null, 24));
    }

    public final void b(long j, boolean z) {
        int i = UserContentListActivity.Q;
        fzi fziVar = new fzi(z, j);
        SavedActivity savedActivity = this.a;
        savedActivity.startActivity(b3j.A(savedActivity, this.b, fziVar));
    }

    public final void c() {
        int i = UserContentListActivity.Q;
        u8h u8hVar = this.b;
        hzi hziVar = hzi.INSTANCE;
        SavedActivity savedActivity = this.a;
        savedActivity.startActivity(b3j.A(savedActivity, u8hVar, hziVar));
    }

    public final void d(boolean z, long j, long j2, long j3) {
        int i = UserContentListActivity.Q;
        kzi kziVar = new kzi(j, z, j3, j2, 48);
        SavedActivity savedActivity = this.a;
        savedActivity.startActivity(b3j.A(savedActivity, this.b, kziVar));
    }
}
