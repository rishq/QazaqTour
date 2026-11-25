package defpackage;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.q;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.map.mapviewcontrols.gallery.GalleryPagerFragment;
import com.alltrails.alltrails.ui.user.followlists.FollowListsFragment;
import com.alltrails.alltrails.ui.user.reviews.FirstPartyReviewsFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.messaging.FirebaseMessaging;
import com.mapbox.common.MapboxServices;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k8c implements x3e, l7o, hb3, g5y, ryd, x3o, ov8, nyq, ifw {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k8c(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.x3o
    public i530 K(i530 i530Var, View view) {
        q qVar = (q) this.c;
        view.getClass();
        BottomNavigationView bottomNavigationView = (BottomNavigationView) qVar.findViewById(R.id.bottom_navigation_view);
        int i = qVar.getResources().getConfiguration().orientation;
        f530 f530Var = i530Var.a;
        if (i == 2) {
            int i2 = f530Var.i(2).a;
            int i3 = f530Var.i(2).c;
            view.setPadding(i2, view.getPaddingTop(), i3, view.getPaddingBottom());
            if (bottomNavigationView != null) {
                bottomNavigationView.setPadding(i2, bottomNavigationView.getPaddingTop(), i3, bottomNavigationView.getPaddingBottom());
                return i530Var;
            }
        } else {
            int i4 = f530Var.i(2).d;
            if (bottomNavigationView != null) {
                bottomNavigationView.setPadding(bottomNavigationView.getPaddingLeft(), bottomNavigationView.getPaddingTop(), bottomNavigationView.getPaddingRight(), i4);
            }
        }
        return i530Var;
    }

    @Override // defpackage.hb3
    public long a(long j) {
        u5d u5dVar = (u5d) this.c;
        return va20.k((j * ((long) u5dVar.e)) / 1000000, 0L, u5dVar.j - 1);
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                obj.getClass();
                return (xd5) ((h8c) obj2).invoke(obj);
            case 1:
                obj.getClass();
                return (xd5) ((b6a) obj2).invoke(obj);
            case 2:
                obj.getClass();
                return (v1p) ((u81) obj2).invoke(obj);
            case 3:
                obj.getClass();
                return (lgw) ((adb) obj2).invoke(obj);
            case 4:
                obj.getClass();
                return (njn) ((lmc) obj2).invoke(obj);
            case 5:
                obj.getClass();
                return (jmc) ((lmc) obj2).invoke(obj);
            case 6:
                obj.getClass();
                return (njn) ((ai) obj2).invoke(obj);
            case 7:
                obj.getClass();
                return (njn) ((oq9) obj2).invoke(obj);
            case 8:
                obj.getClass();
                return (njn) ((awc) obj2).invoke(obj);
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 23:
            case 24:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            default:
                obj.getClass();
                return (njn) ((ojd) obj2).invoke(obj);
            case 10:
                dgh[] dghVarArr = FirstPartyReviewsFragment.o;
                obj.getClass();
                return (pyr) ((oq9) obj2).invoke(obj);
            case 11:
                dgh[] dghVarArr2 = FirstPartyReviewsFragment.o;
                obj.getClass();
                return (qyi) ((awc) obj2).invoke(obj);
            case 12:
                dgh[] dghVarArr3 = FirstPartyReviewsFragment.o;
                obj.getClass();
                return (qyi) ((awc) obj2).invoke(obj);
            case 17:
                obj.getClass();
                return (qyi) ((m1e) obj2).invoke(obj);
            case 18:
                obj.getClass();
                return (o1e) ((m1e) obj2).invoke(obj);
            case 19:
                obj.getClass();
                return (Boolean) ((p1e) obj2).invoke(obj);
            case 20:
                obj.getClass();
                return (njn) ((p1e) obj2).invoke(obj);
            case 21:
                obj.getClass();
                return (n56) ((m1e) obj2).invoke(obj);
            case 22:
                obj.getClass();
                return (njn) ((r8e) obj2).invoke(obj);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                obj.getClass();
                return ((m1e) obj2).invoke(obj);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                obj.getClass();
                return (lgw) ((ojd) obj2).invoke(obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                obj.getClass();
                return (lvp) ((m1e) obj2).invoke(obj);
        }
    }

    @Override // defpackage.g5y
    public void b(t4y t4yVar, int i) {
        qod qodVar;
        Object ucbVar;
        FollowListsFragment followListsFragment = (FollowListsFragment) this.c;
        ga6 ga6Var = FollowListsFragment.o;
        iod iodVar = (iod) followListsFragment.b0().b.get(i);
        cpd cpdVar = (cpd) followListsFragment.h.getValue();
        iodVar.getClass();
        pn3 pn3Var = cpdVar.d;
        g1s g1sVar = cpdVar.k;
        pn3Var.getClass();
        g1sVar.getClass();
        int i2 = kod.a[iodVar.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                qodVar = new qod(g1sVar, new awc((byte) 21), pn3Var, R.string.following_count);
            } else {
                if (i2 != 3) {
                    k530.a();
                    return;
                }
                ucbVar = new ucb(g1sVar, pn3Var, (byte) 12);
            }
            l8i viewLifecycleOwner = followListsFragment.getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            vbh.B(viewLifecycleOwner.getLifecycle()).b(new lfc(ucbVar, (Object) t4yVar, (Continuation) null, (byte) 15));
        }
        qodVar = new qod(g1sVar, new awc((byte) 20), pn3Var, R.string.mutual_count);
        ucbVar = qodVar;
        l8i viewLifecycleOwner2 = followListsFragment.getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        vbh.B(viewLifecycleOwner2.getLifecycle()).b(new lfc(ucbVar, (Object) t4yVar, (Continuation) null, (byte) 15));
    }

    @Override // defpackage.ifw
    public void c(qew qewVar) {
        muj mujVar = ((v78) ((ole) ((xi50) this.c).c)).p;
        mujVar.getClass();
        osx osxVar = new osx(MapboxServices.MAPS);
        osxVar.b = new String[]{"_id", "remote_id"};
        osxVar.c = "is_marked_for_deletion=0";
        osxVar.d = new String[0];
        osxVar.e = "created_at DESC";
        Cursor cursorO = mujVar.a.o(osxVar.a());
        ArrayList arrayList = new ArrayList();
        if (cursorO.moveToFirst()) {
            do {
                arrayList.add(new Pair(Long.valueOf(cursorO.getLong(0)), Long.valueOf(cursorO.getLong(1))));
            } while (cursorO.moveToNext());
        }
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        qewVar.b(arrayList);
    }

    @Override // defpackage.ryd
    public void d(Bundle bundle, String str) {
        ((f8q) this.c).invoke(str, bundle);
    }

    @Override // defpackage.ov8
    public void e() {
        ((GalleryPagerFragment) this.c).b0().B6();
    }

    @Override // defpackage.l7o
    public void onSuccess(Object obj) {
        ((FirebaseMessaging) this.c).lambda$setNotificationDelegationEnabled$6((Void) obj);
    }

    @Override // defpackage.nyq
    public boolean test(Object obj) {
        m1e m1eVar = (m1e) this.c;
        obj.getClass();
        return ((Boolean) m1eVar.invoke(obj)).booleanValue();
    }
}
