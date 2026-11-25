package defpackage;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import androidx.fragment.app.a;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.map.TrackingSaveTrailSelectionListActivity;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailActivity;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailFragment;
import com.qazaqtour.qazaqtour.ui.recordingdetail.splits.SplitsBottomSheetFragment;
import com.qazaqtour.qazaqtour.ui.waypoints.bottomsheet.WaypointListBottomSheetFragment;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;
import java.util.List;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cyd implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public RecordingDetailFragment c;

    public /* synthetic */ cyd(byte b) {
        this.b = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        long j;
        Object[] objArr = 0;
        switch (this.b) {
            case 0:
                OnClickBytecodeEntrypoint.onClick(view);
                RecordingDetailFragment recordingDetailFragment = this.c;
                recordingDetailFragment.getClass();
                view.getClass();
                iym iymVar = ((ecs) recordingDetailFragment.e0().y.b.getValue()).l.a;
                if (iymVar instanceof bei) {
                    hz0 hz0Var = recordingDetailFragment.n;
                    if (hz0Var == null) {
                        Intrinsics.l("analyticsLogger");
                        throw null;
                    }
                    long j2 = ((bei) iymVar).o;
                    hz0Var.b(new chz(null, ae0.ActivityDetails, null, null, null, null, null, null, null, cv0.Card, String.valueOf(j2), 1703931));
                    q activity = recordingDetailFragment.getActivity();
                    z13 z13Var = activity instanceof z13 ? (z13) activity : null;
                    if (z13Var != null) {
                        z13Var.G(wq60.P(j2));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                OnClickBytecodeEntrypoint.onClick(view);
                RecordingDetailFragment recordingDetailFragment2 = this.c;
                recordingDetailFragment2.getClass();
                view.getClass();
                if (recordingDetailFragment2.u == null) {
                    Intrinsics.l("recordingDetailLogger");
                    throw null;
                }
                r01.d(s39.z("User_Taps_Waypoints"), null);
                List list = recordingDetailFragment2.f0().U4().c;
                if (list.isEmpty()) {
                    return;
                }
                q qVarRequireActivity = recordingDetailFragment2.requireActivity();
                qVarRequireActivity.getClass();
                y childFragmentManager = recordingDetailFragment2.getChildFragmentManager();
                childFragmentManager.getClass();
                if (qVarRequireActivity.isFinishing() || qVarRequireActivity.isDestroyed() || childFragmentManager.F("WaypointListBottomSheetFragment") != null) {
                    return;
                }
                a aVar = new a(childFragmentManager);
                WaypointListBottomSheetFragment.u.getClass();
                WaypointListBottomSheetFragment waypointListBottomSheetFragment = new WaypointListBottomSheetFragment();
                waypointListBottomSheetFragment.setArguments(ut3.X(new Pair("arg:waypoint_list_waypoints", list)));
                aVar.j(0, waypointListBottomSheetFragment, "WaypointListBottomSheetFragment", 1);
                aVar.h(true, true);
                return;
            case 2:
                OnClickBytecodeEntrypoint.onClick(view);
                RecordingDetailFragment recordingDetailFragment3 = this.c;
                recordingDetailFragment3.getClass();
                view.getClass();
                PopupMenu popupMenu = recordingDetailFragment3.N;
                if (popupMenu == null) {
                    popupMenu = new PopupMenu(recordingDetailFragment3.requireContext(), view);
                    popupMenu.inflate(R.menu.recording_details_menu);
                    popupMenu.setOnMenuItemClickListener(new kpd(recordingDetailFragment3, (byte) 1));
                    MenuItem menuItemFindItem = popupMenu.getMenu().findItem(R.id.recording_details_menu_new_trail);
                    ecs ecsVar = (ecs) recordingDetailFragment3.e0().y.b.getValue();
                    menuItemFindItem.setVisible(ecsVar.i && !(ecsVar.l.a instanceof dei));
                    MenuItem menuItemFindItem2 = popupMenu.getMenu().findItem(R.id.recording_details_menu_edit);
                    MenuItem menuItemFindItem3 = popupMenu.getMenu().findItem(R.id.recording_details_menu_delete);
                    MenuItem menuItemFindItem4 = popupMenu.getMenu().findItem(R.id.recording_details_report_and_block);
                    MenuItem menuItemFindItem5 = popupMenu.getMenu().findItem(R.id.recording_details_menu_crop_activity);
                    menuItemFindItem4.getClass();
                    Context contextRequireContext = recordingDetailFragment3.requireContext();
                    contextRequireContext.getClass();
                    syi.O(menuItemFindItem4, contextRequireContext);
                    l8i viewLifecycleOwner = recordingDetailFragment3.getViewLifecycleOwner();
                    viewLifecycleOwner.getClass();
                    ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new wxo(recordingDetailFragment3, menuItemFindItem2, menuItemFindItem3, menuItemFindItem4, menuItemFindItem5, (Continuation) null, (byte) 5), 3);
                    recordingDetailFragment3.N = popupMenu;
                }
                popupMenu.show();
                return;
            case 3:
                OnClickBytecodeEntrypoint.onClick(view);
                RecordingDetailFragment recordingDetailFragment4 = this.c;
                recordingDetailFragment4.getClass();
                view.getClass();
                if (recordingDetailFragment4.u == null) {
                    Intrinsics.l("recordingDetailLogger");
                    throw null;
                }
                r01.d(s39.z("User_Taps_Splits"), null);
                q qVarRequireActivity2 = recordingDetailFragment4.requireActivity();
                qVarRequireActivity2.getClass();
                y childFragmentManager2 = recordingDetailFragment4.getChildFragmentManager();
                childFragmentManager2.getClass();
                if (qVarRequireActivity2.isFinishing() || qVarRequireActivity2.isDestroyed() || childFragmentManager2.F("SplitsBottomSheetFragment") != null) {
                    return;
                }
                a aVar2 = new a(childFragmentManager2);
                aVar2.j(0, new SplitsBottomSheetFragment(), "SplitsBottomSheetFragment", 1);
                aVar2.h(true, true);
                return;
            case 4:
                OnClickBytecodeEntrypoint.onClick(view);
                RecordingDetailFragment recordingDetailFragment5 = this.c;
                recordingDetailFragment5.getClass();
                view.getClass();
                ecs ecsVar2 = (ecs) recordingDetailFragment5.e0().y.b.getValue();
                iym iymVar2 = ecsVar2.l.a;
                if (iymVar2 != null) {
                    if (iymVar2 instanceof cei) {
                        j = 0;
                    } else if (iymVar2 instanceof dei) {
                        j = -1;
                    } else if (iymVar2 instanceof bei) {
                        j = ((bei) iymVar2).o;
                    }
                    int i = TrackingSaveTrailSelectionListActivity.q;
                    Context contextRequireContext2 = recordingDetailFragment5.requireContext();
                    contextRequireContext2.getClass();
                    long j3 = ecsVar2.e;
                    Intent intent = new Intent(contextRequireContext2, (Class<?>) TrackingSaveTrailSelectionListActivity.class);
                    intent.putExtra("KEY_MAP_LOCAL_ID", j3);
                    intent.putExtra("KEY_TRAIL_REMOTE_ID", j);
                    recordingDetailFragment5.startActivityForResult(intent, 442);
                    return;
                }
                k530.a();
                return;
            case 5:
                OnClickBytecodeEntrypoint.onClick(view);
                RecordingDetailFragment recordingDetailFragment6 = this.c;
                recordingDetailFragment6.getClass();
                view.getClass();
                recordingDetailFragment6.h0(new zas(recordingDetailFragment6, (byte) 0));
                return;
            default:
                OnClickBytecodeEntrypoint.onClick(view);
                RecordingDetailFragment recordingDetailFragment7 = this.c;
                recordingDetailFragment7.getClass();
                view.getClass();
                q activity2 = recordingDetailFragment7.getActivity();
                RecordingDetailActivity recordingDetailActivity = activity2 instanceof RecordingDetailActivity ? (RecordingDetailActivity) activity2 : null;
                if (recordingDetailActivity != null) {
                    ln1.f0(vbh.B(recordingDetailActivity.getLifecycle()), null, null, new i9s(recordingDetailActivity, objArr == true ? 1 : 0, (byte) 2), 3);
                    return;
                }
                return;
        }
    }
}
