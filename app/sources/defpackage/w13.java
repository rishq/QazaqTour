package defpackage;

import android.os.Bundle;
import androidx.fragment.app.y;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.service.privacy.a;
import com.alltrails.alltrails.component.ConfirmationDialogFragment;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import com.alltrails.alltrails.ui.sharing.MapShareFragment;
import com.alltrails.model.rpc.response.TrailPhotoCollectionResponse;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w13 implements r96 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ w13(xh xhVar, lvw lvwVar, ihn ihnVar) {
        this.b = (byte) 1;
        this.c = lvwVar;
        this.d = ihnVar;
    }

    @Override // defpackage.r96
    public final void accept(Object obj) {
        byte b = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                z13 z13Var = (z13) obj3;
                r96 r96Var = (r96) obj2;
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue()) {
                    r96Var.accept(bool);
                } else {
                    String string = z13Var.getString(R.string.network_connection_required_title);
                    String string2 = z13Var.getString(R.string.network_connection_required_text);
                    ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
                    Bundle bundle = new Bundle(5);
                    bundle.putInt("KEY_CONFIRMATION_ACTION_CODE", Level.TRACE_INT);
                    confirmationDialogFragment.setArguments(bundle);
                    confirmationDialogFragment.g0(string);
                    confirmationDialogFragment.c0(string2);
                    confirmationDialogFragment.f0(z13Var.getString(R.string.button_ok));
                    try {
                        confirmationDialogFragment.b0(z13Var.getSupportFragmentManager(), "ConfirmationDialogFragment");
                    } catch (IllegalStateException e) {
                        y.i("BaseActivity", "Unable to display error: " + string2, e);
                        return;
                    }
                }
                break;
            case 1:
                Throwable th = (Throwable) obj;
                th.getClass();
                kvw kvwVar = ((lvw) obj3).d;
                tnv.O0.getClass();
                String str = ss4.v;
                tfj.k(kvwVar, "NoFile-BaseServerToDeviceSynchronizationHelper", "Sync request failed for sync type user_photos", th, null, null, 24);
                ((ihn) obj2).b(th);
                break;
            case 2:
                MapShareFragment mapShareFragment = (MapShareFragment) obj3;
                a aVar = (a) obj2;
                b40 b40Var = mapShareFragment.B;
                Pair pair = Intrinsics.f(b40Var != null ? b40Var.getPresentationType() : null, "track") ? new Pair(mapShareFragment.getString(R.string.map_share_privacy_new_type_track_message), mapShareFragment.getString(R.string.map_share_privacy_new_title)) : new Pair(mapShareFragment.getString(R.string.map_share_privacy_new_type_map_message), mapShareFragment.getString(R.string.map_share_privacy_new_title));
                Object obj4 = pair.b;
                obj4.getClass();
                Object obj5 = pair.c;
                obj5.getClass();
                String string3 = mapShareFragment.getString(R.string.sharing_choose_privacy_level_button);
                string3.getClass();
                ConfirmationDialogFragment confirmationDialogFragment2 = new ConfirmationDialogFragment();
                Bundle bundle2 = new Bundle(5);
                bundle2.putInt("KEY_CONFIRMATION_ACTION_CODE", 403);
                confirmationDialogFragment2.setArguments(bundle2);
                confirmationDialogFragment2.g0((String) obj5);
                confirmationDialogFragment2.c0((String) obj4);
                confirmationDialogFragment2.f0(string3);
                String string4 = mapShareFragment.getString(R.string.button_cancel);
                string4.getClass();
                confirmationDialogFragment2.d0(string4);
                confirmationDialogFragment2.u = new p9b(mapShareFragment, aVar, (byte) 22);
                y fragmentManager = mapShareFragment.getFragmentManager();
                if (fragmentManager != null) {
                    confirmationDialogFragment2.b0(fragmentManager, "ConfirmationDialogFragment");
                }
                break;
            case 3:
                qnk qnkVar = (qnk) obj3;
                Throwable th2 = (Throwable) obj;
                qnkVar.h.a().e(qnk.q, "Error in sync", th2, Collections.EMPTY_MAP, Collections.EMPTY_SET);
                qnkVar.A(th2);
                ((ihn) obj2).b(th2);
                break;
            case 4:
                RecordingDetailActivity recordingDetailActivity = (RecordingDetailActivity) obj3;
                int i = RecordingDetailActivity.B1;
                byte b2 = 14;
                ut3.m0(ln1.D0(ln1.R(recordingDetailActivity.N().s(new wco(new e9s(recordingDetailActivity, b2), (byte) 29), Integer.MAX_VALUE)), "RecordingDetailActivity", null, null, new yyq(recordingDetailActivity, (jyk) obj2, b2), 6), recordingDetailActivity);
                break;
            default:
                ihn ihnVar = (ihn) obj2;
                ArrayList arrayListA = ((oe00) obj3).w.a((TrailPhotoCollectionResponse) obj);
                if (!arrayListA.isEmpty()) {
                    ihnVar.c(arrayListA);
                }
                ihnVar.a();
                break;
        }
    }

    public /* synthetic */ w13(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
