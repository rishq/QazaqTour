package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.photo.BasePhotoFragment;
import com.alltrails.alltrails.ui.photo.UserPhotoFragment;
import com.alltrails.alltrails.ui.user.contentlist.UserContentListActivity;
import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;
import com.alltrails.model.rpc.response.MapCollectionResponse;
import com.alltrails.model.rpc.response.TrailPhotoCollectionResponse;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ozz implements x3e, b6o, nyq, ga3, ryd, q2y, w2t, l7o {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ozz(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.q2y
    public Object a() {
        tfu tfuVar = (tfu) this.c;
        long jA = tfuVar.c.a() - tfuVar.e.d;
        SQLiteDatabase sQLiteDatabaseA = tfuVar.a();
        sQLiteDatabaseA.beginTransaction();
        try {
            String[] strArr = {String.valueOf(jA)};
            Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
            while (cursorRawQuery.moveToNext()) {
                try {
                    tfuVar.f(cursorRawQuery.getInt(0), fdj.MESSAGE_TOO_OLD, cursorRawQuery.getString(1));
                } catch (Throwable th) {
                    cursorRawQuery.close();
                    throw th;
                }
            }
            cursorRawQuery.close();
            int iDelete = sQLiteDatabaseA.delete("events", "timestamp_ms < ?", strArr);
            sQLiteDatabaseA.setTransactionSuccessful();
            sQLiteDatabaseA.endTransaction();
            return Integer.valueOf(iDelete);
        } catch (Throwable th2) {
            sQLiteDatabaseA.endTransaction();
            throw th2;
        }
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                obj.getClass();
                return (njn) ((nzz) obj2).invoke(obj);
            case 1:
            case 7:
            case 8:
            case 14:
            case 16:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            default:
                obj.getClass();
                return (v1p) ((vj2) obj2).invoke(obj);
            case 2:
                return cn3.E((Throwable) obj, ((oe00) obj2).u, TrailPhotoCollectionResponse.class);
            case 3:
                obj.getClass();
                return (njn) ((cj00) obj2).invoke(obj);
            case 4:
                obj.getClass();
                return (xd5) ((cj00) obj2).invoke(obj);
            case 5:
                obj.getClass();
                return (xd5) ((zd00) obj2).invoke(obj);
            case 6:
                obj.getClass();
                return (MapCollectionResponse) ((gl00) obj2).invoke(obj);
            case 9:
                obj.getClass();
                return (njn) ((zd00) obj2).invoke(obj);
            case 10:
                obj.getClass();
                return (njn) ((l710) obj2).invoke(obj);
            case 11:
                obj.getClass();
                return (v710) ((gl00) obj2).invoke(obj);
            case 12:
                obj.getClass();
                return (ipr) ((gl00) obj2).invoke(obj);
            case 13:
                obj.getClass();
                return (njn) ((l710) obj2).invoke(obj);
            case 15:
                obj.getClass();
                return (lgw) ((l710) obj2).invoke(obj);
            case 17:
                obj.getClass();
                return (njn) ((l710) obj2).invoke(obj);
            case 18:
                obj.getClass();
                return (qmk) ((zd00) obj2).invoke(obj);
            case 19:
                obj.getClass();
                return (xd5) ((tc00) obj2).invoke(obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                obj.getClass();
                return (njn) ((tc00) obj2).invoke(obj);
        }
    }

    @Override // defpackage.b6o
    public void b() {
        td00 td00Var = (td00) this.c;
        ud00 ud00Var = td00Var.f;
        boolean z = !ud00Var.e;
        BasePhotoFragment basePhotoFragment = td00Var.e;
        if (basePhotoFragment != null) {
            basePhotoFragment.c0(z);
        }
        td00Var.a(z);
        ud00Var.e = z;
    }

    @Override // defpackage.w2t
    public void c(long j, lop lopVar) {
        hj30.I(j, lopVar, (jbz[]) ((hys) this.c).d);
    }

    @Override // defpackage.ryd
    public void d(Bundle bundle, String str) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 20:
                lf10 lf10Var = (lf10) obj;
                bundle.getClass();
                if (((r6r) q6c.k(bundle, "privacy_preference_result", r6r.class)) != null) {
                    lf10Var.b.I6();
                }
                break;
            default:
                UserContentListActivity userContentListActivity = (UserContentListActivity) obj;
                int i = UserContentListActivity.Q;
                bundle.getClass();
                if (((r6r) q6c.k(bundle, "privacy_preference_result", r6r.class)) != null) {
                    userContentListActivity.J().I6();
                }
                twd twdVar = (twd) userContentListActivity.getSupportFragmentManager().n.remove("privacy_preference_request");
                if (twdVar != null) {
                    twdVar.a();
                }
                if (y.P(2)) {
                    Log.v("FragmentManager", "Clearing FragmentResultListener for key privacy_preference_request");
                }
                break;
        }
    }

    @Override // defpackage.l7o
    public void onSuccess(Object obj) {
        ((z320) this.c).invoke(obj);
    }

    @Override // defpackage.nyq
    public boolean test(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 7:
                obj.getClass();
                return ((Boolean) ((lqe) obj2).invoke(obj)).booleanValue();
            case 14:
                obj.getClass();
                return ((Boolean) ((l710) obj2).invoke(obj)).booleanValue();
            case 16:
                obj.getClass();
                return ((Boolean) ((m710) obj2).invoke(obj)).booleanValue();
            case 21:
                obj.getClass();
                return ((Boolean) ((f9s) obj2).invoke(obj)).booleanValue();
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                kmu kmuVar = UserDetailsFragment.z;
                obj.getClass();
                return ((Boolean) ((pu10) obj2).invoke(obj)).booleanValue();
            default:
                UserPhotoFragment userPhotoFragment = (UserPhotoFragment) obj2;
                pd00 pd00Var = (pd00) obj;
                userPhotoFragment.getClass();
                long localId = pd00Var.getLocalId();
                long remoteId = pd00Var.getRemoteId();
                return ((localId > userPhotoFragment.p ? 1 : (localId == userPhotoFragment.p ? 0 : -1)) == 0 && (localId > 0L ? 1 : (localId == 0L ? 0 : -1)) != 0) || ((remoteId > userPhotoFragment.q ? 1 : (remoteId == userPhotoFragment.q ? 0 : -1)) == 0 && (remoteId > 0L ? 1 : (remoteId == 0L ? 0 : -1)) != 0);
        }
    }

    @Override // defpackage.ga3
    public Object apply(Object obj, Object obj2) {
        xj00 xj00Var = (xj00) this.c;
        obj.getClass();
        obj2.getClass();
        return (List) xj00Var.invoke(obj, obj2);
    }
}
